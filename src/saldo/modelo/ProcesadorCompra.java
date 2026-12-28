package saldo.modelo;

public class ProcesadorCompra {

    public String procesar(Cliente cliente, Compra compra)
            throws SaldoInsuficienteException {

        cliente.descontarSaldo(compra.getTotal());

        return "Compra " + compra.getCodigo() + " procesada";
    }
}