/**
 * Created with IntelliJ IDEA.
 * User: Rasmus
 * Date: 10-08-2014
 * Time: 10:31
 */
public class MetaTileInstance {

    private MetaTile metaTile;
    private int x;
    private int y;

    public MetaTileInstance(MetaTile metaTile, int x, int y) {
        this.metaTile = metaTile;
        this.x = x;
        this.y = y;
    }

    public MetaTile getMetaTile() {
        return metaTile;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
