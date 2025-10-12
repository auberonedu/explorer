import java.util.ArrayList;
import java.util.List;

public class ExplorerSearch {

    /**
     * Returns how much land area an explorer can reach on a rectangular island.
     * 
     * The island is represented by a rectangular int[][] that contains
     * ONLY the following nunbers:
     * 
     * '0': represents the starting location of the explorer
     * '1': represents a field the explorer can walk through
     * '2': represents a body of water the explorer cannot cross
     * '3': represents a mountain the explorer cannot cross
     * 
     * The explorer can move one square at a time: up, down, left, or right.
     * They CANNOT move diagonally.
     * They CANNOT move off the edge of the island.
     * They CANNOT move onto a a body of water or mountain.
     * 
     * This method should return the total number of spaces the explorer is able
     * to reach from their starting location. It should include the starting
     * location of the explorer.
     * 
     * For example
     * 
     * @param island the locations on the island
     * @return the number of spaces the explorer can reach
     */
    
    
     public static int reachableArea(int[][] island) {
        int[] start = explorerLocation(island);
        boolean[][] visited = new boolean[island.length][island[0].length];
        return reachableArea(island, start, visited);
    }
    
    private static int reachableArea(int[][] island, int[] pos, boolean[][] visited) {
        int r = pos[0];
        int c = pos[1];

         if(r < 0 || r >= island.length || c < 0 || c >= island[0].length){
        return 0;
    }

    if (island[r][c] == 2 || island[r][c] == 3|| visited[r][c]){
        return 0;
    }

    visited[r][c] = true;

    int count = 1;
 
    int[][] moves = {
        {-1, 0}, //Up
        {1, 0}, //Down
        {0, 1}, //Right
        {0, -1} //Left
    };

    for (int[] move : moves) {
        int newRow = r + move[0];
        int newCol = c + move[1];
        count += reachableArea(island, new int[]{newRow, newCol}, visited);
    }
    return count;
}

private static int[] explorerLocation(int[][] island) {
    for (int r = 0; r < island.length; r++) {
        for (int c = 0; c < island[0].length; c++) {
            if (island[r][c] == 0) {
                return new int[]{r, c};
            }
        }
    }
    return new int[]{-1, -1};
    }
}