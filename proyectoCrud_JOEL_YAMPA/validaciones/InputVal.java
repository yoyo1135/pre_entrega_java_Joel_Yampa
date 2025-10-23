package validaciones;

import java.util.Scanner;

public class InputVal {
    private static final Scanner scanner = new Scanner(System.in);

    public static int leerEntero(String mensaje) {
        int valor;
        while (true) {
            try {
                System.out.print(mensaje);
                valor = Integer.parseInt(scanner.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Solo se aceptan numeros enteros.");
            }
        }
        return valor;
    }

 public static double leerDouble(String mensaje) {
    double valor;
    while (true) {
        try {
            System.out.print(mensaje);
            valor = Double.parseDouble(scanner.nextLine());
            if (valor < 0.10) {
                System.out.println("El precio debe ser mayor o igual a $0.10.");
            } else {
                break;
            }
        } catch (NumberFormatException e) {
            System.out.println("Por favor ingrese el precio del producto.");
        }
    }
    return valor;
}

    public static String leerString(String mensaje) {
        String valor;
        while (true) {
            System.out.print(mensaje);
            valor = scanner.nextLine().trim();
            if (!valor.isEmpty()) {
                break;
            }
            System.out.println("Por favor ingrese una descripcion.");
        }
        return valor;
    }
}