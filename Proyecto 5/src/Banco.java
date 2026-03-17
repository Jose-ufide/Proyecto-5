
import java.io.Serializable;
import java.util.*;

public class Banco implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;

    private int contadorClientes = 1;

    // ✅ Colecciones
    private List<Cliente> clientes = new ArrayList<>();
    private Map<String, Cuenta> cuentasPorNumero = new HashMap<>();

    public Banco(String nombre) {
        this.nombre = nombre;
    }

    public Cliente crearCliente(String nombre, String identificacion, String pin) {
        Cliente c = new Cliente(contadorClientes++, nombre, identificacion, pin);
        clientes.add(c);
        return c;
    }

    public Cuenta abrirCuenta(Cliente cliente, String tipoCuenta) {
        Cuenta cuenta = new Cuenta(tipoCuenta, cliente);
        cliente.agregarCuenta(cuenta);
        cuentasPorNumero.put(cuenta.getNumeroCuenta(), cuenta);
        return cuenta;
    }

    public Cuenta buscarCuenta(String numeroCuenta) {
        return cuentasPorNumero.get(numeroCuenta);
    }

    public String getNombre() { return nombre; }
    public Collection<Cuenta> getTodasLasCuentas() { return cuentasPorNumero.values(); }
}