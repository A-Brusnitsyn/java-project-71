import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Objects;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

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

  @ParameterizedTest(name = "{0} и {1} -> формат={2} (ожидается {3})")
  @MethodSource("diffCasesWithFormat")
  void testGenerateWithFormat(
      String firstFile, String secondFile, String format, String expectedFile) throws Exception {
    String actual = hexlet.code.Differ.generate(pathTo(firstFile), pathTo(secondFile), format);
    assertEquals(expected(expectedFile), actual);
  }

  static Stream<Arguments> diffCasesWithFormat() {
    return Stream.of(
        Arguments.of("file1.json", "file2.json", "stylish", "stylish.txt"),
        Arguments.of("file1.yml", "file2.yml", "stylish", "stylish.txt"),
        Arguments.of("file1.json", "file2.json", "plain", "plain.txt"),
        Arguments.of("file1.yml", "file2.yml", "plain", "plain.txt"),
        Arguments.of("file1.json", "file2.json", "json", "json.txt"),
        Arguments.of("file1.yml", "file2.yml", "json", "json.txt"));
  }

  @ParameterizedTest(name = "формат по умолчанию для {0} и {1}")
  @MethodSource("defaultFormatCases")
  void testGenerateDefaultFormat(String firstFile, String secondFile, String expectedFile)
      throws Exception {
    String actual = hexlet.code.Differ.generate(pathTo(firstFile), pathTo(secondFile));
    assertEquals(expected(expectedFile), actual);
  }

  static Stream<Arguments> defaultFormatCases() {
    return Stream.of(
        Arguments.of("file1.json", "file2.json", "stylish.txt"),
        Arguments.of("file1.yml", "file2.yml", "stylish.txt"));
  }

  @Test
  void testUnknownFormat() throws Exception {
    String first = pathTo("file1.json");
    String second = pathTo("file2.json");
    assertThrows(
        IllegalArgumentException.class, () -> hexlet.code.Differ.generate(first, second, "xml"));
  }

  @Test
  void testMissingFile() throws Exception {
    String first = pathTo("file1.json");
    String missing = Path.of(first).resolveSibling("missing.json").toString();
    assertThrows(IOException.class, () -> hexlet.code.Differ.generate(first, missing));
  }
}
