import static org.junit.Assert.*;
import org.junit.Test;

public class ExplorerSearchTest {
    @Test
    public void testReachableArea_someUnreachable() {
        int[][] island = {
            {1,1,1,3,1,1},
            {3,2,3,1,3,1},
            {1,1,1,1,3,3},
            {3,1,2,1,0,1},
            {1,1,1,2,1,1},
        };
        int actual = ExplorerSearch.reachableArea(island);
        assertEquals(14, actual);
    }

     @Test
    public void testReachableArea_noStart() {
        int[][] island = {
            {1,1,1,3,1,1},
            {3,2,3,1,3,1},
            {1,1,1,1,2,3},
            {3,1,2,2,1,2},
            {1,1,1,2,1,3},
        };
        int actual = ExplorerSearch.reachableArea(island);
        assertEquals(0, actual);
    }

    @Test
    public void testReachableArea_halfArea() {
        int[][] island = {
            {2,3,2,2,3,3},
            {3,2,3,3,2,2},
            {2,2,2,1,1,1},
            {1,1,1,1,0,1},
            {1,1,1,1,1,1},
        };
        int actual = ExplorerSearch.reachableArea(island);
        assertEquals(15, actual);
    }

    @Test
    public void testReachableArea_startTrappedByMountains() {
        int[][] island = {
        {3, 3, 3},
        {3, 0, 3},
        {3, 3, 3}
        };
        int actual = ExplorerSearch.reachableArea(island);
        assertEquals(1, actual); 
}

    @Test
        public void testReachableArea_entireIslandWalkable() {
        int[][] island = {
        {0, 1, 1},
        {1, 1, 1},
        {1, 1, 1}
        };
        int actual = ExplorerSearch.reachableArea(island);
        assertEquals(9, actual);
}

}
