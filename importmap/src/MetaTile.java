/**
 * Created with IntelliJ IDEA.
 * User: Rasmus
 * Date: 09-08-2014
 * Time: 17:20
 */
public class MetaTile {

    private int index;
    protected int x;
    protected int y;
    protected Tile[][] tiles;

    public MetaTile(int index, int x, int y, int width, int height, Tile[][] tileMap) {
        this.index = index;
        this.x = x;
        this.y = y;
        this.tiles = new Tile[height][width];
        for (int y1 = 0; y1 < height; y1++) {
            for (int x1 = 0; x1 < width; x1++) {
                this.tiles[y1][x1] = tileMap[y + y1][x + x1];
            }
        }
    }

    public int getIndex() {
        return index;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getHeight() {
        return this.tiles.length;
    }

    public int getWidth() {
        return this.tiles[0].length;
    }

    public Tile[][] getTiles() {
        return tiles;
    }

    public boolean equalsMap(int x, int y, Tile[][] tileMap) {
        if (x + getWidth() > tileMap[0].length || y + getHeight() > tileMap.length) {
            return false;
        }
        for (int y1 = 0; y1 < getHeight(); y1++) {
            for (int x1 = 0; x1 < getWidth(); x1++) {
                if (this.tiles[y1][x1] != tileMap[y + y1][x + x1]) {
                    return false;
                }
            }
        }
        return true;
    }
}
