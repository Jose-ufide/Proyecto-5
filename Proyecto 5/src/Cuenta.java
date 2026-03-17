
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Cuenta implements Serializable {
    private static final long serialVersionUID = 1L;

    private static int contadorCuentas = 1;

    private String numeroCuenta;      // "001", "002"...
    private String tipoCuenta;
    private double saldo;
    private Cliente cliente;
    private List<Transaccion> transacciones = new ArrayList<>();

    public Cuenta(String tipoCuenta, Cliente cliente) {
        this.numeroCuenta = String.format("%03d", contadorCuentas++); // ✅ 001, 002, 003
        this.tipoCuenta = tipoCuenta;
        this.cliente = cliente;
        this.saldo = 0;
    }

    // Métodos internos de saldo (encapsulados)
    public void sumarSaldo(double monto) { saldo += monto; }
    public void restarSaldo(double monto) { saldo -= monto; }

    public void registrarTransaccion(Transaccion t) { transacciones.add(t); }

    public String getNumeroCuenta() { return numeroCuenta; }
    public String getTipoCuenta() { return tipoCuenta; }
    public double getSaldo() { return saldo; }
    public Cliente getCliente() { return cliente; }
    public List<Transaccion> getTransacciones() { return transacciones; }
}