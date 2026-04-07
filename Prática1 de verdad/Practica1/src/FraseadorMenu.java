public class FraseadorMenu {
    private Menu menuf;
    public static String[] opciones = {"Cargar frases","Frase aleatoria en terminal", "Frase aleatoria en el navegador", 
                                "Todas las frases en el navegador", "Salir"};
    
    private FraseadorMenu (String[] opciones) throws Exception {
        menuf = new Menu(opciones);
        iniciar();
        
    }
    static void esperar3segundos(){
        double ahora = System.currentTimeMillis();
        double dentroDe1Seg = ahora + 3000; 
        while (System.currentTimeMillis() < dentroDe1Seg);
    }

    public void iniciar() throws Exception{
        System.out.println("Bienvenido, disfrute del menú.");
        boolean repeat = true;
        do{
            menuf.mostrarOpciones();
            String input = menuf.leerOpcion();
            System.out.println("\n");

            switch (input) {
                case "1":
                    FraseadorPrint.printFraseador();
                    System.out.println("\n Por favor espera...");
                    esperar3segundos();
                    break;
                case "2":
                    FraseadorPrint.printFraseAleatoria();
                    System.out.println("\n Por favor espera...");
                    esperar3segundos();
                    break;
                case "3":
                    FraseadorPrint.escribirAleatoriaHTML();
                    System.out.println("\n Por favor espera...");
                    esperar3segundos();
                    break;
                case "4":
                    FraseadorPrint.escribirTodasHTML();
                    System.out.println("\n Por favor espera...");
                    esperar3segundos();
                    break;
                case "5":
                    repeat = false;
                    break;
                default:
                    System.out.println("Entrada no válida");
                    break;
            }
        }while (repeat);


    }

    public static void main(String[] args) throws Exception {
        new FraseadorMenu(opciones);
    }
}
