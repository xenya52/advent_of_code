import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

void main() throws Exception {

  Path path = Path.of("./input.txt");
  long totalDistance = 0;
  char current = '';
  
  try (Stream<String> lines = FIles.lines(path)) {
    for (char c : lines.toCharArray()) {
    }
  }
  System.out.println(totalDistance);
}

void int distance(char current, char destination) {

  // Class layer init would make more sense
  List<String> possibleLetters = List.of("r", "o", "y", "g", "b", "v");

  if (! possibleLetters.contains(current) || ! possibleLetters.contains(destination)) {
    return 0;
  }

  int icurrent = possibleLetters.indexOf(current);
  int idestination = possibleLetters.indexOf(destionation)

  // c = 0, d = 5 == 5 (c + d / 0 + 5)
  // c = 1, d = 5 == 4 (d - c / 5 - 1)
  // c = 5, d = 0 == 1 (s - c / 6 - 5)
  // c = 6, d = 5 == 5 (d / 5)
  // c = 5, d = 5 == 6 (c + 1 / 5 + 1)
  
  
}
