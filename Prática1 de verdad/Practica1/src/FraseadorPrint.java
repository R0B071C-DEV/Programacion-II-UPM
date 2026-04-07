public class FraseadorPrint {
    public static void printFraseador(){
        Fraseador fraseador;
        fraseador = new Fraseador("files\\mis_frases.txt");
        System.out.println(fraseador.toString());

    }

    public static void printFraseAleatoria(){
        Fraseador fraseador;
        fraseador = new Fraseador("files\\mis_frases.txt");
        System.out.println(fraseador.fraseAleatoria());
    }

    public static void escribirAleatoriaHTML()throws Exception{
        Fraseador fraseador;
        fraseador = new Fraseador("files\\mis_frases.txt");
        fraseador.escribirAleatoriaHTML();
    }

    public static void escribirTodasHTML()throws Exception{
        Fraseador fraseador;
        fraseador = new Fraseador("files\\mis_frases.txt");
        fraseador.escribirTodasHTML();
    }

    public static void main(String[] args) throws Exception {
        

    }
}
