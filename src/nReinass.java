import java.util.Scanner;

public class nReinass {
	 static int posibles;

    public static boolean encontrarSolucion (int[][] matrizz, int fila, int n){
    posibles=0;
        if(fila == n){
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.print(matrizz[i][j]);               
                } 
                System.out.println("");              
            }       
            
            System.out.println("");         
            return false; 
           
        }
        for (int j = 0; j < n; j++) { // columna
            if(esValido(matrizz, j, fila, n)){ 
            	
                matrizz[fila][j] = 1;            
                if(!encontrarSolucion(matrizz, fila+1, n)){
                    matrizz[fila][j] = 0;  
                   
                } 
               
            } 
          
        }       
        return false;      
    }

    public static boolean esValido(int [][] matrizz,int col, int fila, int n){
        //column check
        for (int j = 0; j < n; j++) {
            if(matrizz[j][col] == 1)
                return false;            
        }
        //left diagonal check
        for (int i = fila, j = col ; i >=0 && j >= 0 ; i--, j--) {
            if(matrizz[i][j]==1)
                return false;
        }
        //right diagonal check
        for (int i = fila, j =  col; i >=0 && j < n ; i--, j++) {
            if(matrizz[i][j] == 1)
                return false;
        }
       
        return  true;
    }
        
    public static void main (String [] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Digite el numero de reinas");
		int n = sc.nextInt();
		
		int [][] matrizz = new int [n][n];
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				matrizz[i][j]=0;
			}
		}
		encontrarSolucion(matrizz, 0, n);
	}
}

