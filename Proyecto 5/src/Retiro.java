
public class Retiro extends Transaccion {
    private static final long serialVersionUID = 1L;

    public Retiro(double monto, String cuentaOrigen) {
        super(monto, cuentaOrigen, null);
    }

    @Override
    public String getTipo() { return "RETIRO"; }

    @Override
    public void aplicar(Banco banco) throws OperacionBancariaException {
        if (monto <= 0) throw new OperacionBancariaException("El retiro debe ser mayor que cero.");

        Cuenta cuenta = banco.buscarCuenta(cuentaOrigen);
        if (cuenta == null) throw new OperacionBancariaException("Cuenta no encontrada: " + cuentaOrigen);

        if (monto > cuenta.getSaldo())
            throw new OperacionBancariaException("Saldo insuficiente para retirar.");

        saldoAnterior = cuenta.getSaldo();
        cuenta.restarSaldo(monto);
        saldoPosterior = cuenta.getSaldo();

        cuenta.registrarTransaccion(this);
    }
}