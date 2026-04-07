package hl;
public class Casilla {
    public static final int blanco = 0;
    public static final int negro = 1;
    protected int color;

    public Casilla(){
        color = blanco;
    }
    
    public void cambiarColor(){
        if(color == blanco){
            color = negro;
        }
        else if(color==negro){
            color = blanco;
        }
        else{
            throw new IllegalStateException("Color no reconocido");
        }
    }

    public int color(){
        return color;
    }
}
