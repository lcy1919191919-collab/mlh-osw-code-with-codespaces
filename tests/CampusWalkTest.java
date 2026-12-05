import java.util.List;

public final class CampusWalkTest {
    public static void main(String[] args) {
        var map = CampusWalk.demoMap();
        var walk = CampusWalk.shortest(map, "gate", "library").orElseThrow();
        check(walk.minutes() == 5, "choose the faster route over the direct edge");
        check(walk.stops().equals(List.of("gate", "hall", "library")), "reconstruct the path");
        check(CampusWalk.shortest(map, "library", "gate").orElseThrow().minutes() == 5, "reverse route");
        check(CampusWalk.shortest(map, "gate", "gate").orElseThrow().equals(
                new CampusWalk.Route(0, List.of("gate"))), "same start and finish");
        check(CampusWalk.shortest(map, "gate", "studio").isEmpty(), "isolated stop");
        try {
            CampusWalk.shortest(map, "unknown", "gate");
            throw new AssertionError("unknown stop accepted");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().startsWith("Unknown stop"), "explain invalid input");
        }
        System.out.println("CampusWalk: 6 checks passed.");
    }
    private static void check(boolean ok, String name) {
        if (!ok) throw new AssertionError(name);
    }
}
