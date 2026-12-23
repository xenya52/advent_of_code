import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Collectors;

void main() throws IOException {
  Path path = Path.of("./input.txt");

  String giantBarcode = Files.readAllLines(path).stream()
      .map(String::trim)
      .filter(line -> !line.isEmpty())
      .collect(Collectors.joining());

  int shortestInstructions = findShortestPeriod(giantBarcode);
  System.out.println(shortestInstructions);
}

int findShortestPeriod(String barcode) {
  int n = barcode.length();

  for (int p = 1; p <= n; p++) {
    if (isValidPeriod(barcode, p)) {
      return p;
    }
  }

  return n;
}

boolean isValidPeriod(String barcode, int p) {
  char[] pattern = new char[p];

  for (int i = 0; i < barcode.length(); i++) {
    char c = barcode.charAt(i);

    if (c == '?') {
      continue;
    }

    int slot = i % p;

    if (pattern[slot] == 0) {
      pattern[slot] = c;
    } else if (pattern[slot] != c) {
      return false;
    }
  }

  return true;
}
