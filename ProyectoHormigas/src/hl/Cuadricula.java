package hl;
public class Cuadricula implements ICuadricula {

    public static final int DIM = 11;
    private Casilla[][] casillas = new Casilla[DIM][DIM];

    public Cuadricula(){
        for(int i=0;i<DIM;i++){
            for(int j=0;j<DIM;j++){
                casillas[i][j] = new Casilla();
            }
        }
    }

    public Casilla casilla(int i, int j){
        if(i>11 || j>11||i<0||j<0){
            throw new IndexOutOfBoundsException("La hormiga se ha salido de la cuadricula");
        }
        else{
            return casillas[i][j]; //TODO NO CREO QUE ESTO SEA ASI
                                    //Pues sí era así lol
        }
    }

}
