package inicio;

import java.util.*;

public class MatricesControl03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//el primer 3 son las filas (horizontal)
		//el segundo 3 son las filas (vertical)
		int[][] matrizMagic = new int[7][7];
		int contadorIteraciones = 0;
		int controlMatriz = 0;
		int iteraciones100 = 0;
		
		while(controlMatriz==0) {
			
			
			if(contadorIteraciones<17) {
				iteraciones100+=3;
				if(iteraciones100>50) {
					iteraciones100=50;
				}
			}else if(contadorIteraciones>=17 && contadorIteraciones<23) {
				iteraciones100+=9;
				if(iteraciones100>100) {
					iteraciones100=100;
				}
			}else if(contadorIteraciones>=23 && contadorIteraciones<61) {
				iteraciones100+=8;
				if(iteraciones100>400) {
					iteraciones100=400;
				}
			}
			else if(contadorIteraciones>=61 && contadorIteraciones<81) {
				iteraciones100-=10;
			}
			else if(contadorIteraciones==81 ) {
				iteraciones100=700;
			}
			
			contadorIteraciones++;
			
			//relleno la matriz 
			//todas las componentes con iteraciones100
			for (int i = 0; i < 7; i++) {
				for (int j = 0; j < 7; j++) {
					
					matrizMagic[i][j]=iteraciones100;
					
				}
			}
			
			//sobreescribo la (0,0)
			matrizMagic[0][0]=contadorIteraciones;
			matrizMagic[3][3]=contadorIteraciones;
			matrizMagic[6][6]=contadorIteraciones;
			
			//muestro la matriz
			System.out.println("-".repeat(30));
			for (int k = 0; k < 7; k++) {
				System.out.println(Arrays.toString(matrizMagic[k]));
			}
			
			//condición para acabar el programa
			if(iteraciones100==700) {
				controlMatriz=10;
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
