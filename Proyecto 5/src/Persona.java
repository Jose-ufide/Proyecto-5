
import java.io.Serializable;

public abstract class Persona implements Serializable {
    private static final long serialVersionUID = 1L;

    protected int id;
    protected String nombreCompleto;
    protected String identificacion;

    public Persona(int id, String nombreCompleto, String identificacion) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.identificacion = identificacion;
    }

    public int getId() { return id; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getIdentificacion() { return identificacion; }
}