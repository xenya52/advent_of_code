import java.nio.file.Files;

record Coordinat2D(int x, int y) {
  }

clas Grid{

}

class Square {

  int xStartCoordinate;
  int xEndCoordnate;

  int yStartCoordinate;
  int yEndCoordnate;

  public Square(int startX, int endX, int startY, int endY) {

    if (startX >= endX || startY >= endY)
      throw new IllegalArgumentException("Invalid length");

    this.xStartCoordinate = startX;
    this.xEndCoordnate = endX;

    this.yStartCoordinate = startY;
    this.yEndCoordnate = endY;

    if (!isSquare())
      throw new IllegalArgumentException("No square");
  }

  private boolean isSquare() {

    return xEndCoordnate - xStartCoordinate == yEndCoordnate - yStartCoordinate;
  }

  @Override
  public boolean equals(Object o) {

    if (this == o)
      return true;
    if (!(o instanceof Square square))
      return false;

    if (this.xStartCoordinate != square.xStartCoordinate)
      return false;
    if (this.xEndCoordnate != square.xEndCoordnate)
      return false;

    if (this.yStartCoordinate != square.yStartCoordinate)
      return false;
    if (this.yEndCoordnate != square.yEndCoordnate)
      return false;

    return true;
  }

}

void main() throws Exception {

  Path path = Path.of("./input.txt");
  List<String> lines = Files.readAllLines(path);

  // 2D grid from "non empty" lines
  int rows = lines.size();
  int cols = lines.get(0).length();
  char[][] grid = new char[rows][cols];

  for (int y = 0; y < rows; y++) {
    grid[y] = lines.get(y).toCharArray();
  }

  // find squares
  List<Square> foundSquares = new ArrayList<>();

  for (int startY = 0; startY < rows; startY++) {

    for (int startX = 0; startX < cols; startX++) {

      if (grid[startY][startX] != '#')
        continue;

      // every valid side lengt that stays within grid bounds
      int maxLen = Math.min(rows - 1 - startY, cols - 1 - startX);

      for (int len = 1; len <= maxLen; len++) {
        int endX = startX + len;
        int endY = startY + len;

        if (grid[startY][endX] == '#' &&
            grid[endY][startX] == '#' &&
            grid[endY][endX] == '#') {
          foundSquares.add(new Square(startX, endX, startY, endY));
        }
      }
    }
  }

  System.out.println("squares size = " + foundSquares.size());
}
