package hl;

public class Hormiga implements IHormiga {
    protected int x;
    protected int y;
    protected Orientacion orientacion;
    protected int paso; 

    public Hormiga() {
        this(0, 0);
    }

    public Hormiga(int x, int y) {
        this.x = x;
        this.y = y;
        this.orientacion = Orientacion.IZQUIERDA;
        this.paso = 0;
    }

    
    public void mover(int incX, int incY) {
        int nuevoX = this.x + incX;
        int nuevoY = this.y + incY;

        if (nuevoX < 0 || nuevoX >= Cuadricula.DIM || nuevoY < 0 || nuevoY >= Cuadricula.DIM) {
            this.orientacion = this.orientacion.girarMediaVuelta();
            
            if (nuevoX < 0) {
                this.x = -1;
            } else if (nuevoX >= Cuadricula.DIM) {
                this.x = Cuadricula.DIM;
            } else {
                this.x = nuevoX;
            }
            
            if (nuevoY < 0) {
                this.y = -1;
            } else if (nuevoY >= Cuadricula.DIM) {
                this.y = Cuadricula.DIM;
            } else {
                this.y = nuevoY;
            }
        } else {
            this.x = nuevoX;
            this.y = nuevoY;
        }
    }

    
    public Giro girar(ICuadricula cuadricula) {
        if (this.x < 0 || this.x >= Cuadricula.DIM || this.y < 0 || this.y >= Cuadricula.DIM) {
            this.orientacion = Orientacion.DERECHA;
            return Giro.MEDIA_VUELTA;
        }

        try {
            Casilla casillaActual = cuadricula.casilla(this.x, this.y);
            int color = casillaActual.color();

            if (color != 0 && color != 1) {
                throw new IllegalStateException("Color de casilla no reconocido");
            }

            if (color == 0) {
                this.orientacion = this.orientacion.girarIzquierda();
                return Giro.IZQUIERDA;
            } else {
                this.orientacion = this.orientacion.girarDerecha();
                return Giro.DERECHA;
            }
        } catch (IndexOutOfBoundsException e) {
            this.orientacion = Orientacion.DERECHA;
            return Giro.MEDIA_VUELTA;
        }
    }

    
    public void cambiarColor(ICuadricula cuadricula) {
        try {
            Casilla casillaActual = cuadricula.casilla(this.x, this.y);
            casillaActual.cambiarColor();
        } catch (IndexOutOfBoundsException e) {
            
        }
    }

    
    public void avanzar() {
        this.orientacion.mover(this);
    }

   
    public void tick(ICuadricula cuadricula) {
        switch (this.paso) {
            case 0:
                this.girar(cuadricula);
                break;
            case 1:
                this.cambiarColor(cuadricula);
                break;
            case 2:
                this.avanzar();
                break;
        }
        this.paso = (this.paso + 1) % 3;
    }

    
    public int[] coordenadas() {
        return new int[]{this.x, this.y};
    }

    public String rutaDeLaImagen() {
        return "D:/Asignaturas de 2 Cuatrimestre/Labs/Enunciado y Archivos de apoyo Hormigas de Langton Parte1 - 2025-20250522/res/ant_1.png"; // Ruta de ejemplo
    }

    
    public int getAnguloEnGrados() {
        return this.orientacion.getAnguloEnGrados();
    }
}
