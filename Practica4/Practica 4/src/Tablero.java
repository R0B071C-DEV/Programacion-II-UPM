public class Tablero {
    
    char[][] cuadros;
    
    public Tablero(int n){
        cuadros = new char[n][n];
        this.inicializarTablero();
    }

    public void inicializarTablero(){
        for(int i=0;i<cuadros.length;i++){
            for(int j=0;j<cuadros[i].length;j++){
                if((i%2!=0 && j%2==0)||(i%2==0 && j%2!=0)){
                    cuadros[i][j]='N';
                }
                else{
                    cuadros[i][j]='B';
                }
            }
        }
    }

    public String ToString(){
        String resultado="";
        for(int i=0;i<cuadros.length;i++){
            for(int j=0;j<cuadros[i].length;j++){
                resultado+="["+cuadros[i][j]+"]";
            }
            resultado+="\n";
        }
        return(resultado);
    }

    public int dimension(){
        return cuadros.length;
    }

    public Boolean esPosicionTablero(int x, int y){
        return 1<=x && x<=cuadros.length && 1<=y && y<=cuadros.length;
    }

    public Boolean esCuadroBlanco(int x, int y){
        return cuadros[x-1][y-1]=='B';
    }

    
    public Boolean esCuadroNegro(int x, int y){
        return cuadros[x-1][y-1]=='N';
    }

    public void marcarAmenazadas(int xReina, int yReina){
        int temp= xReina;
        xReina=yReina;
        yReina=temp;

        for(int i =0;i<cuadros.length;i++){
            cuadros[xReina-1][i]='*';
            cuadros[i][yReina-1]='*';
        }
        for(int a=1;a<cuadros.length+1;a++){
            if(esPosicionTablero(xReina-a+1, yReina-a+1)){
                cuadros[xReina-a][yReina-a]='*';
            }
        }
        for(int a=1;a<cuadros.length;a++){
            if(esPosicionTablero(xReina+a, yReina+a)){
                cuadros[xReina+a-1][yReina+a-1]='*';
            }
        }
        for(int a=1;a<cuadros.length+1;a++){
            if(esPosicionTablero(xReina-a, yReina+a)){
                cuadros[xReina-a-1][yReina+a-1]='*';
            }
        }
        for(int a=1;a<cuadros.length+1;a++){
            if(esPosicionTablero(xReina+a, yReina-a)){
                cuadros[xReina+a-1][yReina-a-1]='*';
            }
        }
        cuadros[xReina-1][yReina-1] = 'R';
    }

    public Boolean esCuadroAmenazado(int x, int y, int xReina, int yReina){
        boolean resultado;
        if(!esPosicionTablero(x, y)){
            System.out.println("Posición no válida");
            return false;
        }
        this.marcarAmenazadas(xReina,yReina);
        resultado = cuadros[x-1][y-1]=='*';
        this.inicializarTablero();
        return resultado;
    }
}
