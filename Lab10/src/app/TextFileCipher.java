package app;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TextFileCipher {

    private static final Logger LOG = LogManager.getLogger(TextFileCipher.class);

    /* Код кожного символу збільшується на код ключового символу. */
    public void encryptFile(Path input, Path output, char key) throws IOException {
        LOG.info("Шифрування файлу " + input + " у файл " + output);
        convert(input, output, key);
    }

    /* Код кожного символу зменшується на код ключового символу. */
    public void decryptFile(Path input, Path output, char key) throws IOException {
        LOG.info("Дешифрування файлу " + input + " у файл " + output);
        convert(input, output, -key);
    }

    private void convert(Path input, Path output, int offset) throws IOException {
        if (input.toAbsolutePath().normalize().equals(output.toAbsolutePath().normalize())) {
            throw new IOException("вхідний і вихідний файли мають бути різними");
        }
        LOG.debug("Зсув кодів символів: " + offset);
        try (Reader reader = new KeyShiftReader(Files.newBufferedReader(input), offset);
             Writer writer = Files.newBufferedWriter(output)) {
            LOG.trace("Файли відкрито, починається копіювання");
            reader.transferTo(writer);
        }
        LOG.info("Файл " + output + " записано");
    }
}
