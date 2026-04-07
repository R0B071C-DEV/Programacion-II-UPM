public class HolaMundo {
    public static void main(String[] args) throws Exception {
        Punto punto1, punto2;
        punto1 = new Punto(3, 4);
        punto2 = punto1; //copia referencia
        System.out.println(punto1==punto2);
        System.out.println("punto1.esIgual(punto2)"+punto1.esIgual(punto2));
        punto2 = new Punto(punto1); //copia valores
        System.out.println("punto1.esIgual(punto2)"+punto1.esIgual(punto2));
        System.out.println(punto1==punto2);
    }
}


class Punto{
    private double x, y;
   public Punto(double xo, double yo){
        x=xo;y=yo;
   }
   public Punto(Punto p){//constructor de copia
    x=p.x;
    y=p.y;
   }
   public boolean esIgual(Punto p){
    return x==p.x && y==p.y;
   }
   public String toString(){
    return "("+x+","+y+"y"+")";
   }
   public double getX(){
    return x;
   }
   public double getY(){
    return y;
   }
   public void setX(double xset){
    x=xset;
   }
   public void setY(double yset){
    y=yset;
   }
}


