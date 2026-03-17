
import java.io.Serializable;

public class Comprobante implements Serializable {
    private static final long serialVersionUID = 1L;

    private static int contador = 1;
    private int idComprobante = contador++;

    private String banco;
    private String cajero;
    private String ubicacion;
    private Transaccion transaccion;

    public Comprobante(String banco, String cajero, String ubicacion, Transaccion transaccion) {
        this.banco = banco;
        this.cajero = cajero;
        this.ubicacion = ubicacion;
        this.transaccion = transaccion;
    }

    public String generarTexto() {
        return "------- Comprobante -------\n" +
               "Banco: " + banco + "\n" +
               "Cajero: " + cajero + " (" + ubicacion + ")\n" +
               "ID Comp.: " + idComprobante + "\n\n" +
               transaccion.generarDescripcion() +
               "---------------------------\n" +
               "Gracias por utilizar " + banco + "\n";
    }
}