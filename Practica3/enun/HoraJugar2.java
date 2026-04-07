public class HoraJugar2 {
    public static void testConstructor(){
        Hora h1 = new Hora(11, 28, 0);
        Hora h2 = new Hora("11:28:00");
        Hora h3 = new Hora(11*3600+28*60);
        System.out.println("h1 = " + h1);
        System.out.println("h2 = " + h2);
        System.out.println("h3 = " + h3);
    }

    public static void testEquals(){
        Hora h1 = new Hora(11, 28, 0); 
        Hora h2 = new Hora("11:28:00");
        System.out.println("Resultado test:"+h1.equals(h2)+", esperado: TRUE");
    }

    public static void testEsMenor(){
        Hora h1 = new Hora(11, 28, 0);
        Hora h2 = new Hora("12:28:00");
        System.out.println("h1.esMenor(h2) = "+h1.esMenor(h2)+", esperado:TRUE");
    }

    public static void testASegundos(){
        Hora h1 = new Hora(1, 1, 0);
        System.out.println("h1.aSegundos() = "+h1.aSegundos()+", esperado:3660");
    }
    
    public static void testDiferencia(){
        Hora h1 = new Hora(1, 0, 0);
        Hora h2 = new Hora(2,0,0);
        System.out.println("h1.diferencia(h2) = "+h1.diferencia(h2)+", esperado:3600");
    }

    public static void testSuma(){
        Hora h1 = new Hora(1, 0, 0);
        Hora h2 = new Hora(2,0,0);
        System.out.println("h1.suma(h2.aSegundos) = "+h1.suma(h2.aSegundos())+", esperado:3:00:00");
    }


    public static void main(String[] args) {
        testEsMenor();
        testASegundos();
        testDiferencia();
        testSuma();
    }
}
