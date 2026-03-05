package ejecutable;

import objetos.Cuenta;
import java.util.Scanner;

public class Main {

    // Simula el funcionamiento basico de un banco
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("<=========== BANCO EL AHORRADOR ===========>");

        // Se solicitan los datos iniciales para crear la cuenta
        System.out.print("Digite el numero de cuenta: ");
        String numero = scanner.nextLine();

        System.out.print("Digite el nombre del titular: ");
        String titular = scanner.nextLine();

        System.out.print("Digite el saldo inicial: ");
        double saldoInicial = scanner.nextDouble();

        // Se crea el objeto Cuenta
        Cuenta cuenta = new Cuenta(numero, titular, saldoInicial);

        int opcion;

        // Se utiliza un ciclo do-while porque el menú debe mostrarse
        // al menos una vez antes de evaluar la condición de salida
        do {

            System.out.println("<------------- MENU ------------->");
            System.out.println("1. Depositar dinero");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Consultar saldo");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = scanner.nextInt();


             // Se usa estructura switch porque permite evaluar múltiples
             // opciones de manera más clara que varios if-else anidados

            switch (opcion) {

                case 1:
                    System.out.print("Digite el monto a depositar: ");
                    double deposito = scanner.nextDouble();

                    cuenta.depositar(deposito);

                    // Se muestra el saldo actualizado
                    System.out.println("Saldo actual: $" + cuenta.getSaldo());
                    break;

                case 2:
                    System.out.print("Digite el monto a retirar: ");
                    double retiro = scanner.nextDouble();

                    cuenta.retirar(retiro);

                    // Se muestra el saldo actualizado
                    System.out.println("Saldo actual: $" + cuenta.getSaldo());
                    break;

                case 3:
                    // Aqui solo se consulta, no se modifica nada
                    System.out.println("Saldo disponible: $" + cuenta.getSaldo());
                    break;

                case 4:
                    System.out.println("¡Gracias por usar el sistema bancario!");
                    break;

                default:
                    // Manejo de opcion invalida
                    System.out.println("Opcion invalida -> Intente nuevamente.");
            }

        } while (opcion != 4);

        scanner.close();
    }
}
