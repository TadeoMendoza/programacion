//entradas: ningunas
//procesos: generar numeros aleatorios hasta que la suma sea mayor a 500, guardar nulos, mayor y su posicion, suma entre 10 y 100 y promedio de numeros mayores a 150
//salidas: cantidad de nulos, mayor generador y su posicion, suma entre 10 y 100 y promedio de numeros mayores a 150

public class ejer2 {
    public static void main(String[] args){
        Integer suma = 0, cantNulos = 0, contador = 1, mayorGenerador = 0, sumaEntreRango = 0, posicionMayor = 0;
        Double promedio = 0.0;
        while(suma < 500){
            int numero = (int) (Math.random() * 200 + 1);
            System.out.println(numero);
            suma += numero;

            if(numero > mayorGenerador){
                mayorGenerador = numero;
                posicionMayor = contador;
            }
            if(numero == 0){
                cantNulos++;
            }
            if (numero >=10 && numero <= 100){
                sumaEntreRango += numero;
            }
            if(numero < 150 && numero > 0){
                promedio += numero;
            }
            contador++;
        }
        System.out.println("Cantidad de nulos: " + cantNulos);
        System.out.println("Mayor generador: " + mayorGenerador);
        System.out.println("Posición del mayor generador: " + posicionMayor);
        System.out.println("Suma entre rango 10-100: " + sumaEntreRango);
        System.out.println("Promedio de números mayores a 150: " + (promedio / (contador - cantNulos)));
    }
}
