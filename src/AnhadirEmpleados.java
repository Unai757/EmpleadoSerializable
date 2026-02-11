import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AnhadirEmpleados {
    public static List<Empleado>anhadirEmpleados(){
        Scanner sc = new Scanner(System.in);
        List<Empleado> empleados = new ArrayList<>();
        //Pedimos cuantos empleados quiere añadir el usuario y que nos diga su información, para luego añadirlo a la lista
        //como un objeto
        System.out.println("¿Cuantos empleados quieres añadir?");
        int numero=sc.nextInt();
        sc.nextLine();
        for(int i=0;i<numero;i++){
            System.out.println("Dime el nombre del empleado "+(i+1)+":");
            String nombre=sc.nextLine();
            System.out.println("Dime el id del empleado "+(i+1)+":");
            int id=sc.nextInt();
            sc.nextLine();
            System.out.println("Dime el salario del empleado "+(i+1)+":");
            double salario=sc.nextDouble();
            sc.nextLine();
            Empleado empleado=new Empleado(nombre,id,salario);
            empleados.add(empleado);
        }
        return empleados;
    }
}
