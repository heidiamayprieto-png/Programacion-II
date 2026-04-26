package hl;

public class Cuadricula implements ICuadricula {
    public static final int DIM = 11;
    private Casilla[][] casillas;

    /**
     * Construye e inicializa una nueva cuadrícula
     */
    public Cuadricula() {
        this.casillas = new Casilla[DIM][DIM];
        for (int i = 0; i < DIM; i++) {
            for (int j = 0; j < DIM; j++) {
                this.casillas[i][j] = new Casilla();
            }
        }
    }

    /**
     * Devuelve la casilla de 'esta' cuadrícula en los índices dados
     * @throws IndexOutOfBoundsException cuando i o j no están en el rango [0, DIW)
     */
    @Override
    public Casilla casilla(int i, int j) {
        if (i < 0 || i >= DIM || j < 0 || j >= DIM) {
            throw new IndexOutOfBoundsException("Coordenadas fuera de la cuadrícula");
        }
        return this.casillas[i][j];
    }
}