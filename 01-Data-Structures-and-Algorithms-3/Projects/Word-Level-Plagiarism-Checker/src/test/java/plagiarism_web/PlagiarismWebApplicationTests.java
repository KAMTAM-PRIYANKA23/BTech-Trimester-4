package plagiarism_web;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import plagiarism_web.controller.PlagiarismController;
import plagiarism_web.controller.TestController;
import plagiarism_web.exception.GlobalExceptionHandler;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
class PlagiarismWebApplicationTests {

	@Autowired
	private PlagiarismController plagiarismController;

	@Autowired
	private TestController testController;

	private MockMvc mockMvc;

	@BeforeEach
	void setUp() {
		mockMvc = MockMvcBuilders.standaloneSetup(plagiarismController, testController)
				.setControllerAdvice(new GlobalExceptionHandler())
				.build();
	}

	@Test
	void contextLoads() {
	}

	@Test
	void testEngineEndpoint() throws Exception {
		mockMvc.perform(get("/api/test-engine"))
				.andExpect(status().isOk())
				.andExpect(content().string("Plagiarism Engine Connected!"));
	}

	@Test
	void testStatusEndpoint() throws Exception {
		mockMvc.perform(get("/api/status"))
				.andExpect(status().isOk())
				.andExpect(content().string("Plagiarism Checker Backend is Running!"));
	}

