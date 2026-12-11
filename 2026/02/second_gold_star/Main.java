import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

Map<Character, Integer> lettersStorage = new HashMap<>();
String colorWheel = "roygbv";

void main() throws Exception {
  Path path = Path.of("./input.txt");
  long totalDistance = 0;
  char current = 'r';
  String content = Files.readString(path);

  initLettersStorage(content);

  while (hasRemainingLetters()) {
    char next = findBestNextColor(current);
    totalDistance += distance(current, next);

    lettersStorage.put(next, lettersStorage.get(next) - 1);
    current = next;
  }

  System.out.println(totalDistance);
}

char findBestNextColor(char current) {
  char bestChar = 0;
  int maxDist = -1;

  for (Map.Entry<Character, Integer> entry : lettersStorage.entrySet()) {
    if (entry.getValue() > 0) {
      char candidate = entry.getKey();
      int dist = distance(current, candidate);

      if (dist > maxDist) {
        maxDist = dist;
        bestChar = candidate;
      }
    }
  }
  return bestChar;
}

boolean hasRemainingLetters() {
  for (int count : lettersStorage.values()) {
    if (count > 0) {
      return true;
    }
  }
  return false;
}

int distance(char current, char destination) {
  int icurrent = colorWheel.indexOf(current);
  int idestination = colorWheel.indexOf(destination);

  if (icurrent == -1 || idestination == -1) {
    return 0;
  }

  // c = 0, d = 5 == 5 (c + d / 0 + 5)
  // c = 1, d = 5 == 4 (d - c / 5 - 1)
  // c = 5, d = 0 == 1 (s - c / 6 - 5)
  // c = 5, d = 5 == 6

  int dist = (idestination - icurrent + 6) % 6;
  return dist == 0 ? 6 : dist;
}

void initLettersStorage(String content) {
  lettersStorage.put('r', 0);
  lettersStorage.put('o', 0);
  lettersStorage.put('y', 0);
  lettersStorage.put('g', 0);
  lettersStorage.put('b', 0);
  lettersStorage.put('v', 0);

  for (int i = 0; i < content.length(); i++) {
    char c = content.charAt(i);
    if (c == '\r' || c == '\n') {
      continue;
    }
    int oldValue = lettersStorage.get(c);
    lettersStorage.put(c, oldValue + 1);
  }
}
