// package programacion1.unidad1.ActProc3;
package ActProc3;

//entradas: niguna
// procesos: suma de multiplos de 5 desde 5 hasta 100
// salidas: suma de multiplos de 5 desde 5 hasta 100

public class ejer1 {
    public static void main(String[] args) throws Exception {
        Integer suma = 0;
        int i = 5;
        
        do {
            System.out.println(i);
            suma += i;
            i += 5;
        } while (i <= 100);
        System.out.println("la suma es con do-while: " + suma);
        suma = 0;
        for(i = 5; i <= 100; i+=5){
            System.out.println(i);
            suma += i ;
        }
        System.out.println("la suma es con for: " + suma);
    }
}
