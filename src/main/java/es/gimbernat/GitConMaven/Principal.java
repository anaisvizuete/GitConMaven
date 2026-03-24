package es.gimbernat.GitConMaven;

public class Principal {
    static void main() {
        System.out.println("Hola mundo");

        BBDD bbdd = new BBDD();
        if (bbdd.init()) {
            System.out.println("Conexión inicializada correctamente.");
        } else {
            System.out.println("Error al inicializar la conexión.");
        }

        bbdd.unLoad();
    }
}
