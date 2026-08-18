package programacion1.unidad1.AP1;

import java.util.Scanner;

//entradas: numero
//procesamiento: calcular factorial mediante repeticiones
//salidas: mostrar factorial del numero
public class ejer2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Integer n = 0, total= 0; 
        while (true) {
            System.out.println("Ingrese un numero (0 para terminar): ");
            n = sc.nextInt();
            total = n;
            for (int i = n -1; i > 0; i--){
                System.out.println("i: " + i);
                total*=i;
            }
            System.out.println("El factorial de "+ n+ " es: " + total);
            if (n == 0) {
                break;
            }
        }
    }
}
