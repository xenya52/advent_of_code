import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

void main() throws Exception {

  Path path = Path.of("./input.txt");
  Map<Long, Integer> counts = new HashMap<>();

  try (Stream<String> lines = Files.lines(path)) {
    lines.filter(line -> !line.isBlank())
        .map(line -> Long.parseLong(line.trim()))
        .forEach(id -> counts.merge(id, 1, Integer::sum));
  }

  long result = counts.entrySet().stream()
      .sorted(Map.Entry.<Long, Integer>comparingByValue().reversed())
      .limit(3)
      .mapToLong(Map.Entry::getKey)
      .reduce(1L, (a, b) -> a * b);

  System.out.println(result);
}
