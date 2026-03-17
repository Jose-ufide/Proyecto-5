
import java.io.Serializable;
import java.time.LocalDateTime;

public abstract class Transaccion implements Serializable {
    private static final long serialVersionUID = 1L;

    private static int contador = 1;

    protected int idTransaccion;
    protected LocalDateTime fechaHora;
    protected double monto;

    protected String cuentaOrigen;
    protected String cuentaDestino; // puede ser null

    protected double saldoAnterior;
    protected double saldoPosterior;

    public Transaccion(double monto, String cuentaOrigen, String cuentaDestino) {
        this.idTransaccion = contador++;
        this.fechaHora = LocalDateTime.now();
        this.monto = monto;
        this.cuentaOrigen = cuentaOrigen;
        this.cuentaDestino = cuentaDestino;
    }

    public abstract String getTipo();

    /** Se aplica la transacción al banco/cuentas (polimorfismo) */
    public abstract void aplicar(Banco banco) throws OperacionBancariaException;

    public String generarDescripcion() {
        return "ID: " + idTransaccion + "\n" +
               "Fecha: " + fechaHora + "\n" +
               "Tipo: " + getTipo() + "\n" +
               "Monto: ₡" + monto + "\n" +
               "Cuenta origen: " + (cuentaOrigen != null ? cuentaOrigen : "N/A") + "\n" +
               "Cuenta destino: " + (cuentaDestino != null ? cuentaDestino : "N/A") + "\n" +
               "Saldo anterior: ₡" + saldoAnterior + "\n" +
               "Saldo posterior: ₡" + saldoPosterior + "\n";
    }
}