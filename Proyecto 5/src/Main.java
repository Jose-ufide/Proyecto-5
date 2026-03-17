
import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        final String ARCHIVO = "fidebank.dat";

        Banco banco = null;
        try {
            banco = BancoStorage.cargar(ARCHIVO); // Serialización 
        } catch (Exception ignored) {}

        if (banco == null) {
            banco = new Banco("FideBank");

            // Datos de prueba (2 cuentas para transferencias)
            Cliente c1 = banco.crearCliente("Juan Pérez", "001", "1234");
            Cuenta a1 = banco.abrirCuenta(c1, "Ahorros");

            Cliente c2 = banco.crearCliente("María López", "002", "4321");
            Cuenta a2 = banco.abrirCuenta(c2, "Ahorros");

            // Cargar saldo usando transacciones polimórficas
            try {
                new Deposito(200000, a1.getNumeroCuenta()).aplicar(banco);
                new Deposito(50000, a2.getNumeroCuenta()).aplicar(banco);
            } catch (OperacionBancariaException ignored) {}
        }

        // ✅ Multihilos (opcional): autoguardado cada 15 segundos
        AutoSaveService autosave = new AutoSaveService(banco, ARCHIVO, 15);
        Thread hilo = new Thread(autosave, "AutoSaveThread");
        hilo.setDaemon(true);
        hilo.start();


        CajeroAuto cajero = new CajeroAuto("CAJ-001", "Alajuela", banco);
        cajero.iniciar();

        // Guardado final
        try {
            BancoStorage.guardar(banco, ARCHIVO); // Serialización 
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se pudo guardar: " + e.getMessage());
        }

        autosave.detener();
    }
}