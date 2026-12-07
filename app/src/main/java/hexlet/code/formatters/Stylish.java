package hexlet.code.formatters;

import hexlet.code.Diff;

public class Stylish {
  public String format(Diff diff) {
    StringBuilder result = new StringBuilder("{\n");

    for (String key : diff.getKeys()) {
      switch (diff.getType(key)) {
        case ADDED -> line(result, "+", key, diff.getNewValue(key));
        case REMOVED -> line(result, "-", key, diff.getOldValue(key));
        case UNCHANGED ->
            result
                .append("    ")
                .append(key)
                .append(": ")
                .append(diff.getOldValue(key))
                .append("\n");
        case CHANGED -> {
          line(result, "-", key, diff.getOldValue(key));
          line(result, "+", key, diff.getNewValue(key));
        }
      }
    }

    result.append("}");
    return result.toString();
  }

  private void line(StringBuilder result, String sign, String key, Object value) {
    result
        .append("  ")
        .append(sign)
        .append(" ")
        .append(key)
        .append(": ")
        .append(value)
        .append("\n");
  }
}
