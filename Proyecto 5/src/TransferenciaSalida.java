
public class TransferenciaSalida extends Transaccion {
    private static final long serialVersionUID = 1L;

    public TransferenciaSalida(double monto, String cuentaOrigen, String cuentaDestino) {
        super(monto, cuentaOrigen, cuentaDestino);
    }

    @Override
    public String getTipo() { return "TRANSFERENCIA_SALIDA"; }

    @Override
    public void aplicar(Banco banco) throws OperacionBancariaException {
        if (monto <= 0) throw new OperacionBancariaException("La transferencia debe ser mayor que cero.");

        Cuenta origen = banco.buscarCuenta(cuentaOrigen);
        Cuenta destino = banco.buscarCuenta(cuentaDestino);

        if (origen == null) throw new OperacionBancariaException("Cuenta origen no encontrada: " + cuentaOrigen);
        if (destino == null) throw new OperacionBancariaException("Cuenta destino no encontrada: " + cuentaDestino);

        if (monto > origen.getSaldo())
            throw new OperacionBancariaException("Saldo insuficiente para transferir.");

        // salida en origen
        saldoAnterior = origen.getSaldo();
        origen.restarSaldo(monto);
        saldoPosterior = origen.getSaldo();
        origen.registrarTransaccion(this);

        // entrada en destino (otra transacción polimórfica)
        TransferenciaEntrada entrada = new TransferenciaEntrada(monto, cuentaDestino, cuentaOrigen);
        entrada.aplicar(banco); // registra en destino
    }
}