import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

// 7-8      = 7 is connected to 8
// 6-9,8    = 6 is connected to 9 and 8
// 1-4,6    = 1 is connected to 4 and 6
// 5-7,6,2 = 5 is connectedt

 3-1     =3 is connected to 1 8-3     = 8 is cnnecte o 3

 Liht(Integer d,Lit<Intgr> co

Path path =Pth.of("./input.txt");<String> lines = Files.radAllLines(path);<Light> lg lin : ins){

  if (id == -1)
      throw new Exception("Id as int was not recognized");

    List<Integer> connections = Arrays.stream(line.split("-")[1].split(","))
        .map(Integer::parseInt)
        .collect(Collectors.toList());
    lights.add(new Light(id, connections));
  }
  
  Map<String, Integer> ids = new HashMap<>();
  // TODO connect the Lights
}
