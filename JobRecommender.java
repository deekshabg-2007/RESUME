import java.util.*;

public class JobRecommender {
    // Keyword lists used to calculate transparent job-role matches.
    static final Map<String, List<String>> RECOMMENDATION_SKILLS = Map.ofEntries(
        Map.entry("Java Developer", Arrays.asList("java", "oops", "sql", "jdbc", "spring", "git")),
        Map.entry("Python Developer", Arrays.asList("python", "pandas", "numpy", "flask", "django", "git")),
        Map.entry("Web Developer", Arrays.asList("html", "css", "javascript", "react", "responsive", "git")),
        Map.entry("Data Analyst", Arrays.asList("python", "sql", "excel", "pandas", "power bi", "visualization")),
        Map.entry("Software Tester", Arrays.asList("testing", "manual testing", "automation", "selenium", "java", "sql")),
        Map.entry("Android Developer", Arrays.asList("java", "kotlin", "android", "xml", "firebase", "git")),
        Map.entry("Database Developer", Arrays.asList("sql", "mysql", "database", "oracle", "jdbc", "normalization")),
        Map.entry("Machine Learning Engineer", Arrays.asList("python", "machine learning", "numpy", "pandas", "tensorflow", "scikit-learn")),
        Map.entry("Cybersecurity Analyst", Arrays.asList("networking", "linux", "security", "python", "cryptography", "unix")),
        Map.entry("UI/UX Designer", Arrays.asList("figma", "wireframing", "prototyping", "ui", "ux", "user research"))
    );

    public static List<Map<String, Object>> recommendJobs(String lowerResume) {


        List<Map<String, Object>> recommendations = new ArrayList<>();

        for (Map.Entry<String, List<String>> entry :
                RECOMMENDATION_SKILLS.entrySet()) {

            List<String> matchedSkills = new ArrayList<>();
            List<String> missingSkills = new ArrayList<>();

            for (String skill : entry.getValue()) {
                if (ResumeAnalyzer.containsSkill(lowerResume, skill)) {
                    matchedSkills.add(skill);
                } else {
                    missingSkills.add(skill);
                }
            }

            int match = (int) Math.round(
                matchedSkills.size() * 100.0 / entry.getValue().size()
            );

            List<String> nextSteps = new ArrayList<>();
            for (int i = 0; i < Math.min(4, missingSkills.size()); i++) {
                nextSteps.add("Learn " + missingSkills.get(i));
            }

            Map<String, Object> job = new LinkedHashMap<>();
            job.put("role", entry.getKey());
            job.put("match", match);
            job.put("matchedSkills", matchedSkills);
            job.put("missingSkills", missingSkills);
            job.put("nextSteps", nextSteps);
            recommendations.add(job);
        }

        recommendations.sort((a, b) -> {
            int scoreCompare = Integer.compare(
                (Integer) b.get("match"), (Integer) a.get("match")
            );
            if (scoreCompare != 0) return scoreCompare;
            return ((String) a.get("role")).compareTo((String) b.get("role"));
        });

        return new ArrayList<>(recommendations.subList(
            0, Math.min(5, recommendations.size())
        ));
    
    }
}
