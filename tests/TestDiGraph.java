import org.junit.jupiter.api.Test;
import static com.google.common.truth.Truth.assertThat;
import main.DiGraph;

public class TestDiGraph {
    @Test
    public void TestAll(){
        DiGraph dg=new DiGraph(6);
        dg.addEdge(0,1);
        dg.addEdge(0,2);
        dg.addEdge(1,3);
        dg.addEdge(2,5);
        dg.addEdge(5,4);
        dg.addEdge(1,4);
        assertThat(dg.reachableNode(0)).containsExactly(0,1,2,3,4,5);
        assertThat(dg.reachableNode(1)).containsExactly(1,3,4);
        assertThat(dg.reachableNode(2)).containsExactly(2,4,5);
        assertThat(dg.reachableNode(3)).containsExactly(3);
        assertThat(dg.reachableNode(4)).containsExactly(4);
        assertThat(dg.reachableNode(5)).containsExactly(4,5);
    }
}
