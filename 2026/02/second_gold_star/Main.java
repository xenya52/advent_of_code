import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

Map<Character, Integer> lettersStorage = new HashMap<>();

void main() throws Exception {

  Path path = Path.of("./input.txt");
  long totalDistance = 0;
  char current = 'r';
  String content = Files.readString(path);

  initLettersStorage(content);

  for (int i = 0; i < content.length(); i++) {
    char c = content.charAt(i);
    if (c == '\r' || c == '\n') {
      continue;
    }
    totalDistance += distance(current, c);
    current = c;
  }

  System.out.println(totalDistance);
}

int distance(char current, char destination) {

  if (!lettersStorage.containsKey(current) || !lettersStorage.containsKey(destination)) {
    return 0;
  }

  int icurrent = lettersStorage.get(current);
  int idestination = lettersStorage.get(destination);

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
