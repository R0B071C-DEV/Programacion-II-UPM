package hlm;
import hl.Hormiga;
import hl.ICuadricula;
public class HormigaModificada extends Hormiga {
    /** ‘Esta‘ hormiga gira su orientacion segun el color de la casilla que ocupa
    *
    * Segun las reglas del juego gira en un sentido u otro dependiendo del
    * color de la casilla,
    * @param cuadricula la cuadricula donde se encuentra la hormiga y que
    * se utiliza para obtener la casilla.
    * @throws IllegalStateException si el color de la casilla no es
    * uno de los que la hormiga reconoce en sus instrucciones de actuacion.
    */
    @Override
    public Giro girar (ICuadricula cuadricula){
        try{
            if(cuadricula.casilla(coordenadas()[0],coordenadas()[1]).color()==CasillaTresColores.blanco){
                orientacion=orientacion.girarIzquierda();
                return Giro.IZQUIERDA;
            }
            else if(cuadricula.casilla(coordenadas()[0],coordenadas()[1]).color()==CasillaTresColores.negro){
                orientacion = orientacion.girarDerecha();
                return Giro.DERECHA;
            }
            else if(cuadricula.casilla(coordenadas()[0], coordenadas()[1]).color()==CasillaTresColores.rojo){
                orientacion = orientacion.girarMediaVuelta();
                return Giro.MEDIA_VUELTA;
            }
            else{
                throw new IllegalStateException("Color de la casilla no reconocido");
            } 
        } catch (IndexOutOfBoundsException e) {
            orientacion=orientacion.girarMediaVuelta();
            return Giro.MEDIA_VUELTA;
        }
    }
}
