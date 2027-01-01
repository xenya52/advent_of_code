import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.stream.Collectors;

// 7-8      = 7 is connected to 8
// 6-9,8    = 6 is connected to 9 and 8
// 1-4,6    = 1 is connected to 4 and 6
// 5-7,6,2  = 5 is connected to 7 and 6 and 2
// 9-2,4    = 9 is connected to 2 and 4
// 3-1      = 3 is connected to 1
// 8-3      = 8 is connected to 3
// = find the central digit

record Light(Integer id, List<Integer> connections) {
}

void main() throws Exception {

  Path path = Path.of("./input.txt");
  List<String> lines = Files.readAllLines(path);
  List<Light> lights = new ArrayList<>();

  for (String line : lines) {
    String trimmed = line.trim();
    if (trimmed.isEmpty())
      continue;
    int id = Integer.valueOf(trimmed.split("-")[0]);

    if (id == -1)
      throw new Exception("Id as int was not recognized");

    List<Integer> connections = Arrays.stream(trimmed.split("-")[1].split(","))
        .map(String::trim)
        .map(Integer::parseInt)
        .collect(Collectors.toList());
    lights.add(new Light(id, connections));
  }

  for (Light light : lights) {

    // light has connection light has own id
    // find out all "true" connections
    // if connection n is in light with id m than m must be written into n!

    for (var lightConnection : new ArrayList<>(light.connections)) {

      for (Light inspectingLight : lights) {

        if (inspectingLight.id.equals(lightConnection)) {
          if (!inspectingLight.connections.contains(light.id)) {
            inspectingLight.connections.add(light.id);
          }
          // System.out
          // .println(String.format("Found a new light! lightId=%s, lightConnection=%s,
          // inspectingLight=%s",
          // light.id, lightConnection, inspectingLight));
        }
      }
    }
  }

  Map<Integer, Set<Integer>> graph = new HashMap<>();
  for (Light light : lights) {
    graph.computeIfAbsent(light.id, k -> new HashSet<>()).addAll(light.connections);
    for (Integer conn : light.connections) {
      graph.computeIfAbsent(conn, k -> new HashSet<>()).add(light.id);
    }
  }

  List<Integer> allIds = new ArrayList<>(graph.keySet());
  int centerId = -1;
  int bestEccentricity = Integer.MAX_VALUE;
  int bestSumDist = Integer.MAX_VALUE;

  for (int candidate : allIds) {
    Map<Integer, Integer> dist = new HashMap<>();
    Queue<Integer> queue = new ArrayDeque<>();
    dist.put(candidate, 0);
    queue.add(candidate);

    while (!queue.isEmpty()) {
      int current = queue.poll();
      int d = dist.get(current);
      for (int next : graph.getOrDefault(current, Set.of())) {
        if (!dist.containsKey(next)) {
          dist.put(next, d + 1);
          queue.add(next);
        }
      }
    }

    if (dist.size() != graph.size()) {
      continue;
    }

    int eccentricity = 0;
    int sumDist = 0;
    for (int d : dist.values()) {
      if (d > eccentricity)
        eccentricity = d;
      sumDist += d;
    }

    if (eccentricity < bestEccentricity
        || (eccentricity == bestEccentricity && sumDist < bestSumDist)
        || (eccentricity == bestEccentricity && sumDist == bestSumDist && candidate < centerId)) {
      bestEccentricity = eccentricity;
      bestSumDist = sumDist;
      centerId = candidate;
    }
  }

  System.out.println("lines=" + lines.size() + ", nodes=" + graph.size() + ", bestEcc=" + bestEccentricity
      + ", bestSum=" + bestSumDist);
  System.out.println(centerId);
}
