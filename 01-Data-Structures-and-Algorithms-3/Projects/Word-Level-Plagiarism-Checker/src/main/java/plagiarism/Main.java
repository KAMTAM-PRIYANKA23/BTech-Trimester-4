package plagiarism;

import plagiarism.model.Document;
import plagiarism.model.MatchResult;
import plagiarism.parser.TextNormalizer;
import plagiarism.parser.Tokenizer;
import plagiarism.datastructures.CustomHashSet;
import plagiarism.datastructures.CustomLinkedList;
import plagiarism.utils.SynonymDictionary;
import plagiarism.detector.PlagiarismDetector;
import plagiarism.report.ReportGenerator;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {

   
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
    
        System.out.println("========================================");
        System.out.println("     WORLD-LEVEL PLAGIARISM CHECKER");
        System.out.println("========================================");
    
        SynonymDictionary dictionary = new SynonymDictionary();
        File synonymFile = new File("documents/corpus/synonyms.txt");
    
        if (synonymFile.exists()) {
            dictionary.loadFromFile(synonymFile.getPath());
        }
    
        boolean running = true;
    
        while (running) {
    
            System.out.println("\nMAIN MENU");
            System.out.println("----------------------------------------");
            System.out.println("1. Check a document");
            System.out.println("2. Type/paste text manually");
            System.out.println("3. Exit");
            System.out.println("----------------------------------------");
            System.out.print("Enter choice: ");
    
            String choice = scanner.nextLine().trim();
    
            Document inputDoc = null;
    
            if (choice.equals("1")) {
    
                File inputFolder = new File("documents/input");
    
                File[] inputFiles = inputFolder.listFiles(
                        (dir, name) -> name.toLowerCase().endsWith(".txt")
                );
    
                if (inputFiles == null || inputFiles.length == 0) {
                    System.out.println("\nNo .txt files found in documents/input.");
                    continue;
                }
    
                System.out.println("\nAVAILABLE DOCUMENTS");
                System.out.println("----------------------------------------");
    
                for (int i = 0; i < inputFiles.length; i++) {
                    System.out.println((i + 1) + ". " + inputFiles[i].getName());
                }
    
                System.out.println("----------------------------------------");
                System.out.print("Select document: ");
    
                String fileChoice = scanner.nextLine().trim();
    
                try {
                    int selected = Integer.parseInt(fileChoice);
    
                    if (selected < 1 || selected > inputFiles.length) {
                        System.out.println("Invalid document number.");
                        continue;
                    }
    
                    File selectedFile = inputFiles[selected - 1];
    
                    inputDoc = loadDocument(selectedFile.getPath());
    
                    System.out.println("\nSelected: " + selectedFile.getName());
    
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number.");
                    continue;
    
                } catch (IOException e) {
                    System.out.println("Could not read the selected file.");
                    continue;
                }
    
            } else if (choice.equals("2")) {
    
                System.out.println("\nType or paste your text below.");
                System.out.println("When finished, type END on its own line and press Enter:");
    
                StringBuilder typedText = new StringBuilder();
                String line;
    
                while (!(line = scanner.nextLine()).equals("END")) {
                    typedText.append(line).append(" ");
                }
    
                if (typedText.toString().trim().isEmpty()) {
                    System.out.println("No text entered. Returning to menu.");
                    continue;
                }
    
                inputDoc = new Document(
                        "manual_input.txt",
                        typedText.toString().trim()
                );
    
            } else if (choice.equals("3")) {
    
                running = false;
                continue;
    
            } else {
    
                System.out.println("Invalid option. Please choose 1, 2, or 3.");
                continue;
            }
    
            processDocument(inputDoc);
            runAnalysis(inputDoc, dictionary);
        }
    
        System.out.println("\nGoodbye!");
        scanner.close();
    }

    private static void runAnalysis(Document inputDoc, SynonymDictionary dictionary) throws IOException {
        File corpusFolder = new File("documents/corpus");
        File[] corpusFiles = corpusFolder.listFiles((dir, name) -> name.endsWith(".txt") && !name.equals("synonyms.txt"));

        if (corpusFiles == null || corpusFiles.length == 0) {
            System.out.println("No corpus files found in documents/corpus. Add some .txt files first.");
            return;
        }

        CustomLinkedList<Document> corpusDocs = new CustomLinkedList<>();
        for (File file : corpusFiles) {
            Document corpusDoc = loadDocument(file.getPath());
            processDocument(corpusDoc);
            corpusDocs.add(corpusDoc);
        }

        System.out.println("\nAnalyzing against " + corpusDocs.size() + " corpus document(s)...");

        PlagiarismDetector detector = new PlagiarismDetector(dictionary);
        CustomLinkedList<MatchResult> results = detector.analyze(inputDoc, corpusDocs);

        String report = ReportGenerator.buildReport(inputDoc, results);
        System.out.println("\n" + report);

        String savedPath = ReportGenerator.saveReport(report, inputDoc.getFileName());
        System.out.println("Report saved to: " + savedPath);
    }

    private static Document loadDocument(String path) throws IOException {
        Path filePath = Path.of(path);
        String content = Files.readString(filePath);
        String fileName = filePath.getFileName().toString();
        return new Document(fileName, content);
    }

    private static void processDocument(Document doc) {
        String normalized = TextNormalizer.normalize(doc.getRawText());
        doc.setNormalizedText(normalized);

        CustomLinkedList<String> tokens = Tokenizer.tokenize(normalized);
        doc.setTokens(tokens);

        CustomHashSet<String> wordSet = new CustomHashSet<>();
        for (String word : tokens) {
            wordSet.add(word);
        }
        doc.setWordSet(wordSet);
    }
}