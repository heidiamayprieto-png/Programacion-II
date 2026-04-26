package hlm;
import hl.Casilla;
import java.util.Random;




public class CasillaTresColores extends Casilla {
    static final Random r = new Random(31416);
    private int color;

    public CasillaTresColores() {
        int aleatorio = r.nextInt(100);
        if (aleatorio < 20) {
            this.color = 1;
        } else if (aleatorio <= 39) {
            this.color = 2;
        } else {
            this.color = 0;
        }
    }

    @Override
    public int color() {
        return this.color;
    }

    @Override
    public void cambiarColor() {
        this.color = (this.color + 1) % 3;
    }
}