import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

record Coordinat2D(int x, int y) implements Comparable<Coordinat2D> {
  @Override
  public int compareTo(Coordinat2D other) {
    return this.x != other.x ? Integer.compare(this.x, other.x) : Integer.compare(this.y, other.y);
  }
}

boolean inBounds(int x, int y, int cols, int rows) {
  return x >= 0 && x < cols && y >= 0 && y < rows;
}

void main() throws Exception {

  Path path = Path.of("./input.txt");
  List<String> lines = Files.readAllLines(path).stream()
      .filter(line -> !line.isEmpty())
      .toList();

  int rows = lines.size();
  int cols = lines.get(0).length();
  char[][] grid = new char[rows][cols];
  List<Coordinat2D> trees = new ArrayList<>();

  for (int y = 0; y < rows; y++) {
    grid[y] = lines.get(y).toCharArray();

    for (int x = 0; x < cols; x++) {
      if (grid[y][x] == '#') {
        trees.add(new Coordinat2D(x, y));
      }
    }
  }

  Set<List<Coordinat2D>> uniqueSquares = new HashSet<>();

  for (Coordinat2D a : trees) {

    for (Coordinat2D b : trees) {

      if (a.equals(b)) {
        continue;
      }

      int dx = b.x() - a.x();
      int dy = b.y() - a.y();

      int x3 = a.x() - dy;
      int y3 = a.y() + dx;

      int x4 = b.x() - dy;
      int y4 = b.y() + dx;

      if (inBounds(x3, y3, cols, rows) && inBounds(x4, y4, cols, rows)
          && grid[y3][x3] == '#' && grid[y4][x4] == '#') {
        List<Coordinat2D> corners = Arrays.asList(a, b, new Coordinat2D(x3, y3), new Coordinat2D(x4, y4));

        corners.sort(null);
        uniqueSquares.add(corners);
      }
    }
  }

  System.out.println("squares = " + uniqueSquares.size());
}
