package hlm;
import hl.Casilla;
import java.util.Random;

public class CasillaTresColores extends Casilla {
    static final Random r = new Random(31416);
    public static final int blanco = 0;
    public static final int negro = 1;
    public static final int rojo = 2;

    /** Construye una casilla de color aleatorio:
    *
    * Se obtiene un numero aleatorio entre 0 y 99 (ambos inclusives) usando
    * el objeto ‘r‘ y su metodo nextInt si aleatorio es menor estrictamente
    * que 20 el color de la casilla sera el 1, si esta entre 20 y 39 (ambos inclusives)
    * sera 2 y sera 0 en cualquier otro caso.
    */
    public CasillaTresColores(){
        int rand = r.nextInt(100);
        if(rand<20){
            color=CasillaTresColores.negro;
        }
        else if(rand>=20 && rand<40){
            color=CasillaTresColores.rojo;
        }
        else if(rand>=40&&rand<100){
            color=CasillaTresColores.blanco;
        }
    }

    /** Cambia el color de ‘esta‘ casilla.
    *
    * Si es 0 pasa a 1, si es 1 a 2 y si es 2 a 0.
    */
    @Override
    public void cambiarColor(){
        super.color = (super.color+1)%3;
    }

}
