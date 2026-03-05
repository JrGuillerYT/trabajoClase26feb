package objetos;

public class Cuenta {

    // Atributos privados (encapsulamiento)
    private String numeroCuenta;
    private String titular;
    private double saldo;


     // Constructor que Permite crear una cuenta con número, titular y saldo inicial
    public Cuenta(String numeroCuenta, String titular, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;

        // Se valida que el saldo inicial no sea negativo
        if (saldo < 0) {
            System.out.println("El saldo inicial no puede ser negativo -> Se asigna 0.");
            this.saldo = 0;
        } else {
            this.saldo = saldo;
        }
    }

      // Metodo para depositar dinero en la cuenta Solo valores mayores a 0
    public void depositar(double monto) {

        if (monto > 0) {
            saldo = saldo + monto; // Se incrementa el saldo actual
            System.out.println("Deposito realizado correctamente.");
        } else {
            System.out.println("Error: El monto debe ser mayor a 0.");
        }
    }


    // Metodo para retirar dinero de la cuenta
    public void retirar(double monto) {

        if (monto <= 0) {
            System.out.println("Error: El monto debe ser mayor a 0.");
        }
        // Se valida que el monto a retirar no supere el saldo disponible
        // Ya que una cuenta bancaria no puede quedar con saldo negativo
        else if (monto > saldo) {
            System.out.println("Error: Fondos insuficientes.");
        }
        else {
            saldo = saldo - monto; // Se descuenta del saldo
            System.out.println("Retiro realizado correctamente.");
        }
    }

    // Devuelve el saldo actual de la cuenta no permite modificarlo, solo consultarlo
    public double getSaldo() {
        return saldo;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }
}
