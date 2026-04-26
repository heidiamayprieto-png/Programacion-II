package hl;
 
 public class Casilla {
	 private int color;
	 public Casilla (){
		 this.color = 0;
	 }
/** Cambiar el color de ‘esta‘ casilla
 *
 * Alternando entre el blanco y el negro, codificados respectivamente por 0 y 1.
 */
 public void cambiarColor () {
	 this.color = 1- this.color;
	 
 }
 /** El color de ‘esta‘ casilla
 *
 * @return el numero de color de la casilla 0 para blanco, 1 para negro
 */
 public int color (){
	 return this.color;
 }
 
}