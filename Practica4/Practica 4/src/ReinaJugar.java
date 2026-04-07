import java.util.concurrent.ThreadLocalRandom;

public class ReinaJugar {
    static int xReina,yReina;
    
    public static Tablero leer(){
       System.out.println("Escriba la dimensión del tablero >");
       Tablero tablero= new Tablero(StdIn.readInt());
       return tablero;
    }

    public static void leerYMarcar(Tablero tablero){
        System.out.println("Escriba la posición de la reina");
        System.out.println("\n x>");
        xReina = StdIn.readInt();
        System.out.println("\n y>");
        yReina = StdIn.readInt();
        tablero.marcarAmenazadas(xReina, yReina);
    }

    public static void pintar(Tablero tablero){
        StdDraw.setCanvasSize();
        StdDraw.setScale(0,tablero.dimension());
        
        
        StdDraw.setPenColor();
        for(int i=0;i<tablero.dimension();i++){
            for(int j=0;j<tablero.dimension();j++){
                if((i%2==0 && j%2==0)||(i%2!=0 && j%2!=0)){
                    StdDraw.filledSquare(0.5+j,0.5+i , 0.5);
                }
            }
        }
        for(int i=0;i<tablero.dimension();i++){
            for(int j=0;j<tablero.dimension();j++){
                if(tablero.esCuadroAmenazado(i+1, j+1, yReina, xReina)){
                    StdDraw.setPenColor(StdDraw.RED);
                    StdDraw.filledSquare(0.5+i,tablero.dimension()-0.5-j , 0.5);
                }
            }
        }
        StdDraw.setPenColor(StdDraw.YELLOW);
        StdDraw.filledSquare(0.5+xReina-1,tablero.dimension()-0.5-yReina+1, 0.5);
        StdDraw.show();
    }

    public static int cuantasAmenazadas(Tablero tablero){
        tablero.marcarAmenazadas(xReina, yReina);
        int count =0;
        for(int i=1;i<tablero.dimension()+1;i++){
            for(int j=1;j<tablero.dimension()+1;j++){    
                if(tablero.esCuadroAmenazado(i, j, xReina,yReina )){
                    count++;
                }
            }
        }
        return count;
    }

    public static int calculo(int n, int d){
        int sumatorio = 0;
        Tablero tablero = new Tablero(d);
        for(int i = 0;i<n;i++){
            xReina = ThreadLocalRandom.current().nextInt(1, d+1);
            yReina = ThreadLocalRandom.current().nextInt(1, d+1);
            tablero.marcarAmenazadas(xReina, yReina);
            sumatorio += cuantasAmenazadas(tablero);
        }
        sumatorio = sumatorio/n;
        return sumatorio;
    }

    public static void tabla(){
        for(int i = 2;i<=128;i*=2){
            System.out.println("\n dim = "+i);
            for(int j = 2;j<=128;j*=2){
                System.out.println("\n n = "+j+" amenazadas en media = "+calculo(j, i));
            }
        }
    }

    public static void main(String[] args) {
        //Tablero tablero = leer();
        //tablero.marcarAmenazadas(2, 2);
        //leerYMarcar(tablero);
        //System.out.println(tablero.ToString());
        //pintar(tablero);
        //System.out.println(cuantasAmenazadas(tablero));
        //System.out.println(calculo(2, 4));
        //tabla();
    }
}

