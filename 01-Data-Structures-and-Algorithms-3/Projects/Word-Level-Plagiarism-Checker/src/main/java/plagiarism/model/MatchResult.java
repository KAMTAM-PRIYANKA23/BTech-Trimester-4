package plagiarism.model;

// Holds the final verdict for one input-vs-source comparison:
// which source, what kind of match, how similar, and WHAT matched.
public class MatchResult {

    private String sourceFileName;
    private String matchType;
    private double similarityPercentage;
    private String matchedSnippet;

    public MatchResult(String sourceFileName, String matchType, double similarityPercentage, String matchedSnippet) {
        this.sourceFileName = sourceFileName;
        this.matchType = matchType;
        this.similarityPercentage = similarityPercentage;
        this.matchedSnippet = matchedSnippet;
    }

    public String getSourceFileName() {
        return sourceFileName;
    }

    public String getMatchType() {
        return matchType;
    }

    public double getSimilarityPercentage() {
        return similarityPercentage;
    }

    public String getMatchedSnippet() {
        return matchedSnippet;
    }
}