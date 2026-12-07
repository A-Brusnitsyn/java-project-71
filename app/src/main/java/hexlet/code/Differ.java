package hexlet.code;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class Differ {
  private static final String DEFAULT_FORMAT = "stylish";

  public static String generate(String filepath1, String filepath2) throws IOException {
    return generate(filepath1, filepath2, DEFAULT_FORMAT);
  }

  public static String generate(String filepath1, String filepath2, String format)
      throws IOException {
    Path path1 = Path.of(filepath1);
    Path path2 = Path.of(filepath2);
    String dataFormat1 = getFormat(path1);
    String dataFormat2 = getFormat(path2);
    String content1 = Files.readString(path1);
    String content2 = Files.readString(path2);

    Map<String, Object> data1 = Parser.parse(content1, dataFormat1);
    Map<String, Object> data2 = Parser.parse(content2, dataFormat2);

    Diff diff = Diff.of(data1, data2);

    return Formatter.format(diff, format);
  }

  private static String getFormat(Path path) {
    String filename = path.getFileName().toString();
    int lastDotIndex = filename.lastIndexOf('.');
    if (lastDotIndex == -1) {
      return "";
    }
    return filename.substring(lastDotIndex + 1);
  }
}
