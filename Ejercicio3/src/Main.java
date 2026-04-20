import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] nombres = {"Amelia", "Mateo", "Orianna", "Martina", "Ignacio"};

        System.out.println("Ingresa un nombre:");
        String nombreIngresado = sc.nextLine();

        boolean encontrado = false;

        for (int i = 0; i < nombres.length; i++) {
            if (nombreIngresado.equals(nombres[i])) {
                encontrado = true;
            }
        }

        if (encontrado) {
            System.out.println("El nombre esta en el arreglo");
        } else {
            System.out.println("El nombre no esta en el arreglo");
        }
    }
}