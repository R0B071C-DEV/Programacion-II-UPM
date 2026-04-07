/** 
 * Fraseador
 * @author PII
 */
import java.awt.Desktop;
import java.net.URI;

public class Fraseador
{
  private String[] frases;
    
  /*Crea un Fraseador a partir de las frases guardadas
  en el archivo de nombre archivo*/
  public Fraseador (String archivo) 
  { 
    In f = new In(archivo);
    frases = f.readAllLines();
  }
  
  /*Visualizador de Fraseador como texto*/
  public String toString () 
  {  
    String resultado = new String("");
    for (int i=0; i<frases.length; i+=1)
      resultado += frases[i] + "\n"; 
    return resultado;
  }

  /*'resultado' es el numero de frases del Fraseador */
  public int longitud () 
  { 
    return frases.length;
  }

  /*'resultado' es una frase aleatoria del Fraseador */
  public String fraseAleatoria ()
  {
    return frases[StdRandom.uniformInt(frases.length)];
  }
  
  /*Escribe scribe una frase del Fraseador aleatoria en un archivo html de
    nombre `frase.html` y abre el navegador para visualizarla.
    usa un archivo de plantilla de página web de nombre `template.html`.
    lanza una `Excepcion` si no puede abrir el navegador. */
  public void escribirAleatoriaHTML () throws Exception
  {  
    In htmlTemplate = new In("template.html");
    String htmlString = htmlTemplate.readAll();
    htmlTemplate.close();
    
    String title = "Fraseador";
    String body = "<h2>" + fraseAleatoria() + "</h2>";
    htmlString = htmlString.replace("$title", title);
    htmlString = htmlString.replace("$body", body);
    
    Out fraseHtml = new Out("frase.html");
    fraseHtml.print(htmlString);
    fraseHtml.close();
    
    URI uri = new URI("frase.html");
    Desktop.getDesktop().browse(uri);
  }  
  private String todasHTML ()
  {
    String resultado = new String("");
    for (int i=0; i<frases.length; i+=1)
      resultado += frases[i] + "<br>"; 
    return resultado;    
  }
  public void escribirTodasHTML () throws Exception
  /*escribe todas las frases del Fraseador en un archivo html de
    nombre `todas.html` y abre el navegador para visualizarlas.
    usa un archivo de plantilla de página web de nombre `template.html`.
    lanza `Excepcion` si no puede abrir el navegador. */
  {  
    In htmlTemplate = new In("template.html");
    String htmlString = htmlTemplate.readAll();
    htmlTemplate.close();
    
    String title = "Fraseador";
    
    String todas = todasHTML();
    
    String body = "<h2>" + todas + "</h2>";
    htmlString = htmlString.replace("$title", title);
    htmlString = htmlString.replace("$body", body);
    
    Out fraseHtml = new Out("todas.html");
    fraseHtml.print(htmlString);
    fraseHtml.close();
    
    URI uri = new URI("todas.html");
    Desktop.getDesktop().browse(uri);
  }  
  
}