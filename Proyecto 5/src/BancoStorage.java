
import java.io.*;

public class BancoStorage {

    public static void guardar(Banco banco, String ruta) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ruta))) {
            oos.writeObject(banco);
        }
    }

    public static Banco cargar(String ruta) throws IOException, ClassNotFoundException {
        File f = new File(ruta);
        if (!f.exists()) return null;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ruta))) {
            return (Banco) ois.readObject();
        }
    }
}