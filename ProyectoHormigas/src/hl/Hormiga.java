package hl;
public class Hormiga implements IHormiga {
    private int[] ubicacion = new int[2];
    protected Orientacion orientacion;
    
    public Hormiga(){
        orientacion=Orientacion.IZQUIERDA;
    }
    
    public void mover(int incX, int incY) {
        ubicacion[0] += incX;
        ubicacion[1] += incY;   
    }

    //El hecho de que regrese el giro es para saber qué se realizará
    public Giro girar(ICuadricula cuadricula){
        try{
            if(cuadricula.casilla(coordenadas()[0],coordenadas()[1]).color()==Casilla.blanco){
                orientacion=orientacion.girarIzquierda();
                return Giro.IZQUIERDA;
            }
            else if(cuadricula.casilla(coordenadas()[0],coordenadas()[1]).color()==Casilla.negro){
                orientacion = orientacion.girarDerecha();
                return Giro.DERECHA;
            }
            else{
                throw new IllegalStateException("Color de la casilla no reconocido");
            } 
        } catch (IndexOutOfBoundsException e) {
            orientacion=orientacion.girarMediaVuelta();
            return Giro.MEDIA_VUELTA;
        }
    }

    public void cambiarColor(ICuadricula cuadricula){
        try{
        cuadricula.casilla(coordenadas()[0], coordenadas()[1]).cambiarColor();
        }
        catch(IndexOutOfBoundsException e){
            
        }
    }

    
    
    public void avanzar() {
        switch (orientacion.getAnguloEnGrados()) {
            case 0:
                mover(0, 1);
                break;
            case 90:
                mover(-1, 0);
                break;
            case 180:
                mover(0, -1);
                break;
            case 270:
                mover(1, 0);
                break;
            default:
                break;
        }
    }
    private int tickcount=0;
    public void tick(ICuadricula cuadricula) {
        if(tickcount==0){
            girar(cuadricula);
            tickcount++;
        }
        else if(tickcount==1){
            cambiarColor(cuadricula);
            tickcount++;
        }
        else if(tickcount==2){
            avanzar();
            tickcount=0;
        }
        
    }

    public int[] coordenadas(){
        if(ubicacion[0]<0||ubicacion[0]>11||ubicacion[1]<0||ubicacion[1]>11){
            ubicacion[0]=-1;
            return ubicacion;
        }
        else{
            return ubicacion;
        }
    }

    @Override
    public String rutaDeLaImagen() {
        return "res/ant_1.png";
    }

    @Override
    public int getAnguloEnGrados() {
        return orientacion.getAnguloEnGrados();
    }
    
}
