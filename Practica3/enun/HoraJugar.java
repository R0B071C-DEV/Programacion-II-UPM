// import java.util.*;
/** 
 * HoraTest. 
 *
 * Pruebas informales de la clase Hora.
 * 
 * @author PII
 */
public class HoraJugar
{
  public static void main (String[] args) 
  {   
    Hora h1 = new Hora(11, 28, 0); 
    Hora h2 = new Hora("11:28:00");
    Hora h3 = new Hora(11*3600+28*60);
    Hora ahora = Hora.ahora();

    System.out.println("h1 = " + h1);
    System.out.println("h2 = " + h2);
    System.out.println("h3 = " + h3);
    System.out.println("ahora = " + ahora);

    System.out.println("h1.equals(h2) = " + h1.equals(h2));
    
    //Añade pruebas informales de todos los métodos
    System.out.println("ahora.esMenor(h2) = "+ahora.esMenor(h2));
    System.out.println("ahora a segundos es: "+ahora.aSegundos());
    System.out.println("Los segundos transcurridos desde h1 hasta ahora son: "+h1.diferencia(ahora));
    System.out.println("sumamos h1 y h2 = "+h1.suma(h2.aSegundos()));   
  }
}
