import java.io.File;
import java.util.ArrayList;

// 7-8      = 7 is connected to 8
// 6-9,8    = 6 is connected to 9 and 8
// 1-4,6    = 1 is connected to 4 and 6
// 5-7,6,2  = 5 is connected to 7 and 6 and 2
// 9-2,4    = 9 is connected to 2 and 4
// 3-1      = 3 is connected to 1
// 8-3      = 8 is connected to 3
// = find the central digit

class Light() {

  int id;
  int left;
  int right;
  int up;
  int down;
}

void main() {
  File file = new File("./input.txt");
  List<String> lines = file.readAllLines(path);

  List<Light> lights = new ArrayList<>();

  for (String line : lines) {
  }
}
