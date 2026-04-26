package hl;

public class Orientacion {
    private int rumbo;
    private static final int[][] unitarios = { { 0, +1 }, { +1, 0 }, { 0, -1 }, { -1, 0 } };
    

    private Orientacion(int rumbo) {
        this.rumbo = rumbo;
    }

    /**
     * Devuelve una nueva orientación que resulta de girar 'esta' orientación 180 grados
     */
    public Orientacion girarMediaVuelta() {
        return new Orientacion((this.rumbo + 2) % 4);
    }

    /**
     * Devuelve una nueva orientación que resulta de girar 'esta' orientación 90 grados a la izquierda
     */
    public Orientacion girarIzquierda() {
        return new Orientacion((this.rumbo + 3) % 4); 
    }

    /**
     * Devuelve una nueva orientación que resulta de girar 'esta' orientación 90 grados a la derecha
     */
    public Orientacion girarDerecha() {
        return new Orientacion((this.rumbo + 1) % 4);
    }

    /**
     * Mueve la hormiga 'h' con un incremento de posición dado por el vector unitario de 'esta' orientación
     */
    public void mover(IHormiga h) {
        int[] incremento = unitarios[this.rumbo];
        h.mover(incremento[0], incremento[1]);
    }

    /**
     * Devuelve el ángulo en grados de 'esta' orientación respecto del eje vertical
     */
    public int getAnguloEnGrados() {
        switch (this.rumbo) {
            case 0: return 0;    
            case 1: return -90;   
            case 2: return 180;   
            case 3: return 90;   
            default: return 0;
        }
    }
	public static final Orientacion ARRIBA = new Orientacion(0);
    public static final Orientacion DERECHA = new Orientacion(1);
    public static final Orientacion ABAJO = new Orientacion(2);
    public static final Orientacion IZQUIERDA = new Orientacion(3);
}