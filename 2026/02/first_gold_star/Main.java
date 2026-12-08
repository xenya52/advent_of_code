import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

void main() throws Exception {
  Path path = Path.of("./input.txt");
  long totalDistance = 0;
  char current = 'r';

  String content = Files.readString(path);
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
  List<Character> possibleLetters = List.of('r', 'o', 'y', 'g', 'b', 'v');

  if (!possibleLetters.contains(current) || !possibleLetters.contains(destination)) {
    return 0;
  }

  int icurrent = possibleLetters.indexOf(current);
  int idestination = possibleLetters.indexOf(destination);

  // c = 0, d = 5 == 5 (c + d / 0 + 5)
  // c = 1, d = 5 == 4 (d - c / 5 - 1)
  // c = 5, d = 0 == 1 (s - c / 6 - 5)
  // c = 5, d = 5 == 6

  int dist = (idestination - icurrent + 6) % 6;
  return dist == 0 ? 6 : dist;
}
