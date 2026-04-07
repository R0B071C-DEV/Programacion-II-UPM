package hlm;
import hl.Cuadricula;
import hl.Casilla;
public class CuadriculaTresColores extends Cuadricula{
     // Tamanho de la matriz que guarda las casillas, DIMxDIM
     public static final int DIM = 11;

     // Array bidimensional de tamanho DIMxDIM que guarda las casillas
     protected CasillaTresColores[][] casillas = new CasillaTresColores[DIM][DIM];

     /** Construye e inicializa una nueva cuadricula
    */
    public CuadriculaTresColores (){
        for(int i=0;i<DIM;i++){
            for(int j=0;j<DIM;j++){
                casillas[i][j] = new CasillaTresColores();
            }
        }
    }

    public Casilla casilla (int i, int j){
        if(i>11 || j>11||i<0||j<0){
            throw new IndexOutOfBoundsException("La hormiga se ha salido de la cuadricula");
        }
        else{
            return casillas[i][j];
        }
    }
}
