package hlm;

import hl.Casilla;
import hl.Hormiga;
import hl.ICuadricula;

public class HormigaModificada extends Hormiga  {
   
    public Giro girar (ICuadricula cuadricula) {
		int[] coordenadas = coordenadas();
		
		int x = coordenadas[0];
		int y = coordenadas[1];
		int dim = CuadriculaTresColores.DIM;
		
		boolean dentro = (x >= 0 && x < dim && y >= 0 && y < dim);
		
		if (!dentro) {
			orientacion = orientacion.girarMediaVuelta();
			return Giro.MEDIA_VUELTA;
		}

		Casilla casilla = cuadricula.casilla(x, y);
		int color = casilla.color();

		if (color == 0) {
			orientacion = orientacion.girarIzquierda();
			return Giro.IZQUIERDA;
		} else if (color == 1) {
			orientacion = orientacion.girarDerecha();
			return Giro.DERECHA;
		} else if (color == 2) {
			orientacion = orientacion.girarMediaVuelta();
			return Giro.MEDIA_VUELTA;
		} else {
			throw new IllegalStateException("Color de casilla no reconocido: " + color);
		}
	}

}
