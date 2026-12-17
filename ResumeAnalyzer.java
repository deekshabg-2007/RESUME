import java.util.*;
import java.util.regex.Pattern;

public class ResumeAnalyzer {
    // Skills required for the four selectable target roles.
    static final Map<String, List<String>> ROLE_SKILLS = Map.of(
        "Java Developer", Arrays.asList(
            "java", "oops", "sql", "html", "css", "git", "jdbc", "spring"
        ),
        "Python Developer", Arrays.asList(
            "python", "pandas", "numpy", "sql",
            "machine learning", "git", "flask"
        ),
        "Web Developer", Arrays.asList(
            "html", "css", "javascript", "react",
            "sql", "git", "responsive"
        ),
        "Data Analyst", Arrays.asList(
            "python", "sql", "excel", "pandas",
            "numpy", "power bi", "visualization"
        )
    );

    public static Map<String, Object> analyze(
        String resume, String role, String filename
    ) {

        String lower = resume.toLowerCase(Locale.ROOT);

        List<String> required = ROLE_SKILLS.get(role);

        List<String> matched = new ArrayList<>();
        List<String> missing = new ArrayList<>();

        for (String skill : required) {

            if (containsSkill(lower, skill)) {
                matched.add(skill);
            } else {
                missing.add(skill);
            }
        }

        int match = (int) Math.round(
            matched.size() * 100.0 / required.size()
        );

        String[] sectionNames = {
            "Contact information",
            "Education",
            "Skills",
            "Projects",
            "Certifications",
            "Experience"
        };

        String[] keywords = {
            "@",
            "education",
            "skills",
            "project",
            "certification",
            "experience"
        };

        List<String> completeness = new ArrayList<>();

        int completeCount = 0;

        for (int i = 0; i < keywords.length; i++) {

            boolean found = lower.contains(keywords[i]);

            if (found) {
                completeCount++;
                completeness.add("✓ " + sectionNames[i] + " found");
            } else {
                completeness.add("✗ " + sectionNames[i] + " missing");
            }
        }

        int complete = (int) Math.round(
            completeCount * 100.0 / sectionNames.length
        );

        List<String> strengths = new ArrayList<>();

        if (!matched.isEmpty()) {
            strengths.add(
                "Relevant skills: " + String.join(", ", matched)
            );
        }

        if (lower.contains("project")) {
            strengths.add("Project experience is included.");
        }

        if (lower.contains("education")) {
            strengths.add("Educational details are included.");
        }

        if (lower.contains("experience") ||
            lower.contains("internship")) {
            strengths.add("Experience details are included.");
        }

        if (lower.contains("@")) {
            strengths.add("Email contact information is available.");
        }

        if (strengths.isEmpty()) {
            strengths.add("Resume text was successfully extracted.");
        }

        List<String> suggestions = new ArrayList<>();

        if (!missing.isEmpty()) {
            suggestions.add(
                "Consider developing these skills: " +
                String.join(", ", missing)
            );
        }

        if (!lower.contains("project")) {
            suggestions.add("Add academic or personal projects.");
        }

        if (!lower.contains("certification")) {
            suggestions.add(
                "Include relevant certifications if available."
            );
        }

        if (!lower.contains("experience") &&
            !lower.contains("internship")) {
            suggestions.add(
                "Include internship or practical experience if available."
            );
        }

        if (!lower.contains("@")) {
            suggestions.add("Add your email contact information.");
        }

        if (suggestions.isEmpty()) {
            suggestions.add(
                "Keep your resume updated with recent achievements."
            );
        }

        int score = (int) Math.round(
            (match * 0.65) + (complete * 0.35)
        );

        String grade;

        if (score >= 80) {
            grade = "Excellent Profile!";
        } else if (score >= 60) {
            grade = "Good Progress!";
        } else if (score >= 40) {
            grade = "Needs Improvement";
        } else {
            grade = "Keep Building Your Profile";
        }

        Map<String, Object> result = new LinkedHashMap<>();

        result.put("filename", filename);
        result.put("role", role);
        result.put("score", score);
        result.put("grade", grade);
        result.put("match", match);
        result.put("complete", complete);

        result.put("matched", matched.size());
        result.put("total", required.size());
        result.put("missingCount", missing.size());

        result.put("matchedSkills", matched);

        result.put("missingSkills",
            missing.isEmpty()
            ? List.of("No missing role skills detected.")
            : missing
        );

        result.put("strengths", strengths);
        result.put("missing", missing);
        result.put("completeness", completeness);
        result.put("suggestions", suggestions);
        result.put("jobRecommendations", JobRecommender.recommendJobs(lower));

        return result;
    }

    public static boolean containsSkill(String text, String skill) {

        if (skill.contains(" ")) {
            return text.contains(skill);
        }

        return Pattern.compile(
            "\\b" + Pattern.quote(skill) + "\\b"
        ).matcher(text).find();
    }
}
