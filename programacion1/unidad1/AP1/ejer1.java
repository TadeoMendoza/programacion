package programacion1.unidad1.AP1;

import java.util.Scanner;
//entradas: 10 numeros
//procesamiento: que el numero sea mayor a 0 (positivo) y multiplo de 5
//salidas: promedio de los numeros que cumplen la condicion
public class ejer1 {

    public static void main(String[] args) {
        Integer cumplenCondicion = 0, contador = 0, numero = 0;
        Double promedio = 0.00;
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 10; i++) {
            System.out.println("Ingrese un numero: ");
            numero = sc.nextInt();
            if (numero > 0) {
                System.out.println("Correcto");
                if (numero % 5 == 0 ){
                    for(int  j = 0; j<=25; j++){
                        if(j == numero){
                            cumplenCondicion++;
                            contador += numero;
                            break;
                        }
                    }
                } 
            }
        }
        promedio = (double) contador / cumplenCondicion;
        System.out.println("Cantidad de numeros que cumplen la condicion: " + cumplenCondicion + " y su promedio es: " + promedio);
    }
}
