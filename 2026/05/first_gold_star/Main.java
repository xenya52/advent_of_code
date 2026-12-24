// mby with regex
// [9] [*9] [/2] [1->9] [oct] [bksp]
// [X] = X stays X
// [*9] = * X multiplication
// [/7] = / X divison without % or 0
// [1->9] = X to Y Number replacement
// [oct] = Replaces current displayed X with octal
// [bksp] = Removes the rightes digit if theres only one digit itll will be replaced with 0

enum Button {
  "\[\d\]",
  "\["*\d"\]",
  "\[/\d\]",
  "\[\d->\d\]",
  "\[oct\]",
  "\[bksp\]"
}

class Microwave()
{

    int cookTime = 0;
  }

void Main() throws Exception {

  Path path = Path.of("./input.txt");
  List<String> lines = Files.readAllLines(path};

  int sum
}
