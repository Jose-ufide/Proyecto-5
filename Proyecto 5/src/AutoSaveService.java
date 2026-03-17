
public class AutoSaveService implements Runnable {

    private Banco banco;
    private String ruta;
    private int segundos;
    private volatile boolean activo = true;

    public AutoSaveService(Banco banco, String ruta, int segundos) {
        this.banco = banco;
        this.ruta = ruta;
        this.segundos = segundos;
    }

    public void detener() { activo = false; }

    @Override
    public void run() {
        while (activo) {
            try {
                Thread.sleep(segundos * 1000L);
                BancoStorage.guardar(banco, ruta);
                // No usamos JOptionPane aquí para no interrumpir, solo silencio.
            } catch (Exception ignored) {
                // En un sistema real se loguea.
            }
        }
    }
}