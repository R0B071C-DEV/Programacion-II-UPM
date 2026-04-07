package hl;
public class Orientacion {
    private int rumbo;
    public static final int[][] unitarios = {{0,1},{1,0},{0,-1},{-1,0}};//Arriba, derecha, abajo, izquierda respectivamente
    public static final Orientacion IZQUIERDA = new Orientacion(3);
    public static final Orientacion ABAJO = new Orientacion(2);
    public static final Orientacion DERECHA = new Orientacion(1);
    public static final Orientacion ARRIBA = new Orientacion(0);

    private Orientacion(int rumbo){
        this.rumbo = rumbo%4;
    }

    public Orientacion girarMediaVuelta(){
        Orientacion mediavuelta = new Orientacion((rumbo+2));
        return  mediavuelta;
   
    }

    public Orientacion girarIzquierda(){
        Orientacion giroIzq = new Orientacion((rumbo+3));
        return  giroIzq;
    }

    public Orientacion girarDerecha(){
        Orientacion giroDer = new Orientacion((rumbo+1));
        return  giroDer;
    }

    public int getAnguloEnGrados(){
        int resultado=0;
        switch (rumbo) {
            case 0:
                resultado = 0;
                break;
            case 1:
                resultado = 270;
                break;
            case 2:
                resultado = 180;
                break;
            case 3:
                resultado = 90;
                break;
            default:
                break;
        }
        return resultado;
    }
    
    public void mover(IHormiga h){
        h.mover(unitarios[rumbo][0], unitarios[rumbo][1]);
    }


}
