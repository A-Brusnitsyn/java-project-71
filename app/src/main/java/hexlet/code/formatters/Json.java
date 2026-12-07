package hexlet.code.formatters;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.util.DefaultIndenter;
import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import com.fasterxml.jackson.databind.ObjectMapper;
import hexlet.code.Diff;
import java.util.*;

public class Json {
  private static final ObjectMapper MAPPER = new ObjectMapper();
  private static final DefaultPrettyPrinter PRETTY_PRINTER =
      new DefaultPrettyPrinter().withObjectIndenter(new DefaultIndenter("  ", "\n"));

  public String format(Diff diff) {
    List<Map<String, Object>> result = new ArrayList<>();

    for (String key : diff.getKeys()) {
      Map<String, Object> item = new LinkedHashMap<>();
      item.put("key", key);

      switch (diff.getType(key)) {
        case ADDED -> {
          item.put("type", "added");
          item.put("value", diff.getNewValue(key));
        }
        case REMOVED -> {
          item.put("type", "removed");
          item.put("value", diff.getOldValue(key));
        }
        case UNCHANGED -> {
          item.put("type", "unchanged");
          item.put("value", diff.getOldValue(key));
        }
        case CHANGED -> {
          item.put("type", "changed");
          item.put("oldValue", diff.getOldValue(key));
          item.put("newValue", diff.getNewValue(key));
        }
      }

      result.add(item);
    }

    try {
      return MAPPER.writerWithDefaultPrettyPrinter().writeValueAsString(result);
    } catch (JsonProcessingException e) {
      throw new RuntimeException("Failed to serialize diff to JSON", e);
    }
  }
}
