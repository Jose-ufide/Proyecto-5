
import javax.swing.*;
import java.util.List;

public class CajeroAuto {

    private String idCajero;
    private String ubicacion;
    private Banco banco;

    private Cliente clienteActual;
    private Cuenta cuentaActual;

    public CajeroAuto(String idCajero, String ubicacion, Banco banco) {
        this.idCajero = idCajero;
        this.ubicacion = ubicacion;
        this.banco = banco;
    }

    public void iniciar() {
        while (true) {
            try {
                autenticar();
                menuPrincipal();
            } catch (AutenticacionException e) {
                JOptionPane.showMessageDialog(null, e.getMessage(), "Autenticación", JOptionPane.ERROR_MESSAGE);
            }

            int seguir = JOptionPane.showConfirmDialog(null, "¿Desea atender otro cliente?", "Continuar",
                    JOptionPane.YES_NO_OPTION);
            if (seguir != JOptionPane.YES_OPTION) break;
        }
        JOptionPane.showMessageDialog(null, "Gracias por utilizar " + banco.getNombre() + ".");
    }

    private void autenticar() throws AutenticacionException {
        clienteActual = null;
        cuentaActual = null;

        String numeroCuenta = JOptionPane.showInputDialog(
                null,
                "Bienvenido a " + banco.getNombre() + "\nCajero: " + idCajero + " - " + ubicacion + "\n\n" +
                "Digite su número de cuenta):",
                "Ingreso", JOptionPane.QUESTION_MESSAGE
        );

        if (numeroCuenta == null) throw new AutenticacionException("Operación cancelada.");

        numeroCuenta = numeroCuenta.trim();
        Cuenta cuenta = banco.buscarCuenta(numeroCuenta);
        if (cuenta == null) throw new AutenticacionException("Cuenta no encontrada: " + numeroCuenta);

        Cliente cliente = cuenta.getCliente();

        for (int intento = 1; intento <= 3; intento++) {
            String pin = JOptionPane.showInputDialog(
                    null,
                    "Cuenta: " + cuenta.getNumeroCuenta() + "\nCliente: " + cliente.getNombreCompleto() + "\n\n" +
                    "Digite su PIN (intento " + intento + " de 3):",
                    "PIN", JOptionPane.QUESTION_MESSAGE
            );

            if (pin == null) throw new AutenticacionException("Operación cancelada.");

            if (cliente.validarPin(pin.trim())) {
                clienteActual = cliente;
                cuentaActual = cuenta;
                return;
            }
        }

        throw new AutenticacionException("PIN incorrecto. Sesión rechazada.");
    }

    private void menuPrincipal() {
        boolean salir = false;
        while (!salir) {
            String opcion = JOptionPane.showInputDialog(
                    null,
                    "Cliente: " + clienteActual.getNombreCompleto() + "\n" +
                    "Cuenta : " + cuentaActual.getNumeroCuenta() + "\n" +
                    "Saldo  : ₡" + cuentaActual.getSaldo() + "\n\n" +
                    "1) Retiro\n2) Depósito\n3) Transferencia\n4) Movimientos\n5) Salir\n\n" +
                    "Opción:",
                    "Menú Principal", JOptionPane.QUESTION_MESSAGE
            );
            if (opcion == null) return;

            switch (opcion.trim()) {
                case "1": ejecutarRetiro(); break;
                case "2": ejecutarDeposito(); break;
                case "3": ejecutarTransferencia(); break;
                case "4": mostrarMovimientos(); break;
                case "5": salir = true; break;
                default: JOptionPane.showMessageDialog(null, "Opción inválida."); break;
            }
        }
    }

    private void ejecutarDeposito() {
        String input = JOptionPane.showInputDialog(null, "Monto a depositar:", "Depósito", JOptionPane.QUESTION_MESSAGE);
        if (input == null) return;

        try {
            double monto = Double.parseDouble(input);
            // ✅ Polimorfismo: referencia tipo base, objeto tipo hijo
            Transaccion t = new Deposito(monto, cuentaActual.getNumeroCuenta());
            t.aplicar(banco);

            mostrarComprobante(t);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Monto inválido.");
        } catch (OperacionBancariaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void ejecutarRetiro() {
        String input = JOptionPane.showInputDialog(null, "Monto a retirar:", "Retiro", JOptionPane.QUESTION_MESSAGE);
        if (input == null) return;

        try {
            double monto = Double.parseDouble(input);
            Transaccion t = new Retiro(monto, cuentaActual.getNumeroCuenta());
            t.aplicar(banco);

            mostrarComprobante(t);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Monto inválido.");
        } catch (OperacionBancariaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void ejecutarTransferencia() {
        String destino = JOptionPane.showInputDialog(null, "Cuenta destino (Ej: 002):", "Transferencia",
                JOptionPane.QUESTION_MESSAGE);
        if (destino == null) return;

        String inputMonto = JOptionPane.showInputDialog(null, "Monto a transferir:", "Transferencia",
                JOptionPane.QUESTION_MESSAGE);
        if (inputMonto == null) return;

        try {
            double monto = Double.parseDouble(inputMonto);
            Transaccion t = new TransferenciaSalida(monto, cuentaActual.getNumeroCuenta(), destino.trim());
            t.aplicar(banco);

            mostrarComprobante(t);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Monto inválido.");
        } catch (OperacionBancariaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mostrarMovimientos() {
        List<Transaccion> lista = cuentaActual.getTransacciones();
        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay movimientos.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Movimientos cuenta ").append(cuentaActual.getNumeroCuenta()).append("\n\n");
        for (Transaccion t : lista) {
            sb.append(t.generarDescripcion()).append("\n-------------------------\n");
        }

        JTextArea area = new JTextArea(sb.toString(), 20, 45);
        area.setEditable(false);
        JOptionPane.showMessageDialog(null, new JScrollPane(area), "Movimientos", JOptionPane.INFORMATION_MESSAGE);
    }

    private void mostrarComprobante(Transaccion t) {
        Comprobante c = new Comprobante(banco.getNombre(), idCajero, ubicacion, t);
        JOptionPane.showMessageDialog(null, c.generarTexto(), "Comprobante", JOptionPane.INFORMATION_MESSAGE);
    }
}