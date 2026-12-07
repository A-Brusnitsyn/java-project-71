package hexlet.code.formatters;

import hexlet.code.Diff;
import java.util.ArrayList;
import java.util.List;

public class Plain {
  public String format(Diff diff) {
    List<String> lines = new ArrayList<>();

    for (String key : diff.getKeys()) {
      switch (diff.getType(key)) {
        case ADDED ->
            lines.add(
                "Property '" + key + "' was added with value: " + value(diff.getNewValue(key)));
        case REMOVED -> lines.add("Property '" + key + "' was removed");
        case CHANGED ->
            lines.add(
                "Property '"
                    + key
                    + "' was updated. From "
                    + value(diff.getOldValue(key))
                    + " to "
                    + value(diff.getNewValue(key)));
        case UNCHANGED -> {
          // unchanged properties are not shown in the plain format
        }
      }
    }

    return String.join("\n", lines);
  }

  private String value(Object value) {
    if (value == null) {
      return "null";
    }
    if (value.getClass() == String.class) {
      return "'" + value + "'";
    }
    String text = String.valueOf(value);
    if (text.startsWith("{") || text.startsWith("[")) {
      return "[complex value]";
    }
    return text;
  }
}
