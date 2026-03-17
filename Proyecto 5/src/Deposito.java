
public class Deposito extends Transaccion {
    private static final long serialVersionUID = 1L;

    public Deposito(double monto, String cuentaOrigen) {
        super(monto, cuentaOrigen, null);
    }

    @Override
    public String getTipo() { return "DEPOSITO"; }

    @Override
    public void aplicar(Banco banco) throws OperacionBancariaException {
        if (monto <= 0) throw new OperacionBancariaException("El depósito debe ser mayor que cero.");

        Cuenta cuenta = banco.buscarCuenta(cuentaOrigen);
        if (cuenta == null) throw new OperacionBancariaException("Cuenta no encontrada: " + cuentaOrigen);

        saldoAnterior = cuenta.getSaldo();
        cuenta.sumarSaldo(monto);
        saldoPosterior = cuenta.getSaldo();

        cuenta.registrarTransaccion(this);
    }
}
