import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.List;

public class EscritorEmpleados {
    public static void guardarEmpleados(List<Empleado> empleados) {
        //Creamos el archivo y guardamos la lista de empleados
        try (ObjectOutputStream oos = new ObjectOutputStream(new
                FileOutputStream("Empleados.ser"))) {
            oos.writeObject(empleados);


        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}

