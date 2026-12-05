import java.util.*;

public final class CampusWalk {
    record Edge(String node, int minutes) {}
    record Route(int minutes, List<String> stops) {}
    private record Step(String node, int minutes) {}

    static Map<String, List<Edge>> demoMap() {
        Map<String, List<Edge>> map = new TreeMap<>();
        for (String name : List.of("gate", "hall", "library", "garden", "studio"))
            map.put(name, new ArrayList<>());
        link(map, "gate", "library", 8);
        link(map, "gate", "hall", 2);
        link(map, "hall", "library", 3);
        link(map, "hall", "garden", 4);
        link(map, "garden", "library", 2);
        return map;
    }

    private static void link(Map<String, List<Edge>> map, String a, String b, int minutes) {
        map.get(a).add(new Edge(b, minutes));
        map.get(b).add(new Edge(a, minutes));
    }

    static Optional<Route> shortest(Map<String, List<Edge>> map, String from, String to) {
        if (!map.containsKey(from) || !map.containsKey(to))
            throw new IllegalArgumentException("Unknown stop. Choose from: " + String.join(", ", map.keySet()));
        Map<String, Integer> best = new HashMap<>();
        Map<String, String> previous = new HashMap<>();
        Queue<Step> pending = new PriorityQueue<>(Comparator.comparingInt(Step::minutes).thenComparing(Step::node));
        best.put(from, 0);
        pending.add(new Step(from, 0));
        while (!pending.isEmpty()) {
            Step current = pending.remove();
            if (current.minutes() != best.get(current.node())) continue;
            if (current.node().equals(to)) {
                LinkedList<String> path = new LinkedList<>();
                for (String node = to; node != null; node = previous.get(node)) path.addFirst(node);
                return Optional.of(new Route(current.minutes(), List.copyOf(path)));
            }
            for (Edge edge : map.get(current.node())) {
                int next = current.minutes() + edge.minutes();
                if (next < best.getOrDefault(edge.node(), Integer.MAX_VALUE)) {
                    best.put(edge.node(), next);
                    previous.put(edge.node(), current.node());
                    pending.add(new Step(edge.node(), next));
                }
            }
        }
        return Optional.empty();
    }

    public static void main(String[] args) {
        if (args.length != 0 && args.length != 2) {
            System.err.println("Usage: CampusWalk [from to]");
            System.exit(2);
        }
        String from = args.length == 0 ? "gate" : args[0];
        String to = args.length == 0 ? "library" : args[1];
        try {
            Optional<Route> result = shortest(demoMap(), from, to);
            if (result.isEmpty()) {
                System.out.println("No walkable route: " + from + " -> " + to);
                return;
            }
            Route route = result.orElseThrow();
            System.out.printf("%s (%d minutes)%n", String.join(" -> ", route.stops()), route.minutes());
        } catch (IllegalArgumentException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }
}
