package es.gimbernat.GitConMaven;

import es.gimbernat.GitConMaven.Utils;

public class Principal {
    public static void main() {
        System.out.println("Hola mundo");

        BBDD bbdd = new BBDD();
        if (bbdd.init()) {
            System.out.println("Conexión inicializada correctamente.");
        } else {
            System.out.println("Error al inicializar la conexión.");
        }

        String[] opciones = {
                "Insertar departamento",
                "Actualizar departamento",
                "Eliminar departamento",
                "Listar todos",
                "Salir"
        };

        int opcion;
        do {
            opcion = Utils.menu("=== MENÚ DEPARTAMENTOS ===", opciones);

            switch (opcion) {
                case 1:
                    String nombre = Utils.preguntaTexto("Nombre: ");
                    String localidad = Utils.preguntaTexto("Localidad: ");
                    Departamento dep = new Departamento(0, nombre, localidad);
                    if (bbdd.insertDepartamento(dep)) {
                        System.out.println("Insertado");
                    } else {
                        System.out.println("Error insertar");
                    }
                    break;

                case 2:
                    int idUp = Utils.preguntaNumero("ID a actualizar: ");
                    String newNom = Utils.preguntaTexto("Nuevo nombre: ");
                    String newLoc = Utils.preguntaTexto("Nueva localidad: ");
                    Departamento depUp = new Departamento(idUp, newNom, newLoc);
                    if (bbdd.updateDepartamento(depUp)) {
                        System.out.println("Actualizado");
                    } else {
                        System.out.println("Error actualizar");
                    }
                    break;

                case 3:
                    int idDel = Utils.preguntaNumero("ID a eliminar: ");
                    if (bbdd.deleteDepartamento(idDel)) {
                        System.out.println("Eliminado");
                    } else {
                        System.out.println("Error eliminar");
                    }
                    break;

                case 4:
                    if (bbdd.selectAllDepartamentos()) {
                        System.out.println("Listado completo");
                    } else {
                        System.out.println("Error listar");
                    }
                    break;
            }
        } while (opcion != 0);

        bbdd.unLoad();
    }
}
