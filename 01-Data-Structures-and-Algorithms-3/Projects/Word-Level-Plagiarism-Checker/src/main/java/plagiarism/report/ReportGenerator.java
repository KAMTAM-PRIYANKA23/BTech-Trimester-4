package plagiarism.report;

import plagiarism.model.Document;
import plagiarism.model.MatchResult;
import plagiarism.datastructures.CustomLinkedList;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Builds the final human-readable plagiarism report, both for printing
// to the console and for saving as a .txt file in the output/ folder.
public class ReportGenerator {

    public static String buildReport(Document input, CustomLinkedList<MatchResult> rankedResults) {
        StringBuilder report = new StringBuilder();

        report.append("========================================\n");
        report.append("     WORLD-LEVEL PLAGIARISM CHECKER\n");
        report.append("========================================\n\n");
        report.append("Document Analyzed : ").append(input.getFileName()).append("\n");
        report.append("Word Count        : ").append(input.getTokens().size()).append("\n\n");

        double topSimilarity = rankedResults.isEmpty() ? 0.0 : rankedResults.get(0).getSimilarityPercentage();
        double originality = 100.0 - topSimilarity;

        report.append(String.format("Overall Similarity : %.2f%%\n", topSimilarity));
        report.append(String.format("Original Content   : %.2f%%\n", originality));
        report.append("Classification      : ").append(classify(topSimilarity)).append("\n\n");

        report.append("Sources Detected (ranked by similarity):\n");
        report.append("----------------------------------------\n");
        int rank = 1;
        for (MatchResult result : rankedResults) {
            report.append("Rank       : ").append(rank++).append("\n");
            report.append("Source     : ").append(result.getSourceFileName()).append("\n");
            report.append("Match Type : ").append(result.getMatchType()).append("\n");
            report.append(String.format("Similarity : %.2f%%\n", result.getSimilarityPercentage()));
            report.append("Evidence   : ").append(result.getMatchedSnippet()).append("\n");
            report.append("----------------------------------------\n");
        }

        report.append("\nNote: Percentage thresholds below are PROJECT-DEFINED for this\n");
        report.append("academic system, not universal plagiarism standards. This system\n");
        report.append("compares only against the local reference corpus provided, not\n");
        report.append("the entire internet or any external database.\n");

        return report.toString();
    }

    // Project-defined thresholds, exactly as specified in the requirements.
    private static String classify(double percentage) {
        if (percentage < 20) return "Low Similarity";
        if (percentage < 40) return "Moderate Similarity";
        if (percentage < 60) return "High Similarity";
        return "Very High Similarity";
    }

    // Saves the report text to output/<filename>_report_<timestamp>.txt
    public static String saveReport(String reportText, String inputFileName) throws IOException {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String baseName = inputFileName.contains(".")
                ? inputFileName.substring(0, inputFileName.lastIndexOf('.'))
                : inputFileName;
        String outputFileName = "output/" + baseName + "_report_" + timestamp + ".txt";

        Path outputPath = Path.of(outputFileName);
        Files.writeString(outputPath, reportText);

        return outputFileName;
    }
}