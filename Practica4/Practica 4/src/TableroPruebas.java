public class TableroPruebas {
    public static void main(String[]args){
        Tablero tablero = new Tablero(8);
        tablero.ToString();
        tablero.marcarAmenazadas(5, 4);
        tablero.ToString();
        System.out.println(tablero.esCuadroAmenazado(3, 2, 5, 4));
    }
}
