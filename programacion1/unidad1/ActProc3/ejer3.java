// package programacion1.unidad1.ActProc3;
package ActProc3;
import javax.swing.JOptionPane;

//entradas: valor en metros
//salidas: metros, kilometros, centrimetros, milimetros
//proceso: usar do while para mostrar un menu y realizar las operaciones
 

public class ejer3 {
    
    public static void main(String[] args) throws Exception {
        
        int opcion = 0 ;
        Double metros = 0.0, kilometros = 0.0, centrimetros = 0.0, milimetros = 0.0;
        do{
            String titulo="Menu";
            String mensaje="Ingrese la opcion deseada\n";
            mensaje += "1. Ingresar  metros\n";

            if (metros != 0){
                mensaje += "2. Mostrar metros ingresados\n";
                mensaje += "3. Convertir a kilometros\n";
                mensaje += "4. Convertir a centrimetros\n";
                mensaje += "5. Convertir a milimetros\n";
            }
            mensaje += "6. Salir\n";
            opcion = Integer.parseInt(JOptionPane.showInputDialog(null, mensaje, titulo, JOptionPane.PLAIN_MESSAGE));
            switch(opcion){
                case 1:
                    metros = Double.parseDouble(JOptionPane.showInputDialog(null, "Ingrese los metros", titulo, JOptionPane.PLAIN_MESSAGE));
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null, "Los metros ingresados son: " + metros);
                    break;
                case 3:
                    kilometros = metros / 1000;
                    JOptionPane.showMessageDialog(null, "Los metros convertidos a kilometros son: " + kilometros);
                    break;
                case 4:
                    centrimetros = metros * 100;
                    JOptionPane.showMessageDialog(null, "Los metros convertidos a centrimetros son: " + centrimetros);
                    break;
                case 5:
                    milimetros = metros * 1000;
                    JOptionPane.showMessageDialog(null, "Los metros convertidos a milimetros son: " + milimetros);
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opcion no valida");
            }

        }while(opcion != 6);
        
    }
}
