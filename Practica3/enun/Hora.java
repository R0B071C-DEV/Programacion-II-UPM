/** 
 * TAD Hora 
 * Representa una hora como hh:mm:ss.
 *
 * @author PII
 */
import java.util.Date;
 
class Hora
{
  private int hh; // horas
  private int mm; // minutos
  private int ss; // segundos
  
  /*Constructor simple de Hora. */
  Hora (int hh, int mm, int ss) 
  {
    this.hh = hh;
    this.mm = mm;
    this.ss = ss;
  }

  /*Crea un objeto Hora a partir de un texto `hora`
con el formato HH:MM:SS. */
  Hora (String hora)
  {
    String[] items = hora.split(":");
    hh = Integer.parseInt(items[0]);
    mm = Integer.parseInt(items[1]);
    ss = Integer.parseInt(items[2]);
  }

  /*Crea un objeto Hora a partir de `segs`, el número
de segundos transcurridos desde la media noche. */
  Hora (int segs)
  { 
    hh = horas(segs);
    mm = minutos(segs);
    ss = segundos(segs);
  }   
  
  /*Visualizador de Hora como texto */
  public String toString () 
  {
    return String.format("%02d:%02d:%02d", hh, mm, ss);
  } 
  
  /*: `resultado` es la Hora presente. */
  public static Hora ahora ()
  { 
    // Date ahora = new Date();
    String[] items = new Date().toString().split(" ");
    String bloqueHora = items[3];
    String[] itemsHora = bloqueHora.split(":");
    int h = Integer.parseInt(itemsHora[0]);
    int m = Integer.parseInt(itemsHora[1]);
    int s = Integer.parseInt(itemsHora[2]);
    return new Hora(h, m, s); 
  }
  
  /*: "esta hora es igual a `o`" */
  public boolean equals (Object o) 
  {
    Hora h = (Hora)o;
    return 
      hh == h.hh && 
      mm == h.mm && 
      ss == h.ss;
  }
  
  /* "esta Hora es cronológicamente menor que `h`" */
  public boolean esMenor (Hora h) 
  {
    return 
      (hh < h.hh) ||
      (hh == h.hh && mm < h.mm) ||
      (hh == h.hh && mm == h.mm && ss < h.ss);
  }
  
  /*: `resultado` es el número de segundos transcurridos
desde la medianoche hasta esta Hora. */
  int aSegundos ()
  {
    return hh*3600 + mm*60 + ss; 
  }
  
  /* `resultado` es la hora resultante de sumar `s`
segundos a esta Hora, como `this + Hora(s)`. */
  Hora suma (int s)
  { 
    return new Hora (this.aSegundos() + s);
  }
  
  /* `resultado` es el tiempo transcurrido en segundos
desde `h` hasta esta Hora, como `this - h`. */
  int diferencia (Hora h)
  {  
    return this.aSegundos() - h.aSegundos();
  }
  
  /*Retorna la parte `hh` de esta hora (`hh:mm:ss`) */
  int horas () 
  {
    return hh;
  }
  
  /*Retorna la parte `mm` de esta hora (`hh:mm:ss`) */
  int minutos () 
  {
    return mm;
  }    
  
  /*Retorna la parte `ss` de esta hora (`hh:mm:ss`) */
  int segundos () 
  { 
    return ss;
  }    
  
  
  private int horas (int segs) 
  {
    return segs/3600;
  }
  
  
  private int minutos (int segs) 
  {
    return (segs % 3600) / 60;
  }    
  
  
  private int segundos (int segs) 
  { 
    return (segs % 3600) % 60;
  }  
  
}