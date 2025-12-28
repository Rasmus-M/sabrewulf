import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/**
 * Created with IntelliJ IDEA.
 * User: Rasmus
 * Date: 10-08-2014
 * Time: 09:50
 */
public class Screen extends MetaTile {

    ArrayList<MetaTileInstance> metaTiles;
    MetaTile[][] metaTileMap;

    public Screen(int index, int x, int y, Tile[][] tileMap) {
        super(index, x, y, ImportMap.SCREEN_WIDTH_TILES, ImportMap.SCREEN_HEIGHT_TILES, tileMap);
        metaTiles = new ArrayList<MetaTileInstance>();
        metaTileMap = new MetaTile[ImportMap.SCREEN_HEIGHT_TILES][ImportMap.SCREEN_WIDTH_TILES];
    }

    public ArrayList<MetaTileInstance> getMetaTiles() {
        return metaTiles;
    }

    public MetaTile[][] getMetaTileMap() {
        return metaTileMap;
    }

    public boolean equals(Screen otherScreen) {
        if (otherScreen == null) {
            return false;
        }
        for (int j = 0; j < getHeight(); j++) {
            for (int i = 0; i < getWidth(); i++) {
                if (tiles[j][i] != otherScreen.tiles[j][i]) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean hasMetaTile(int x, int y) {
        return metaTileMap[y][x] != null;
    }

    public void addMetaTile(MetaTile metaTile, int x, int y) {
        metaTiles.add(new MetaTileInstance(metaTile, x, y));
        for (int y1 = 0; y1 < metaTile.getHeight(); y1++) {
            for (int x1 = 0; x1 < metaTile.getWidth(); x1++) {
                metaTileMap[y + y1][x + x1] = metaTile;
            }
        }
    }

    public void print() {
        System.out.println();
        System.out.println("Screen " + ImportMap.padl(getIndex(), 2));
        for (int y = 0; y < metaTileMap.length; y++) {
            for (int x = 0; x < metaTileMap[y].length; x++) {
                System.out.print((metaTileMap[y][x] != null ? ImportMap.padl(metaTileMap[y][x].getIndex(), 2) : "--") + " ");
            }
            System.out.println();
        }
    }

    public BufferedImage getImage() {
        BufferedImage image = new BufferedImage(ImportMap.SCREEN_WIDTH, ImportMap.SCREEN_HEIGHT, BufferedImage.TYPE_INT_RGB);
        for (MetaTileInstance metaTileInstance : metaTiles) {
            Tile[][] tiles = metaTileInstance.getMetaTile().getTiles();
            for (int j = 0; j < tiles.length; j++) {
                for (int i = 0; i < tiles[j].length; i++) {
                    int[][] grid = tiles[j][i].getGrid();
                    int tileX = (metaTileInstance.getX() + i) * ImportMap.TILE_SIZE;
                    int tileY = (metaTileInstance.getY() + j) * ImportMap.TILE_SIZE;
                    for (int y = 0; y < grid.length; y++) {
                        for (int x = 0; x < grid[y].length; x++) {
                            image.setRGB(tileX + x, tileY + y, grid[y][x]);
                        }
                    }
                }
            }
        }
        return image;
    }

    public int getTileCount() {
        Set<Tile> tileSet = new HashSet<Tile>();
        for (int j = 0; j < getHeight(); j++) {
            for (int i = 0; i < getWidth(); i++) {
                tileSet.add(tiles[j][i]);
            }
        }
        return tileSet.size();
    }
}
