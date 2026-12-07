package plagiarism_web.controller;

import engine.PlagiarismEngine;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import plagiarism.datastructures.CustomLinkedList;
import plagiarism.model.Document;
import plagiarism.model.MatchResult;
import plagiarism.utils.SynonymDictionary;
import plagiarism_web.service.DocumentProcessor;
import plagiarism_web.service.FileTextExtractor;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@RestController
public class PlagiarismController {

    private final PlagiarismEngine engine;
    private final DocumentProcessor processor;
    private final FileTextExtractor extractor;

    public PlagiarismController(DocumentProcessor processor, FileTextExtractor extractor) {
        this.processor = processor;
        this.extractor = extractor;

        SynonymDictionary dictionary = new SynonymDictionary();
        File synonymFile = new File("documents/corpus/synonyms.txt");
        if (!synonymFile.exists()) {
            throw new IllegalStateException("Synonym dictionary file not found at "
                    + synonymFile.getAbsolutePath()
                    + ". Please ensure documents/corpus/synonyms.txt exists before starting the application.");
        }

        try {
            dictionary.loadFromFile(synonymFile.getPath());
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load synonym dictionary from "
                    + synonymFile.getAbsolutePath() + ": " + e.getMessage(), e);
        }

        this.engine = new PlagiarismEngine(dictionary);
    }

    @GetMapping("/api/test-engine")
    public String testEngine() {
        return "Plagiarism Engine Connected!";
    }

    @PostMapping("/api/compare")
    public List<MatchResult> compare(
            @RequestParam("student") MultipartFile studentFile,
            @RequestParam(value = "references", required = false) List<MultipartFile> referencesParam,
            @RequestParam(value = "reference", required = false) List<MultipartFile> referenceParam)
            throws Exception {

        if (studentFile == null || studentFile.isEmpty()) {
            throw new IllegalArgumentException("Student document file is required and cannot be empty.");
        }

        List<MultipartFile> combinedReferences = new ArrayList<>();
        if (referencesParam != null) {
            for (MultipartFile file : referencesParam) {
                if (file != null && !file.isEmpty()) {
                    combinedReferences.add(file);
                }
            }
        }
        if (referenceParam != null) {
            for (MultipartFile file : referenceParam) {
                if (file != null && !file.isEmpty()) {
                    combinedReferences.add(file);
                }
            }
        }

        if (combinedReferences.isEmpty()) {
            throw new IllegalArgumentException("At least one non-empty reference document must be provided.");
        }

        Document studentDocument = processor.process(
                studentFile.getOriginalFilename() != null ? studentFile.getOriginalFilename() : "student_document",
                extractor.extractText(studentFile)
        );

        List<Document> referenceDocuments = new ArrayList<>();
        for (MultipartFile refFile : combinedReferences) {
            String filename = refFile.getOriginalFilename() != null ? refFile.getOriginalFilename() : "reference_document";
            Document refDoc = processor.process(filename, extractor.extractText(refFile));
            referenceDocuments.add(refDoc);
        }

        CustomLinkedList<MatchResult> results = engine.compare(studentDocument, referenceDocuments);

        List<MatchResult> output = new ArrayList<>();
        for (MatchResult result : results) {
            output.add(result);
        }

        return output;
    }
}