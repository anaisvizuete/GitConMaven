package es.gimbernat.GitConMaven;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class Utils {
    /**
     * Pregunta un número entero haciendo la pregunta que se indica
     *
     * @param mensaje Pregunta que se muestra al usuario
     * @return Número entero introducido por el usuario
     */
    public static int askNum(String mensaje) {
        do {
            try {
                Scanner s = new Scanner(System.in);
                System.out.println(mensaje);
                return Integer.parseInt(s.nextLine());
            } catch (NumberFormatException e) {
                System.err.println("Formato de número incorrecto.");
            }
        } while (true);
    }

    /**
     * Pregunta un número double haciendo la pregunta que se indica
     *
     * @param mensaje Pregunta que se muestra al usuario
     * @return Número double introducido por el usuario
     */
    public static double askDecimal(String mensaje) {
        do {
            try {
                Scanner s = new Scanner(System.in);
                System.out.println(mensaje);
                return Double.parseDouble(s.nextLine());
            } catch (NumberFormatException e) {
                System.err.println("Formato de número incorrecto.");
            }
        } while (true);
    }

    /**
     * Pregunta un texto haciendo la pregunta que se indica
     *
     * @param mensaje Pregunta que se muestra al usuario
     * @return Texto introducido por el usuario
     */
    public static String askText(String mensaje) {
        Scanner s = new Scanner(System.in);
        System.out.println(mensaje);
        return s.nextLine();
    }

    /**
     * Hace la pregunta de sí o no al usuario utilizando el texto indicado
     *
     * @param mensaje Pregunta que se muestra al usuario
     * @return True si el usuario escribe S o s. False si escribe N o n
     */
    public static boolean askFlag(String mensaje) {
        Scanner s = new Scanner(System.in);
        String opcion;
        do {
            System.out.println(mensaje);
            System.out.println("S / N");
            opcion = s.nextLine().toLowerCase();
        } while (!opcion.startsWith("s") && !opcion.startsWith("n"));
        if (opcion.startsWith("s")) return true;
        else return false;
    }

    /**
     * Pregunta una fecha por consola
     *
     * @param mensaje Mensaje que se da al usuario
     * @return LocalDate inicializado con los valores indicados por el usuario
     */
    public static LocalDate askDate(String mensaje) {
        Scanner s = new Scanner(System.in);
        System.out.println(mensaje);
        int dia = Utils.askNum("Día:");
        int mes = Utils.askNum("Mes:");
        int anyo = Utils.askNum("Año:");
        return LocalDate.of(anyo, mes, dia);
    }

    /**
     * Pregunta una fecha por consola
     *
     * @param mensaje Mensaje que se da al usuario
     * @return LocalDateTime inicializado con los valores indicados por el usuario
     */
    public static LocalDateTime askFechaHora(String mensaje) {
        Scanner s = new Scanner(System.in);
        System.out.println(mensaje);
        int dia = Utils.askNum("Día:");
        int mes = Utils.askNum("Mes:");
        int anyo = Utils.askNum("Año:");
        int hora = Utils.askNum("Hora:");
        int minuto = Utils.askNum("Minuto:");
        return LocalDateTime.of(anyo, mes, dia, hora, minuto);
    }

    /**
     * Pregunta al usuario entre las diferentes alternativas dadas por un enum
     *
     * @param <T>       Enum
     * @param mensaje   Pregunta que se hace al usuario
     * @param enumClass Enum sobre el que se pregunta
     * @return Opción del enum escogida por el usuario
     */
    public static <T extends Enum<T>> T askEnum(String mensaje, Class<T> enumClass) {
        T[] enumValues = enumClass.getEnumConstants();
        int opc;
        do {
            for (int i = 0; i < enumValues.length; i++) {
                System.out.println((i + 1) + ". " + enumValues[i]);
            }
            opc = Utils.askNum(mensaje);
        } while (opc < 1 || opc > enumValues.length);
        return enumValues[opc - 1];
    }

    /**
     * Muestra al usuario las opciones de un menú y le pide escoger una opción
     *
     * @param titulo   Título del menú
     * @param opciones Opciones del menú
     * @return La opción escogida. En caso de escoger la opción de Salir o Volver se retorna un 0.
     */
    public static int menu(String titulo, String[] opciones) {
        System.out.println(titulo);
        return menu(opciones);
    }

    /**
     * Muestra al usuario las opciones de un menú y le pide escoger una opción
     *
     * @param opciones Opciones del menú
     * @return La opción escogida. En caso de escoger la opción de Salir o Volver se retorna un 0.
     */
    public static int menu(String[] opciones) {
        int opc = -1;
        do {
            for (int i = 0; i < opciones.length; i++) {
                System.out.println((i + 1) + ". " + opciones[i]);
            }
            opc = askNum("Escoge: ");
        } while (opc < 1 || opc > opciones.length);
        if (opc == opciones.length)
            opc = 0;
        return opc;
    }

    /**
     * Genera un número aleatorio entre un número mínimo y máximo incluidos.
     *
     * @param min Límite inferior
     * @param max Límite superior
     * @return El número generado
     */
    public static int numRandom(int min, int max) {
        return (int) (Math.random() * (max - min + 1)) + min;
    }

    /**
     * Retorna un String con la representación de un LocalDateTime
     *
     * @param dateTime Fecha/hora que se quiere mostrar
     * @return String con la información
     */
    public static String dateTimeToString(LocalDateTime dateTime) {
        String str = dateTime.getDayOfMonth() + "/" + dateTime.getMonthValue() + "/" + dateTime.getYear() + " - " +
                dateTime.getHour() + ":" + dateTime.getMinute();
        return str;
    }

    /**
     * Retorna un String con la representación de un LocalDate
     *
     * @param date Fecha que se quiere mostrar
     * @return String con la información
     */
    public static String dateToString(LocalDate date) {
        String str = date.getDayOfMonth() + "/" + date.getMonthValue() + "/" + date.getYear();
        return str;
    }

    /**
     * Transforma un texto a LocalDate
     * @param txtLocalDate fecha que sigue el formato yyyy-mm-dd
     * @return LocalDate con esa información
     */
    public static LocalDate parseLocalDate(String txtLocalDate) {
        String[] dataPiece = txtLocalDate.split("-");
        int year = Integer.parseInt(dataPiece[0]);
        int month = Integer.parseInt(dataPiece[1]);
        int day = Integer.parseInt(dataPiece[2]);
        return LocalDate.of(year, month, day);
    }
    
}
