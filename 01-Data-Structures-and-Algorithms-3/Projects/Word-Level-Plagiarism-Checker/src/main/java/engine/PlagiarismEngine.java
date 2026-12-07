package engine;

import plagiarism.detector.PlagiarismDetector;
import plagiarism.model.Document;
import plagiarism.model.MatchResult;
import plagiarism.utils.SynonymDictionary;
import plagiarism.datastructures.CustomLinkedList;

import java.util.List;

public class PlagiarismEngine {

  private final SynonymDictionary dictionary;
  private final PlagiarismDetector detector;

  public PlagiarismEngine(SynonymDictionary dictionary) {
    this.dictionary = dictionary;
    this.detector = new PlagiarismDetector(dictionary);
  }

  public CustomLinkedList<MatchResult> compare(
      Document studentDocument,
      List<Document> referenceDocuments) {

    CustomLinkedList<Document> corpusDocs = new CustomLinkedList<>();

    for (Document document : referenceDocuments) {
      corpusDocs.add(document);
    }

    return detector.analyze(studentDocument, corpusDocs);
  }
}