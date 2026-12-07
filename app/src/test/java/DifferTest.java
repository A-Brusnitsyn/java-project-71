import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import hexlet.code.Differ;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Objects;
import org.junit.jupiter.api.Test;

public class DifferTest {

  private static String pathTo(String resourceName) throws Exception {
    return Path.of(
            Objects.requireNonNull(
                    DifferTest.class.getClassLoader().getResource(resourceName),
                    "Resource not found: " + resourceName)
                .toURI())
        .toString();
  }

  private static String expected(String fileName) throws IOException {
    try (InputStream stream =
        Objects.requireNonNull(
            DifferTest.class.getClassLoader().getResourceAsStream("expected/" + fileName))) {
      return new String(stream.readAllBytes(), StandardCharsets.UTF_8).stripTrailing();
    }
  }

  @Test
  void testStylishJson() throws Exception {
    String actual = Differ.generate(pathTo("file1.json"), pathTo("file2.json"), "stylish");
    assertEquals(expected("stylish.txt"), actual);
  }

  @Test
  void testStylishYaml() throws Exception {
    String actual = Differ.generate(pathTo("file1.yml"), pathTo("file2.yml"), "stylish");
    assertEquals(expected("stylish.txt"), actual);
  }

  @Test
  void testPlainJson() throws Exception {
    String actual = Differ.generate(pathTo("file1.json"), pathTo("file2.json"), "plain");
    assertEquals(expected("plain.txt"), actual);
  }

  @Test
  void testPlainYaml() throws Exception {
    String actual = Differ.generate(pathTo("file1.yml"), pathTo("file2.yml"), "plain");
    assertEquals(expected("plain.txt"), actual);
  }

  @Test
  void testJsonJson() throws Exception {
    String actual = Differ.generate(pathTo("file1.json"), pathTo("file2.json"), "json");
    assertEquals(expected("json.txt"), actual);
  }

  @Test
  void testJsonYaml() throws Exception {
    String actual = Differ.generate(pathTo("file1.yml"), pathTo("file2.yml"), "json");
    assertEquals(expected("json.txt"), actual);
  }

  @Test
  void testDefaultFormatJson() throws Exception {
    String actual = Differ.generate(pathTo("file1.json"), pathTo("file2.json"));
    assertEquals(expected("stylish.txt"), actual);
  }

  @Test
  void testDefaultFormatYaml() throws Exception {
    String actual = Differ.generate(pathTo("file1.yml"), pathTo("file2.yml"));
    assertEquals(expected("stylish.txt"), actual);
  }

  @Test
  void testUnknownFormat() throws Exception {
    String first = pathTo("file1.json");
    String second = pathTo("file2.json");
    assertThrows(IllegalArgumentException.class, () -> Differ.generate(first, second, "xml"));
  }

  @Test
  void testMissingFile() throws Exception {
    String first = pathTo("file1.json");
    String missing = Path.of(first).resolveSibling("missing.json").toString();
    assertThrows(IOException.class, () -> Differ.generate(first, missing));
  }
}
