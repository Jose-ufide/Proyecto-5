
import java.io.Serializable;

public class Funcionario extends Persona implements Serializable {
    private static final long serialVersionUID = 1L;

    private String clave;

    public Funcionario(int id, String nombreCompleto, String identificacion, String clave) {
        super(id, nombreCompleto, identificacion);
        this.clave = clave;
    }

    public boolean validarClave(String claveIngresada) {
        return clave != null && clave.equals(claveIngresada);
    }
}