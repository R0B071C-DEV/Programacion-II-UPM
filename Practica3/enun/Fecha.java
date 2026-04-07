import java.time.LocalDate;

public class Fecha{
    
    int dia, mes, año;

    public Fecha(int diain, int mesin, int añoin){
        dia = diain;
        mes = mesin;
        año = añoin;
        
        if(mes==2 && dia>28){
            System.out.println("Fecha inválida, sin embargo, creada. (Propenso a errores)");
        }
        else if((mes==1 ||mes==3 ||mes==5 ||mes==7 ||mes==8 ||mes==10 ||mes==12)&& dia>31){
            System.out.println("Fecha inválida, sin embargo, creada. (Propenso a errores)");
        }
        else if((mes==4 ||mes==6 ||mes==9 ||mes==11 )&& dia>30){
            System.out.println("Fecha inválida, sin embargo, creada. (Propenso a errores)");
        }
        else if(dia<1||mes<1||mes>12){
            System.out.println("Fecha inválida, sin embargo, creada. (Propenso a errores)");
        }
    }

    public Fecha(String fecha){
        String[] items = fecha.split("/");
        dia = Integer.parseInt(items[0]);
        mes = Integer.parseInt(items[1]);
        año = Integer.parseInt(items[2]);
        if(mes==2 && dia>28){
            System.out.println("Fecha inválida, sin embargo, creada. (Propenso a errores)");
        }
        else if((mes==1 ||mes==3 ||mes==5 ||mes==7 ||mes==8 ||mes==10 ||mes==12)&& dia>31){
            System.out.println("Fecha inválida, sin embargo, creada. (Propenso a errores)");
        }
        else if((mes==4 ||mes==6 ||mes==9 ||mes==11 )&& dia>30){
            System.out.println("Fecha inválida, sin embargo, creada. (Propenso a errores)");
        }
        else if(dia<1||mes<1||mes>12){
            System.out.println("Fecha inválida, sin embargo, creada. (Propenso a errores)");
        }
    }
    
    public void setDia(int dia) {
        this.dia = dia;
    }
    
    public void setMes(int mes) {
        this.mes = mes;
    }
    
    public void setAño(int año) {
        this.año = año;
    }

    public int getDia() {
        return dia;
    }

    public int getMes() {
        return mes;
    }

    public int getAño() {
        return año;
    }
    
    public String toString(){
        return (dia+"/"+mes+"/"+año);
    }

    public static Fecha hoy(){
        String h = LocalDate.now().toString();
        Fecha hoy = new Fecha(0, 0, 0);
        String[] items = h.split("-");
        hoy.setDia(Integer.parseInt(items[2]));
        hoy.setMes(Integer.parseInt(items[1]));
        hoy.setAño(Integer.parseInt(items[0]));
        return hoy;
    }

    public Boolean equals(Fecha f_in){
        return dia==f_in.getDia() && mes==f_in.getMes() && año==f_in.getAño();
    }

    public Boolean esMenor(Fecha f_in){
        if(año<f_in.getAño()){
            return true;
        }
        else if(año>f_in.getAño()){
            return false;
        }
        else if(mes<f_in.getMes()){
            return true;
        }
        else if(mes>f_in.getMes()){
            return false;
        }
        else if(dia<f_in.getDia()){
            return true;
        }
        else if(dia>f_in.getDia()){
            return false;
        }
        else{
            return false;
        }
    }

    public Fecha siguiente(){
        Fecha sumaFecha = new Fecha(dia+1, mes, año);
        if(sumaFecha.mes==2 && sumaFecha.dia>28){
            sumaFecha.mes++;
            sumaFecha.dia-=28;
        }
        if((sumaFecha.mes==4 ||sumaFecha.mes==6 ||sumaFecha.mes==9 ||sumaFecha.mes==11 )&& sumaFecha.dia>30){
            sumaFecha.mes++;
            sumaFecha.dia-=30;
        }
        if((sumaFecha.mes==1 ||sumaFecha.mes==3 ||sumaFecha.mes==5 ||sumaFecha.mes==7 ||sumaFecha.mes==8 ||sumaFecha.mes==10)&& sumaFecha.dia>31){
            sumaFecha.mes++;
            sumaFecha.dia-=31;
            
        }
        if(sumaFecha.mes==12 && sumaFecha.dia>31){
            sumaFecha.dia-=31;
            sumaFecha.mes = 1;
            sumaFecha.año+=1;
        }
        return sumaFecha;
    }

    public Fecha suma(int n){
        Fecha sumaFecha = new Fecha(dia, mes, año);
        sumaFecha.dia =n+dia;
        if(sumaFecha.mes==2 && sumaFecha.dia>28){
            sumaFecha.mes++;
            sumaFecha.dia-=28;
            suma(0);
        }
        if((sumaFecha.mes==4 ||sumaFecha.mes==6 ||sumaFecha.mes==9 ||sumaFecha.mes==11 )&& sumaFecha.dia>30){
            sumaFecha.mes++;
            sumaFecha.dia-=30;
            suma(0);
        }
        if((sumaFecha.mes==1 ||sumaFecha.mes==3 ||sumaFecha.mes==5 ||sumaFecha.mes==7 ||sumaFecha.mes==8 ||sumaFecha.mes==10)&& sumaFecha.dia>31){
            sumaFecha.mes++;
            sumaFecha.dia-=31;
            suma(0);
            
        }
        if(sumaFecha.mes==12 && sumaFecha.dia>31){
            sumaFecha.dia-=31;
            sumaFecha.mes = 1;
            sumaFecha.año+=1;
            suma(0);
        }
        return sumaFecha;
    }

    public static Boolean esBisiesto(int Year){
        if(Year%4==0){
            if(Year%100!=0){
                return true;
            }
            else if(Year%400==0){
                return true;
            }
            else{
                return false;
            }
        }
        else{
            return false;
        }
    }

    public static int diasDeFebrero(int año){
        if(esBisiesto(año)){
            return 29;
        }
        else{
            return 28;
        }
    }

    public static int diasDelMes(int mes, int año){
        if(mes==2){
            diasDeFebrero(año);
        }
        if(mes==1||mes==3||mes==5||mes==7||mes==8||mes==10||mes==12){
            return 31;
        }
        else{
            return 30;
        }
    }

    public int diferencia(Fecha f_in){
        int cuenta=0;
        while (!this.equals(f_in)) {
            f_in = f_in.siguiente();
            cuenta++;
        }
        return cuenta;
    }
}

