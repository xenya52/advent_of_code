import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

interface ButtonAction {
  int apply(int current);
}

record Button(String label, ButtonAction action) {

  private static final int MAX_VALUE = 9999;
  private static final Pattern APPEND_PATTERN = Pattern.compile("^\\[(\\d+)\\]$");
  private static final Pattern MUL_PATTERN = Pattern.compile("^\\[\\*(\\d+)\\]$");
  private static final Pattern DIV_PATTERN = Pattern.compile("^\\[/(\\d+)\\]$");
  private static final Pattern REPLACE_PATTERN = Pattern.compile("^\\[(\\d+)->(\\d+)\\]$");

  static Button parse(String token) {

    String trimmed = token.trim();

    if (trimmed.equals("[oct]")) {
      return new Button(trimmed, value -> clamp(Integer.parseInt(Integer.toOctalString(value)), value));
    }

    if (trimmed.equals("[bksp]")) {
      return new Button(trimmed, value -> value < 10 ? 0 : value / 10);
    }

    Matcher m = APPEND_PATTERN.matcher(trimmed);

    if (m.matches()) {
      int digit = Integer.parseInt(m.group(1));
      String suffix = m.group(1);
      return new Button(trimmed, value -> {
        int next = value == 0 ? digit : Integer.parseInt(value + suffix);
        return clamp(next, value);
      });
    }

    m = MUL_PATTERN.matcher(trimmed);

    if (m.matches()) {
      int factor = Integer.parseInt(m.group(1));
      return new Button(trimmed, value -> clamp(value * factor, value));
    }

    m = DIV_PATTERN.matcher(trimmed);

    if (m.matches()) {
      int divisor = Integer.parseInt(m.group(1));
      return new Button(trimmed, value -> divisor == 0 ? value : value / divisor);
    }

    m = REPLACE_PATTERN.matcher(trimmed);
    if (m.matches()) {
      String from = m.group(1);
      String to = m.group(2);
      return new Button(trimmed, value -> {
        String replaced = Integer.toString(value).replace(from, to);
        int next = Integer.parseInt(replaced);
        return clamp(next, value);
      });
    }

    throw new IllegalArgumentException("Unbekannter Button: " + trimmed);
  }

  private static int clamp(int candidate, int fallback) {
    if (candidate < 0 || candidate > MAX_VALUE) {
      return fallback;
    }
    return candidate;
  }
}

class Microwave {
  private final List<Button> buttons;

  Microwave(List<Button> buttons) {
    this.buttons = buttons;
  }

  Set<Integer> reachableAll(int start) {
    Set<Integer> visited = new HashSet<>();
    Queue<Integer> queue = new ArrayDeque<>();

    visited.add(start);
    queue.add(start);

    while (!queue.isEmpty()) {
      int current = queue.poll();

      for (Button button : buttons) {
        int next = button.action().apply(current);

        if (visited.add(next)) {
          queue.add(next);
        }
      }
    }

    return visited;
  }
}

public class Main {

  public static void main(String[] args) throws IOException {

    Path path = Path.of("./input.txt");
    List<String> lines = Files.readAllLines(path);

    List<Button> buttons = new ArrayList<>();

    for (String line : lines) {
      String cleaned = line.trim();
      if (cleaned.isEmpty()) {
        continue;
      }

      for (String token : cleaned.split("\\s+")) {
        buttons.add(Button.parse(token));
      }
    }

    Microwave microwave = new Microwave(buttons);
    Set<Integer> reachable = microwave.reachableAll(0);

    long sum = 0;

    for (int value : reachable) {
      sum += value;
    }

    System.out.println("Sum " + sum);
  }
}
