package hexlet.code.formatters;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import hexlet.code.Diff;
import java.util.*;

public class Json {
  private static final ObjectMapper MAPPER = new ObjectMapper();

  public String format(Diff diff) {
    List<Map<String, Object>> result = new ArrayList<>();

    for (String key : diff.getKeys()) {
      Map<String, Object> entry = new LinkedHashMap<>();
      entry.put("key", key);

      if (!diff.inFirst(key)) {
        entry.put("type", "added");
        entry.put("value", diff.getNewValue(key));
      } else if (!diff.inSecond(key)) {
        entry.put("type", "removed");
        entry.put("value", diff.getOldValue(key));
      } else if (Objects.equals(diff.getOldValue(key), diff.getNewValue(key))) {
        entry.put("type", "unchanged");
        entry.put("value", diff.getOldValue(key));
      } else {
        entry.put("type", "changed");
        entry.put("oldValue", diff.getOldValue(key));
        entry.put("newValue", diff.getNewValue(key));
      }

      result.add(entry);
    }

    try {
      return MAPPER.writerWithDefaultPrettyPrinter().writeValueAsString(result);
    } catch (JsonProcessingException e) {
      throw new RuntimeException("Failed to serialize diff to JSON", e);
    }
  }
}