	@Test
	void testCompareTxtFiles() throws Exception {
		byte[] textBytes = "The quick brown fox jumps over the lazy dog.".getBytes();

		MockMultipartFile studentFile = new MockMultipartFile(
				"student", "student.txt", "text/plain", textBytes);
		MockMultipartFile referenceFile = new MockMultipartFile(
				"references", "reference.txt", "text/plain", textBytes);

		mockMvc.perform(multipart("/api/compare")
				.file(studentFile)
				.file(referenceFile))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(1)))
				.andExpect(jsonPath("$[0].sourceFileName", is("reference.txt")))
				.andExpect(jsonPath("$[0].matchType", is("Exact Match")))
				.andExpect(jsonPath("$[0].similarityPercentage", closeTo(100.0, 0.01)));
	}

	@Test
	void testComparePdfFiles() throws Exception {
		byte[] pdfBytes = Files.readAllBytes(Path.of("student.pdf"));
		byte[] referenceBytes = Files.readAllBytes(Path.of("reference.txt"));

		MockMultipartFile studentPdf = new MockMultipartFile(
				"student", "student.pdf", "application/pdf", pdfBytes);
		MockMultipartFile refFile = new MockMultipartFile(
				"references", "reference.txt", "text/plain", referenceBytes);

		mockMvc.perform(multipart("/api/compare")
				.file(studentPdf)
				.file(refFile))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(1)))
				.andExpect(jsonPath("$[0].sourceFileName", is("reference.txt")));
	}

	@Test
	void testCompareDocxFiles() throws Exception {
		byte[] docxBytes = Files.readAllBytes(Path.of("student.docx"));
		byte[] referenceBytes = Files.readAllBytes(Path.of("reference.txt"));

		MockMultipartFile studentDocx = new MockMultipartFile(
				"student", "student.docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", docxBytes);
		MockMultipartFile refFile = new MockMultipartFile(
				"references", "reference.txt", "text/plain", referenceBytes);

		mockMvc.perform(multipart("/api/compare")
				.file(studentDocx)
				.file(refFile))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(1)))
				.andExpect(jsonPath("$[0].sourceFileName", is("reference.txt")));
	}

	@Test
	void testCompareMultipleReferences() throws Exception {
		byte[] studentBytes = "The quick brown fox jumps over the lazy dog.".getBytes();
		byte[] ref1Bytes = "The quick brown fox jumps over the lazy dog.".getBytes();
		byte[] ref2Bytes = "An entirely unrelated piece of literature about astronomy and stars.".getBytes();

		MockMultipartFile studentFile = new MockMultipartFile(
				"student", "student.txt", "text/plain", studentBytes);
		MockMultipartFile refFile1 = new MockMultipartFile(
				"references", "reference.txt", "text/plain", ref1Bytes);
		MockMultipartFile refFile2 = new MockMultipartFile(
				"references", "unrelated.txt", "text/plain", ref2Bytes);

		mockMvc.perform(multipart("/api/compare")
				.file(studentFile)
				.file(refFile1)
				.file(refFile2))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(2)))
				// Heap ranks highest match first
				.andExpect(jsonPath("$[0].sourceFileName", is("reference.txt")))
				.andExpect(jsonPath("$[0].similarityPercentage", greaterThan(70.0)))
				.andExpect(jsonPath("$[1].sourceFileName", is("unrelated.txt")));
	}

	@Test
	void testMissingReferenceThrowsBadRequest() throws Exception {
		MockMultipartFile studentFile = new MockMultipartFile(
				"student", "student.txt", "text/plain", "Some text".getBytes());

		mockMvc.perform(multipart("/api/compare")
				.file(studentFile))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.error", is("Bad Request")))
				.andExpect(jsonPath("$.message", containsString("At least one non-empty reference document must be provided")));
	}

	@Test
	void testSynonymParaphraseDetection() throws Exception {
		// synonyms.txt defines: quick:fast,rapid,swift and large:big,huge,massive
		// "The fast big animal" is a synonym-paraphrase of "The quick large animal"
		byte[] studentText = "The fast big animal leaps smoothly.".getBytes();
		byte[] refText = "The quick large animal leaps smoothly.".getBytes();

		MockMultipartFile studentFile = new MockMultipartFile(
				"student", "student.txt", "text/plain", studentText);
		MockMultipartFile refFile = new MockMultipartFile(
				"references", "reference.txt", "text/plain", refText);

		mockMvc.perform(multipart("/api/compare")
				.file(studentFile)
				.file(refFile))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(1)))
				.andExpect(jsonPath("$[0].matchType", is("Possible Paraphrase")));
	}

	@Test
	void testReorderedWordsExample() throws Exception {
		byte[] studentText = ("The cat chased the mouse through the garden.\n" +
				"The dog played with the ball.").getBytes();
		byte[] refText = ("Through the garden, the mouse was chased by the cat.\n" +
				"The dog played with the ball.").getBytes();

		MockMultipartFile studentFile = new MockMultipartFile(
				"student", "student.txt", "text/plain", studentText);
		MockMultipartFile refFile = new MockMultipartFile(
				"references", "reference.txt", "text/plain", refText);
		plagiarism.utils.SynonymDictionary dict = new plagiarism.utils.SynonymDictionary();
		plagiarism.parser.TextNormalizer norm = new plagiarism.parser.TextNormalizer();
		plagiarism.model.Document docA = new plagiarism_web.service.DocumentProcessor().process("student.txt", new String(studentText));
		plagiarism.model.Document docB = new plagiarism_web.service.DocumentProcessor().process("reference.txt", new String(refText));
		plagiarism.similarity.SimilarityScorer.ScoreBreakdown breakdown = plagiarism.similarity.SimilarityScorer.calculate(docA, docB, dict);
		System.out.println("DEBUG_SCORES: plainJaccard=" + breakdown.plainJaccard + ", lcsRatio=" + breakdown.lcsRatio + ", synHits=" + breakdown.synonymHitCount + ", synAdjJaccard=" + breakdown.synonymAdjustedJaccard + ", finalScore=" + breakdown.finalScore);

		var result = mockMvc.perform(multipart("/api/compare")
				.file(studentFile)
				.file(refFile))
				.andExpect(status().isOk())
				.andReturn();
		System.out.println("REORDERED_EXAMPLE_RESPONSE: " + result.getResponse().getContentAsString());
	}
}

