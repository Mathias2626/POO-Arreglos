import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        DispositivoSeguro[] equipos = new DispositivoSeguro[4];
        Scanner ingreso = new Scanner(System.in);

        for (int i = 0; i < equipos.length; i++) {
            DispositivoSeguro aux = new DispositivoSeguro();
            System.out.println("Ingrese el nombre");
            String nombre = ingreso.nextLine();
            aux.setNombre(nombre);
            System.out.println("Ingrese el nivel de riesgo");
            int riesgo = ingreso.nextInt();
            ingreso.nextLine();
            aux.setNivelRiesgo(riesgo);
            equipos[i] = aux;
        }

        for (int i = 0; i < equipos.length; i++) {
            System.out.print("Equipo No " + (i + 1) + ": ");
            System.out.println(equipos[i].getNombre());                     
        }
    }
}