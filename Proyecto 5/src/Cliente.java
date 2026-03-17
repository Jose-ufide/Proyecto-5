
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Cliente extends Persona implements Serializable {
    private static final long serialVersionUID = 1L;

    private String pin;
    private List<Cuenta> cuentas = new ArrayList<>();

    public Cliente(int id, String nombreCompleto, String identificacion, String pin) {
        super(id, nombreCompleto, identificacion);
        this.pin = pin;
    }

    public boolean validarPin(String pinIngresado) {
        return pin != null && pin.equals(pinIngresado);
    }

    public void agregarCuenta(Cuenta cuenta) {
        cuentas.add(cuenta);
    }

    public List<Cuenta> getCuentas() { return cuentas; }
}