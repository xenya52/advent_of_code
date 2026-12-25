import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// mby with regex
// [9] [*9] [/2] [1->9] [oct] [bksp]
// [X] = X stays X
// [*9] = * X multiplication
// [/7] = / X divison without % or 0
// [1->9] = X to Y Number replacement
// [oct] = Replaces current displayed X with octal
// [bksp] = Removes the rightes digit if theres only one digit itll will be replaced with 0

@FunctionalInterface
interface ButtonAction {
  int apply(int current);
}

record Button(String label, ButtonAction action) {

  private static final Pattern APPEND_PATTERN = Pattern.compile("^\\[(\\d+)\\]$");
  private static final Pattern MUL_PATTERN = Pattern.compile("^\\[\\*(\\d+)\\]$");
  private static final Pattern DIV_PATTERN = Pattern.compile("^\\[/(\\d+)\\]$");
  private static final Pattern REPLACE_PATTERN = Pattern.compile("^\\[(\\d+)->(\\d+)\\]$");

  static Button parse(String token) {
    String trimmed = token.trim();

    if (trimmed.equals("[oct]")) {
      return new Button(trimmed, value -> Integer.parseInt(Integer.toOctalString(value)));
    }

    if (trimmed.equals("[bksp]")) {
      return new Button(trimmed, value -> value < 10 ? 0 : value / 10);
    }

    Matcher m;

    m = APPEND_PATTERN.matcher(trimmed);

    if (m.matches()) {
      int digit = Integer.parseInt(m.group(1));
      String suffix = m.group(1);
      return new Button(trimmed, value -> {
        if (value == 0) {
          return digit;
        }
        return Integer.parseInt(value + suffix);
      });
    }

    m = MUL_PATTERN.matcher(trimmed);

    if (m.matches()) {
      int factor = Integer.parseInt(m.group(1));
      return new Button(trimmed, value -> value * factor);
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
        return Integer.parseInt(replaced);
      });
    }

    throw new IllegalArgumentException("Unbekannter Button: " + trimmed);
  }
}

class Microwave {
  private final List<Button> buttons;

  Microwave(List<Button> buttons) {
    this.buttons = buttons;
  }

  Set<Integer> reachableValues(int start, int maxPresses) {
    Set<Integer> visited = new HashSet<>();
    Set<Integer> frontier = new HashSet<>();

    visited.add(start);
    frontier.add(start);

    for (int press = 0; press < maxPresses; press++) {
      Set<Integer> nextFrontier = new HashSet<>();

      for (int current : frontier) {

        for (Button button : buttons) {
          int next = button.action().apply(current);
          if (visited.add(next)) {
            nextFrontier.add(next);
          }
        }
      }
      frontier = nextFrontier;
      if (frontier.isEmpty()) {
        break;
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
    Set<Integer> reachable = microwave.reachableValues(0, 3);

    long sum = 0;
    for (int value : reachable) {
      sum += value;
    }

    System.out.println("Sum" + sum);
  }
}
