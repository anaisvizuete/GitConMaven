package es.gimbernat.GitConMaven;

import java.util.ArrayList;

public class Principal {
    static BBDD bbdd = new BBDD();

    public static void main(String[] args) {
        System.out.println("Hola mundo");

        if (bbdd.init()) {
            System.out.println("Conexión inicializada correctamente.");
        } else {
            System.out.println("Error al inicializar la conexión.");
            return;
        }

        int opc;

        do {
            opc = Utils.menu(new String[] {
                    "Insertar empleado",
                    "Actualizar empleado",
                    "Eliminar empleado",
                    "Consultar empleados",
                    "Salir"
            });

            switch (opc) {
                case 1 -> insertar();
                case 2 -> actualizar();
                case 3 -> eliminar();
                case 4 -> consultar();

            }
        } while (opc != 0);
        bbdd.unLoad();
    }

    public static void insertar() {
        String nombre = Utils.askText("Nombre: ");
        double salario = Utils.askDecimal("Salario: ");

        Employee emp = new Employee(0, nombre, salario);
        bbdd.insertEmployee(emp);

        System.out.println("Empleado insertado");
    }

    public static void actualizar() {
        int id = Utils.askNum("ID del empleado: ");
        String nombre = Utils.askText("Nuevo nombre: ");
        double salario = Utils.askDecimal("Nuevo salario: ");

        Employee emp = new Employee(id, nombre, salario);
        bbdd.updateEmployee(emp);

        System.out.println("Empleado actualizado");
    }

    public static void eliminar() {
        int id = Utils.askNum("ID del empleado a eliminar: ");

        bbdd.deleteEmployee(id);

        System.out.println("Empleado eliminado");
    }

    public static void consultar() {
        ArrayList<Employee> empleados = bbdd.consEmployees();

        if (empleados.isEmpty()) {
            System.out.println("No hay empleados");
        } else {
            for (Employee emp : empleados) {
                System.out.println(emp);
            }
        }
    }

}
