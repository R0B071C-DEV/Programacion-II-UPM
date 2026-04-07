import java.awt.Font;
/** 
 * RelojDigital. 
 * 
 * @author PII
 */
public class RelojDigital 
{  
  //Constantes modo gráfico:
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
    Hora hora = Hora.ahora();
    String h = hora.toString();
    StdDraw.setPenColor(StdDraw.BLACK);
    StdDraw.setPenRadius(RADIOPINCEL);
    Font font = new Font("SansSerif",TAMATOTEXTO, ESCALA);
    StdDraw.setFont(font);
    StdDraw.text(XTEXTO, YTEXTO, h);
    StdDraw.show();
  }

  public static void test_graficos(){
    iniciarGraficos();
    Hora hora = new Hora(11,42,30);
    String h = hora.toString();
    StdDraw.setPenColor(StdDraw.BLACK);
    StdDraw.setPenRadius(RADIOPINCEL);
    Font font = new Font("SansSerif",TAMATOTEXTO, ESCALA);
    StdDraw.setFont(font);
    StdDraw.text(XTEXTO, YTEXTO, h);
    StdDraw.show();
    StdDraw.clear();
  }
  private static void espera1segundo ()
  {
    double ahora = System.currentTimeMillis();
    double dentroDe1Seg = ahora + 1000; 
    while (System.currentTimeMillis() < dentroDe1Seg);
  }

  public static void reloj(){
    iniciarGraficos();
    StdDraw.setPenRadius(RADIOPINCEL);
    Font font = new Font("SansSerif",TAMATOTEXTO, ESCALA);
    StdDraw.setTitle("Clock Simulator 2K24");
    StdDraw.setFont(font);
    String hora = Hora.ahora().toString();
    StdDraw.text(XTEXTO, YTEXTO, hora);
    StdDraw.clear();
    while(true)
    {
      StdDraw.clear();
      StdDraw.text(XTEXTO, YTEXTO, Hora.ahora().toString());
      StdDraw.show();
      espera1segundo();
    }
  }


  public static void main (String[] args) 
  {
    //print();
    //test_graficos();
    reloj();
  }
}
