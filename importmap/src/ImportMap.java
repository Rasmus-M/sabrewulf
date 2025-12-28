import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.image.BufferedImage;
import java.awt.image.Raster;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/**
 * Created with IntelliJ IDEA.
 * User: Rasmus
 * Date: 08-08-2014
 * Time: 16:30
 */
public class ImportMap {

    public static final int SCREEN_WIDTH_TILES = 32;
    public static final int SCREEN_HEIGHT_TILES = 22;
    public static final int TILE_SIZE = 8;
    public static final int SCREEN_WIDTH = SCREEN_WIDTH_TILES * TILE_SIZE;
    public static final int SCREEN_HEIGHT = SCREEN_HEIGHT_TILES * TILE_SIZE;

    public static void main(String[] args) {
        new ImportMap();
    }

    public ImportMap() {
        JFileChooser fileChooser = new JFileChooser(".");
        fileChooser.setFileFilter(new FileNameExtensionFilter("PNG Files", "png"));
        if (fileChooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                // Read map image
                BufferedImage image = ImageIO.read(file);
                int tilesX = image.getWidth() / TILE_SIZE;
                int tilesY = image.getHeight() / TILE_SIZE;
                Raster raster = image.getRaster();
                int[] pixel = new int[1];
                // Build map of unique tiles
                ArrayList<Tile> tileList = new ArrayList<Tile>();
                Tile[][] tileMap = new Tile[tilesY][tilesX];
                for (int j = 0; j < tilesY; j++) {
                    for (int i = 0; i < tilesX; i++) {
                        int[][] grid = new int[TILE_SIZE][TILE_SIZE];
                        for (int y = 0; y < TILE_SIZE; y++) {
                            for (int x = 0; x < TILE_SIZE; x++) {
                                raster.getPixel(i * TILE_SIZE + x, j * TILE_SIZE + y, pixel);
                                grid[y][x] = pixel[0];
                                // grid[y][x] = image.getRGB();
                            }
                        }
                        Tile tile1 = new Tile(tileList.size(), grid);
                        boolean found = false;
                        Iterator<Tile> it = tileList.iterator();
                        while (it.hasNext() && !found) {
                            Tile tile2 = it.next();
                            if (tile1.equals(tile2)) {
                                tileMap[j][i] = tile2;
                                found = true;
                            }
                        }
                        if (!found) {
                            tileMap[j][i] = tile1;
                            tileList.add(tile1);
                        }
                        // System.out.print(padl(tileMap[j][i].getIndex(), 3) + " ");
                    }
                    // System.out.println();
                }
                System.out.println("Number of tiles: " + tileList.size() + "\n");

                // Find unique screens
                int screensX = tilesX / SCREEN_WIDTH_TILES;
                int screensY = tilesY / SCREEN_HEIGHT_TILES;
                ArrayList<Screen> screenList = new ArrayList<Screen>();
                Screen[][] screenMap = new Screen[screensY][screensX];
                for (int j = 0; j < screensY; j++) {
                    for (int i = 0; i < screensX; i++) {
                        Screen screen = new Screen(screenList.size(), i * SCREEN_WIDTH_TILES, j * SCREEN_HEIGHT_TILES, tileMap);
                        boolean found = false;
                        Iterator<Screen> it = screenList.iterator();
                        while (it.hasNext() && !found) {
                            Screen otherScreen  = it.next();
                            if (screen.equals(otherScreen)) {
                                screen = otherScreen;
                                found = true;
                            }
                        }
                        if (!found) {
                            screenList.add(screen);
                        }
                        screenMap[j][i] = screen;
                        System.out.print(padl(screen.getIndex(), 2) + " ");
                    }
                    System.out.println();
                }
                System.out.println("Number of screens: " + screenList.size());

                // Record base set of meta tiles from tile map
                ArrayList<MetaTile> metaTiles = new ArrayList<MetaTile>();
                metaTiles.add(new MetaTile(0, 0, 3, 7, 19, tileMap)); // Mountain left/right
                metaTiles.add(new MetaTile(1, 7, 0, 6, 3, tileMap)); // Mountain top
                metaTiles.add(new MetaTile(2, 13, 0, 3, 3, tileMap)); // Mountain top
                metaTiles.add(new MetaTile(3, 16, 0, 7, 3, tileMap)); // Mountain top
                metaTiles.add(new MetaTile(4, 7, 348, 1, 4, tileMap)); // Mountain bottom
                metaTiles.add(new MetaTile(5, 8, 345, 8, 7, tileMap)); // Mountain bottom
                metaTiles.add(new MetaTile(6, 504, 348, 1, 4, tileMap)); // Mountain bottom
                metaTiles.add(new MetaTile(7, 10, 6, 2, 5, tileMap)); // Plants
                metaTiles.add(new MetaTile(8, 12, 6, 4, 5, tileMap)); // Plants
                metaTiles.add(new MetaTile(9, 17, 6, 8, 5, tileMap)); // Plants

                metaTiles.add(new MetaTile(10, 8, 15, 6, 7, tileMap)); // Plants
                metaTiles.add(new MetaTile(11, 14, 15, 2, 7, tileMap)); // Plants

                metaTiles.add(new MetaTile(12, 16, 15, 5, 7, tileMap)); // Plants
                metaTiles.add(new MetaTile(13, 29, 15, 3, 7, tileMap)); // Plants
                metaTiles.add(new MetaTile(14, 7, 22, 6, 3, tileMap)); // Plants
                metaTiles.add(new MetaTile(15, 13, 22, 2, 3, tileMap)); // Plants
                metaTiles.add(new MetaTile(16, 15, 22, 3, 3, tileMap)); // Plants
                metaTiles.add(new MetaTile(17, 18, 22, 4, 3, tileMap)); // Plants
                metaTiles.add(new MetaTile(18, 16, 33, 8, 11, tileMap)); // Plants
                metaTiles.add(new MetaTile(19, 69, 22, 4, 11, tileMap)); // Plants
                metaTiles.add(new MetaTile(20, 40, 15, 6, 7, tileMap)); // Plants
                metaTiles.add(new MetaTile(21, 8, 55, 4, 4, tileMap)); // Plants
                metaTiles.add(new MetaTile(22, 10, 94, 9, 5, tileMap)); // Plants
                metaTiles.add(new MetaTile(23, 493, 22, 1, 3, tileMap)); // Plants
                metaTiles.add(new MetaTile(24, 10, 330, 9, 3, tileMap)); // Plants
                metaTiles.add(new MetaTile(25, 16, 6, 1, 5, tileMap)); // Plants
                metaTiles.add(new MetaTile(26, 141, 72, 6, 5, tileMap)); // Hut
                metaTiles.add(new MetaTile(27, 269, 182, 6, 5, tileMap)); // Hut 2
                metaTiles.add(new MetaTile(28, 224, 169, 4, 7, tileMap)); // Wall
                metaTiles.add(new MetaTile(29, 228, 169, 4, 7, tileMap)); // Wall
                metaTiles.add(new MetaTile(30, 232, 169, 7, 7, tileMap)); // Entrance
                metaTiles.add(new MetaTile(31, 241, 169, 7, 7, tileMap)); // Entrance
                metaTiles.add(new MetaTile(32, 224, 176, 4, 3, tileMap)); // Wall
                metaTiles.add(new MetaTile(33, 228, 176, 8, 3, tileMap)); // Wall
                metaTiles.add(new MetaTile(34, 236, 176, 3, 3, tileMap)); // Entrance
                metaTiles.add(new MetaTile(35, 241, 176, 3, 3, tileMap)); // Entrance
                metaTiles.add(new MetaTile(36, 252, 176, 4, 3, tileMap)); // Wall
                metaTiles.add(new MetaTile(37, 224, 179, 4, 6, tileMap)); // Wall
                metaTiles.add(new MetaTile(38, 252, 179, 4, 6, tileMap)); // Wall
                metaTiles.add(new MetaTile(39, 256, 198, 4, 3, tileMap)); // Wall

                // Find all occurrences of meta tiles in all screens
                for (MetaTile metaTile : metaTiles) {
                    for (Screen screen : screenList) {
                        for (int j = 0; j < SCREEN_HEIGHT_TILES; j++) {
                            for (int i = 0; i < SCREEN_WIDTH_TILES; i++) {
                                if (!screen.hasMetaTile(i, j)) {
                                    if (metaTile.equalsMap(i, j, screen.getTiles())) {
                                        screen.addMetaTile(metaTile, i, j);
                                    }
                                }
                            }
                        }
                    }
                }

                // Print out screens of meta tiles
                for (Screen screen : screenList) {
                    screen.print();
                    // ImageIO.write(screen.getImage(), "png", new File("screens2/screen" + padl(screen.getIndex(), 2) + ".png"));
                    System.out.println("Unique tiles: " + screen.getTileCount());
                }

                // Write assembly file
                StringBuilder sb = new StringBuilder();
                for (MetaTile metaTile : metaTiles) {
                    sb.append("MTL").append(padl(metaTile.getIndex(), 2).toUpperCase()).append("  BYTE ");
                    sb.append(hexByte(metaTile.getWidth())).append(",");
                    sb.append(hexByte(metaTile.getHeight())).append("\n");
                    for (int j = 0; j < metaTile.getHeight(); j++) {
                        // Patterns
                        for (int i = 0; i < metaTile.getWidth(); i++) {
                            Tile tile = metaTile.getTiles()[j][i];
                            sb.append("\t   BYTE ");
                            int[] bitmap = tile.getBitmap();
                            for (int l = 0; l < bitmap.length; l++) {
                                sb.append(hexByte(bitmap[l])).append(l < bitmap.length - 1 ? "," : "\n");
                            }
                        }
                        // Colors
                        sb.append("\t   BYTE ");
                        for (int i = 0; i < metaTile.getWidth(); i++) {
                            Tile tile = metaTile.getTiles()[j][i];
                            sb.append(hexByte(tile.getForeColor() << 4 | tile.getBackColor())).append(i < metaTile.getWidth() - 1 ? "," : "\t\t* Colors\n");
                        }
                    }
                }
                for (Screen screen : screenList) {
                    sb.append("\nSCR").append(padl(screen.getIndex(), 2).toUpperCase()).append("  DATA ");
                    sb.append(hexWord(screen.metaTiles.size())).append("\n");
                    for (MetaTileInstance metaTileInstance : screen.metaTiles) {
                        sb.append("\t   DATA ");
                        sb.append(hexWord(((metaTileInstance.getY() + 2) << 8) | (metaTileInstance.getX() << 3))).append(",");
                        sb.append("MTL").append(padl(metaTileInstance.getMetaTile().getIndex(), 2).toUpperCase()).append("\n");
                    }

                }
                for (int j = 0; j < screenMap.length; j++) {
                    sb.append(j == 0 ? "\nSCRMAP " : "\t   ");
                    sb.append("DATA ");
                    for (int i = 0; i < screenMap[j].length; i++) {
                        sb.append("SCR").append(padl(screenMap[j][i].getIndex(), 2).toUpperCase());
                        sb.append(i < screenMap[j].length - 1 ? "," : "\n");
                    }
                }
                System.out.println("\n" + sb);
                // Write file to disk
                fileChooser.setSelectedFile(new File("map.a99"));
                fileChooser.setFileFilter(
                    new FileNameExtensionFilter("TMS9900 Assembly Files", "a99")
                );
                fileChooser.setMultiSelectionEnabled(false);
                if (fileChooser.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) {
                    File outputFile = fileChooser.getSelectedFile();
                    FileOutputStream fileOutputStream = new FileOutputStream(outputFile);
                    fileOutputStream.write(sb.toString().getBytes());
                    fileOutputStream.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, e.getMessage(), "Import map", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static String hexByte(int i) {
        return ">" + padl(i, 2).toUpperCase();
    }

    public static String hexWord(int i) {
        return ">" + padl(i, 4).toUpperCase();
    }

    public static String padl(int i, int n) {
        String s = Integer.toHexString(i);
        while (s.length() < n) {
            s = "0" + s;
        }
        return s;
    }
}
