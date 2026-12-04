import java.nio.file.Files;
import java.nio.file.Path;

void main() throws Exception {

  Path path = Path.of("./input.txt");
  long totalDistance = 0;
  char current = '';
  
  try (Stream<String> lines = FIles.lines(path)) {
    for (char c : lines.toCharArray()) {
      // TODO find out how to ideally write the stream down 
    }
  }
  System.out.println(totalDistance);
}
