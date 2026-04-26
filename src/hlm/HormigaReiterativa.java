package hlm;
import hl.ICuadricula;
import tads.LinkedQueue;
import tads.IQueue;
import hl.Casilla;


public class HormigaReiterativa extends HormigaModificada {
    private enum Estatus { MOVIENDO, REITERANDO }
    private Estatus estatus ;
    private int movimientos = 0;
    public static int vecesParaAlternar = 5;
    private final IQueue<Giro> giros = new LinkedQueue<>();

    public HormigaReiterativa() {
        super();
        estatus = Estatus.MOVIENDO;
    }

    public void cambiarEstatus() {
        if (estatus == Estatus.MOVIENDO && movimientos >= vecesParaAlternar) {
            estatus = Estatus.REITERANDO;
            movimientos = 0;
        } else if (estatus == Estatus.REITERANDO && giros.isEmpty()) {
            estatus = Estatus.MOVIENDO;
        }
    }

  
public Giro girar (ICuadricula cuadricula) {
		cambiarEstatus();
		
		 if (estatus == Estatus.MOVIENDO) {
			Giro giro = super.girar(cuadricula);
			movimientos++;
			giros.add(giro);
			return giro;
        } else {
			int[] coordenadas = coordenadas();
			
			int x = coordenadas[0];
			int y = coordenadas[1];
			int dim = CuadriculaTresColores.DIM;
			
			boolean dentro = (x >= 0 && x < dim && y >= 0 && y < dim);
				
			if (!giros.isEmpty()) {
                Giro giro = giros.peek();
				giros.poll();
			
				if (!dentro && giro != Giro.MEDIA_VUELTA) {
					orientacion = orientacion.girarMediaVuelta();
					return Giro.MEDIA_VUELTA;
				}
				
                switch (giro) {
                    case IZQUIERDA:
                        orientacion = orientacion.girarIzquierda();
                        break;
                    case DERECHA:
                        orientacion = orientacion.girarDerecha();
                        break;
                    case MEDIA_VUELTA:
                        orientacion = orientacion.girarMediaVuelta();
                        break;
                }
                return giro;
            } else {
				if (!dentro) {
					orientacion = orientacion.girarMediaVuelta();
					return Giro.MEDIA_VUELTA;
				}
				
                estatus = Estatus.MOVIENDO;
                movimientos = 0;
                return super.girar(cuadricula);
            }
        }
	}



    
    public String rutaDeLaImagen() {
        return estatus == Estatus.MOVIENDO ? "res/ant_1.png" : "res/ant_2.png";
    }

    
    public String toString() {
        return String.format("st: %d, mov: %d, seq: %s, alt: %d",
    estatus.ordinal(), movimientos, giros.toString(), vecesParaAlternar);
    }
}