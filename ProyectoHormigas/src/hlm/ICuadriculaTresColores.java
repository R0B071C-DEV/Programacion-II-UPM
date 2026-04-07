package hlm;
import hl.Casilla;
public abstract interface ICuadriculaTresColores {
   
    /** Devuelve la casilla de ‘esta‘ cuadricula en los indices de fila y columna dados por i y j.
    * Se supone que los indices son las coordenadas (x, y) de la casilla en un plano 2D.
    * @throws IndexOutOfBoundsException cuando i o j no estan en el rango [0,Dim) */
    public Casilla casilla (int i, int j);
}
