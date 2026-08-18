// package programacion1.unidad1.ActProc3;
package ActProc3;

import java.util.Scanner;

//entrada: una nota en formato A, B, C, D, E
//procesamiento: validar la nota
//salida: mostrar el resultado

public class ejer2 {
    public static void main(String[] args) throws Exception {
       String nota= null;
       Scanner sc = new Scanner(System.in);
       System.out.println("Ingrese una nota: ");
       nota = sc.nextLine().toUpperCase();
       switch(nota){
        case "A":
            System.out.println("Excelente");
            break;
        case "B":
            System.out.println("Notable");
            break;
        case "C":
            System.out.println("Aprrobado");
            break;
        case "D", "E":
            System.out.println("Suspendido");
            break;
        default:
            System.out.println("Nota no valida");
            break;
       }
    }
}