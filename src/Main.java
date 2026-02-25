import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        File carpeta = new File("carpetilla");
        if (!carpeta.exists()) {
            if (carpeta.mkdir()) {
                System.out.println("has creado una carpeta");
            } else {
                System.out.println("Error 404");
            }
            String texto = "Texto";
            try (FileOutputStream fos = new FileOutputStream("archivo.txt")) {
                byte[] bytes = texto.getBytes();
                fos.write(bytes);
                System.out.println("Archivo guardado correctamente");
            } catch (Exception e) {
                System.out.println("Error 404");
            }
            System.out.println("\nContenido de la carpeta myfolder:");

            File[] archivos = carpeta.listFiles();

            if (archivos != null) {
                for (File archivo : archivos) {
                    if (archivo.isFile()) {
                        System.out.println("\nArchivo: " + archivo.getName());

                        try (FileInputStream fis = new FileInputStream(archivo)) {
                            int contenido;
                            while ((contenido = fis.read()) != -1) {
                                System.out.print((char) contenido);
                            }
                            System.out.println();
                        } catch (IOException e) {
                            System.out.println("Error al leer el archivo");
                        }
                    }
                }
            } else {
                System.out.println("La carpeta está vacía o no existe.");
            }
        }
    }
}
