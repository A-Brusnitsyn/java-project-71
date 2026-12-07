package hexlet.code;

import java.util.*;

public class Diff {
  public enum ChangeType {
    ADDED,
    REMOVED,
    UNCHANGED,
    CHANGED
  }

  private final Map<String, Object> first;
  private final Map<String, Object> second;
  private final List<String> keys;
  private final Map<String, ChangeType> types;

  private Diff(
      Map<String, Object> first,
      Map<String, Object> second,
      List<String> keys,
      Map<String, ChangeType> types) {
    this.first = first;
    this.second = second;
    this.keys = List.copyOf(keys);
    this.types = Map.copyOf(types);
  }

  public List<String> getKeys() {
    return keys;
  }

  public ChangeType getType(String key) {
    return types.get(key);
  }

  public Object getOldValue(String key) {
    return first.get(key);
  }

  public Object getNewValue(String key) {
    return second.get(key);
  }

  public static Diff of(Map<String, Object> first, Map<String, Object> second) {
    TreeSet<String> keySet = new TreeSet<>(first.keySet());
    keySet.addAll(second.keySet());

    List<String> keys = new ArrayList<>(keySet);
    Map<String, ChangeType> types = new LinkedHashMap<>();

    for (String key : keys) {
      boolean inFirst = first.containsKey(key);
      boolean inSecond = second.containsKey(key);

      if (!inFirst) {
        types.put(key, ChangeType.ADDED);
      } else if (!inSecond) {
        types.put(key, ChangeType.REMOVED);
      } else if (Objects.equals(first.get(key), second.get(key))) {
        types.put(key, ChangeType.UNCHANGED);
      } else {
        types.put(key, ChangeType.CHANGED);
      }
    }

    return new Diff(first, second, keys, types);
  }
}
