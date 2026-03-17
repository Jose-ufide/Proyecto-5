
public class TransferenciaEntrada extends Transaccion {
    private static final long serialVersionUID = 1L;

    // cuentaOrigen aquí se interpreta como "cuenta que recibe"
    public TransferenciaEntrada(double monto, String cuentaQueRecibe, String cuentaQueEnvio) {
        super(monto, cuentaQueRecibe, cuentaQueEnvio);
        // Para describir bien: origen = recibe, destino = quien envió
        this.cuentaDestino = cuentaQueEnvio;
        this.cuentaOrigen = cuentaQueRecibe;
    }

    @Override
    public String getTipo() { return "TRANSFERENCIA_ENTRADA"; }

    @Override
    public void aplicar(Banco banco) throws OperacionBancariaException {
        Cuenta recibe = banco.buscarCuenta(cuentaOrigen);
        if (recibe == null) throw new OperacionBancariaException("Cuenta receptora no encontrada: " + cuentaOrigen);

        saldoAnterior = recibe.getSaldo();
        recibe.sumarSaldo(monto);
        saldoPosterior = recibe.getSaldo();

        recibe.registrarTransaccion(this);
    }

    @Override
    public String generarDescripcion() {
        // Ajuste para que quede claro en la impresión
        return "ID: " + idTransaccion + "\n" +
               "Fecha: " + fechaHora + "\n" +
               "Tipo: " + getTipo() + "\n" +
               "Monto: ₡" + monto + "\n" +
               "Cuenta receptora: " + cuentaOrigen + "\n" +
               "Cuenta que envió: " + cuentaDestino + "\n" +
               "Saldo anterior: ₡" + saldoAnterior + "\n" +
               "Saldo posterior: ₡" + saldoPosterior + "\n";
    }
}
