/**
 * Created with IntelliJ IDEA.
 * User: Rasmus
 * Date: 08-08-2014
 * Time: 23:31
 */
public class Tile {

    private int index;
    private int[][] grid;

    public Tile(int index, int[][] grid) {
        this.index = index;
        this.grid = grid;
    }

    public int getIndex() {
        return index;
    }

    public int[][] getGrid() {
        return grid;
    }

    public boolean equals(Tile tile) {
        int[][] grid1 = this.getGrid();
        int[][] grid2 = tile.getGrid();
        if (grid1 == null || grid2 == null || grid1.length != grid2.length || grid1[0].length != grid2[0].length) {
            return false;
        }
        for (int j = 0; j < grid1.length; j++) {
            for (int i = 0; i < grid1[0].length; i++) {
                if (grid1[j][i] != grid2[j][i]) {
                    return false;
                }
            }
        }
        return true;
    }

    public int getBackColor() {
        int[] colorCounts = getColorCounts();
        for (int i = 0; i < colorCounts.length; i++) {
            if (colorCounts[i] > 0) {
                return i;
            }
        }
        return 0;
    }

    public int getForeColor() {
        int backColor = getBackColor();
        int[] colorCounts = getColorCounts();
        for (int i = 0; i < colorCounts.length; i++) {
            if (i != backColor && colorCounts[i] > 0) {
                return i;
            }
        }
        return 0;
    }

    private int[] getColorCounts() {
        int[] colors = new int[16];
        for (int j = 0; j < grid.length; j++) {
            for (int i = 0; i < grid[j].length; i++) {
                colors[grid[j][i]]++;
            }
        }
        return colors;
    }

    public int[] getBitmap() {
        int[] bitmap = new int[grid.length];
        int foreColor = getForeColor();
        for (int j = 0; j < grid.length; j++) {
            for (int i = 0; i < grid[j].length; i++) {
                bitmap[j] <<= 1;
                if (grid[j][i] == foreColor) {
                    bitmap[j] |= 1;
                }

            }
        }
        return bitmap;
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Tile)) return false;

        Tile tile = (Tile) o;

        if (index != tile.index) return false;

        return true;
    }

    public int hashCode() {
        return index;
    }
}
