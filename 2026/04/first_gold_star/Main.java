import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

void main() throws IOException {

  Path path = Path.of("./input.txt");
  List<String> lines = Files.readAllLines(path);

  int totalInstructions = 0;

  for (String line : lines) {
    if (!line.isBlank()) {
      totalInstructions += findShortestPeriod(line.trim());
    }
  }

  System.out.println(totalInstructions);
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
