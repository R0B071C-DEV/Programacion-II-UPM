import java.awt.Font;
public class FechaDigital {
    private static final int XMAX = 1250;
    private static final int YMAX = 700;
    private static final int ESCALA = 100;
    private static final double RADIOPINCEL = 0.02;
    private static final int XTEXTO = ESCALA/2;
    private static final int YTEXTO = ESCALA/2;
    private static final int TAMATOTEXTO = YMAX/3;
  
    public static void iniciarGraficos () 
    {  
      StdDraw.enableDoubleBuffering();
      StdDraw.setCanvasSize(XMAX, YMAX);
      StdDraw.setScale(0, ESCALA);
      StdDraw.setPenRadius(RADIOPINCEL);
    } 

    public static void print(){
        iniciarGraficos();
        Fecha hoy = Fecha.hoy();
        String h = hoy.toString();
        StdDraw.setPenColor(StdDraw.BLACK);
        StdDraw.setPenRadius(RADIOPINCEL);
        Font font = new Font("SansSerif",TAMATOTEXTO, ESCALA);
        StdDraw.setFont(font);
        StdDraw.text(XTEXTO, YTEXTO, h);
        StdDraw.show();
      }
    public static void main(String[] args) {
      print();
    }
}
