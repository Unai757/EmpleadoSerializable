import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Empleado> Empleados = AnhadirEmpleados.anhadirEmpleados();
        EscritorEmpleados.guardarEmpleados(Empleados);
        LectorEmpleados.leerEmpleados();

    }
}
