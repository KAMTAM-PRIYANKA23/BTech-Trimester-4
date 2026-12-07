package plagiarism_web.service;

import org.apache.tika.Tika;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import org.apache.tika.exception.TikaException;

@Service
public class FileTextExtractor {

  private final Tika tika = new Tika();

  public String extractText(MultipartFile file) throws IOException, TikaException {
    return tika.parseToString(file.getInputStream());
  }
}