import main.DirectedGraph;
import org.junit.jupiter.api.Test;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DirectedGraphTest {

    @Test
    public void testReachable() {
        DirectedGraph graph = new DirectedGraph();
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);
        assertEquals(
                Set.of(0, 1, 2, 3, 4),
                graph.reachableFrom(Set.of(0))
        );
        assertEquals(
                Set.of(1, 3),
                graph.reachableFrom(Set.of(1))
        );
        assertEquals(
                Set.of(3, 4),
                graph.reachableFrom(Set.of(3, 4))
        );
    }

    @Test
    public void testCycle() {
        DirectedGraph graph = new DirectedGraph();
        graph.addEdge(0, 1);
        graph.addEdge(1, 2);
        graph.addEdge(2, 0);
        assertEquals(
                Set.of(0, 1, 2),
                graph.reachableFrom(Set.of(0))
        );
    }
}
