import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.List;

public class LectorEmpleados {
    public static void leerEmpleados() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("Empleados.ser"))) {

                List<Empleado> empleados2 = (List<Empleado>) ois.readObject();

                //Recorremos la lista para mostrar la información de todos los objetos de la lista
                for (Empleado empleado : empleados2) {
                    System.out.println(empleado.getNombre());
                    System.out.println(empleado.getId());
                    System.out.println(empleado.getSalario());
                }



        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException("Se produjo un error de entrada/salida:",e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Clase no encontrada", e);
        }
    }
}
