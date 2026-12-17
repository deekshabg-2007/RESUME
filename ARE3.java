import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.Headers;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;

public class ARE3 {
    static final int PORT = 8080;

    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(
            new InetSocketAddress(PORT), 0
        );

        server.createContext("/", ResumePages::home);
        server.createContext("/evaluate", ARE3::evaluate);

        server.setExecutor(Executors.newCachedThreadPool());
        server.start();

        System.out.println("ARE3 (ResumeIQ) is running!");
        System.out.println("Open http://localhost:" + PORT);
    }

    static void evaluate(HttpExchange exchange) throws IOException {

        if (!exchange.getRequestMethod().equals("POST")) {
            sendJson(exchange, 405, errorJson("POST request required."));
            return;
        }

        String role = getParameter(
            exchange.getRequestURI().getRawQuery(), "role"
        );

        if (!ResumeAnalyzer.ROLE_SKILLS.containsKey(role)) {
            sendJson(exchange, 400, errorJson("Invalid job role."));
            return;
        }

        byte[] pdfBytes = exchange.getRequestBody().readNBytes(
            8 * 1024 * 1024 + 1
        );

        if (pdfBytes.length == 0 ||
            pdfBytes.length > 8 * 1024 * 1024) {

            sendJson(exchange, 400,
                errorJson("Invalid PDF size."));
            return;
        }

        if (pdfBytes.length < 5 ||
            pdfBytes[0] != '%' ||
            pdfBytes[1] != 'P' ||
            pdfBytes[2] != 'D' ||
            pdfBytes[3] != 'F' ||
            pdfBytes[4] != '-') {

            sendJson(exchange, 400,
                errorJson("Please upload a valid PDF."));
            return;
        }

        try (PDDocument document = PDDocument.load(pdfBytes)) {

            if (document.isEncrypted()) {
                sendJson(exchange, 400,
                    errorJson("Password-protected PDFs are not supported."));
                return;
            }

            String resumeText =
                new PDFTextStripper().getText(document);

            if (resumeText.trim().isEmpty()) {
                sendJson(exchange, 400,
                    errorJson("No readable text found in this PDF."));
                return;
            }

            String filename = getFilename(
                exchange.getRequestHeaders()
            );

            Map<String, Object> result =
                ResumeAnalyzer.analyze(resumeText, role, filename);

            sendJson(exchange, 200, toJson(result));

        } catch (IOException e) {

            sendJson(exchange, 400,
                errorJson("Could not read this PDF."));

        }
    }

    static String getParameter(String query, String name) {

        if (query == null) return "";

        for (String part : query.split("&")) {

            String[] pair = part.split("=", 2);

            if (pair.length == 2 &&
                pair[0].equals(name)) {

                try {
                    return URLDecoder.decode(
                        pair[1], StandardCharsets.UTF_8
                    );
                } catch (Exception e) {
                    return "";
                }
            }
        }

        return "";
    }

    static String getFilename(Headers headers) {

        String name = headers.getFirst("X-File-Name");

        if (name == null || name.isBlank()) {
            return "Uploaded resume.pdf";
        }

        try {
            name = URLDecoder.decode(
                name, StandardCharsets.UTF_8
            );
        } catch (Exception e) {
            return "Uploaded resume.pdf";
        }

        name = name.replace("\\", "/");
        name = name.substring(name.lastIndexOf("/") + 1);
        name = name.replaceAll("[^a-zA-Z0-9._ -]", "_");

        return name.isBlank() ? "Uploaded resume.pdf" : name;
    }

    static String errorJson(String message) {
        return toJson(Map.of("error", message));
    }

    static String toJson(Object object) {

        if (object instanceof String) {
            return "\"" + escapeJson((String) object) + "\"";
        }

        if (object instanceof Number ||
            object instanceof Boolean) {
            return object.toString();
        }

        if (object instanceof List<?>) {

            List<String> values = new ArrayList<>();

            for (Object item : (List<?>) object) {
                values.add(toJson(item));
            }

            return "[" + String.join(",", values) + "]";
        }

        if (object instanceof Map<?, ?>) {

            List<String> values = new ArrayList<>();

            for (Map.Entry<?, ?> entry :
                ((Map<?, ?>) object).entrySet()) {

                values.add(
                    toJson(entry.getKey().toString()) +
                    ":" + toJson(entry.getValue())
                );
            }

            return "{" + String.join(",", values) + "}";
        }

        return "null";
    }

    static String escapeJson(String text) {

        return text.replace("\\", "\\\\")
                   .replace("\"", "\\\"")
                   .replace("\n", "\\n")
                   .replace("\r", "\\r")
                   .replace("\t", "\\t");
    }

    static void sendJson(
        HttpExchange exchange, int status, String json
    ) throws IOException {

        send(exchange, status, json,
            "application/json; charset=UTF-8");
    }

    public static void send(
        HttpExchange exchange,
        int status,
        String content,
        String contentType
    ) throws IOException {

        byte[] bytes = content.getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders().set(
            "Content-Type", contentType
        );

        exchange.getResponseHeaders().set(
            "X-Content-Type-Options", "nosniff"
        );

        exchange.getResponseHeaders().set(
            "Cache-Control", "no-store"
        );

        exchange.sendResponseHeaders(status, bytes.length);

        try (OutputStream output = exchange.getResponseBody()) {
            output.write(bytes);
        }
    }
}
