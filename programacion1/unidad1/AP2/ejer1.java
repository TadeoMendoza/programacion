import java.util.Scanner;
//entradas: nombre, altura, edad, sexo
//procesos: validar y acumular edades y alturas por sexo, contar personas, y evaluar la menor edad para determinar la persona más joven
//salidas: promedio de edades, altura promedio de mujeres, altura promedio de hombres, persona mas joven (nombre, edad, sexo)

public class ejer1 {
    public static void main(String[] Args) {
        String nombre = null, altura= null, edad= null, sexo= null;
        Double promedioEdades= 0.0, alturaMujeres =0.0, alturaHombres= 0.0, masJovenEdad = 200.0;
        String masJovenNombre= null, masJovenSexo= null;
        Integer cantHombres = 0, cantMujeres =0 ;
        Scanner sc = new Scanner(System.in);

        
        while (true) { 
            System.out.println("Ingrese un nombre: ");
            nombre = sc.nextLine();
            System.out.println("Ingrese una altura: ");
            altura = sc.nextLine();
            System.out.println("Ingrese una edad: ");
            edad = sc.nextLine();
            System.out.println("Ingrese un sexo (M/F): ");
            sexo = sc.nextLine();

            if ( Double.parseDouble(edad) < masJovenEdad){
                masJovenEdad = Double.parseDouble(edad);
                masJovenNombre = nombre;
                masJovenSexo = sexo;
            }

            if (sexo.equalsIgnoreCase("m")){
                cantHombres++;
                alturaHombres += Double.parseDouble(altura);
            }else{
                cantMujeres++;
                alturaMujeres += Double.parseDouble(altura);
            }

            promedioEdades += Double.parseDouble(edad);

            System.out.println("¿Desea ingresar otra persona? (si / no): ");
            String continuar = sc.nextLine();
            if (continuar.equalsIgnoreCase("no")) {
                break;
            }
        }  
        System.out.println("Promedio de edades: " + String.format("%.2f", promedioEdades / (cantHombres + cantMujeres)) );
        System.out.println("Altura promedio de mujeres: " + String.format("%.2f", alturaMujeres / cantMujeres) );
        System.out.println("Altura promedio de hombres: " + String.format("%.2f", alturaHombres / cantHombres) );
        System.out.println("Persona mas joven: " + masJovenNombre + " " + masJovenEdad + " " + (masJovenSexo.equalsIgnoreCase("m") ? "masculino" : "femenino"));
        sc.close();
    }
}