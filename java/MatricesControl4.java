package inicio;

import java.util.*;

public class MatricesControl4 {
	//4 generar el pass correcto
	//4 verificar que el pass es correcto
	//2 matriz de control puntos
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//el primer 3 son las filas (horizontal)
		//el segundo 3 son las filas (vertical)
		int[][] matrizMagic = new int[7][7];
		int contadorIteraciones = 0;
		int valorSecuencia = 0;
		int controlMatriz = 0;
		
		
		while(controlMatriz==0) {
			
			contadorIteraciones++;
			
			//control de los números
			//bloque de 5 en 5
			if(contadorIteraciones>0 && contadorIteraciones <=20) {
				
				valorSecuencia+=5;
			}
			//bloque de 17 en 17
			else if(contadorIteraciones>20 && contadorIteraciones <=43) {
				
				valorSecuencia+=17;
			}
			else if(contadorIteraciones==44) {
				
				valorSecuencia=500;
			}
			//bloque de 33 en 33
			else if(contadorIteraciones>=45 && contadorIteraciones<=59) {
				
				valorSecuencia+=33;
			}
			else if(contadorIteraciones==60){
				valorSecuencia=1000;
			}
			//bloque de 22 en 22 hacia atrás
			else if(contadorIteraciones>=61 && contadorIteraciones<=87) {
				
				valorSecuencia-=22;
			}
			else if(contadorIteraciones==88) {
				
				valorSecuencia=400;
			}
			//bloque de 7 en 7 hacia atrás
			else if(contadorIteraciones>=89 && contadorIteraciones<=138) {
				
				valorSecuencia-=7;
			}
			//bloque final
			//hago cálculos en Calc
			//20+23+1+15+1+27+1+50 una mas
			else if(contadorIteraciones==139){
				valorSecuencia=999;
				controlMatriz=10;
			}
			
			//rellenamos los datos en la matriz
			//rellenamos todos con el valor secuencia
			for (int i = 0; i < matrizMagic.length; i++) {
				for (int j = 0; j < matrizMagic[0].length; j++) {
					
					matrizMagic[i][j]=valorSecuencia;
				}
			}
			
			for (int i = 0; i < matrizMagic.length; i++) {
				for (int j = 0; j < matrizMagic[0].length; j++) {
					//diagonal principal
					if(i==j) {
						matrizMagic[i][j]=contadorIteraciones;
					}
					//diagonal contraria
					if(i==j) {
						matrizMagic[i][6-j]=contadorIteraciones*2;
					}
					
					matrizMagic[3][3]=contadorIteraciones*3;
	
				}
			}
			
			
			
			System.out.println("-".repeat(30));
			//printeamos
			for (int i = 0; i < matrizMagic.length; i++) {
				
				System.out.println(Arrays.toString(matrizMagic[i]));
				
			}
			
			
			
			
			
			
			
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
		}
		
	}

}
