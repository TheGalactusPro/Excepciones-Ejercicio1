package saldo.interfaz;
import saldo.modelo.*;

public class Main {

    public static void main() {

        try {
            Cliente cliente = new Cliente("Ana", 50);
            Compra compra = new Compra("C-01", 80);
            ProcesadorCompra procesador = new ProcesadorCompra();
            System.out.println(procesador.procesar(cliente, compra));

        } catch (SaldoInsuficienteException e) {

            System.out.println("No se pudo procesar: " + e.getMessage());

        } catch (IllegalArgumentException e) {

            System.out.println("Dato invalido: " + e.getMessage());

        } finally {

            System.out.println("Fin de la prueba de compra");
        }
    }
}