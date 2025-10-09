package teatromorotransversal;

import java.util.Scanner;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.InputMismatchException;


/**
 * @author lianl
 */

public class TeatroMoroTransversal {

    static final int TOTAL_ASIENTOS = 50; // Total de asientos del teatro
    static int contadorIDs = 0; // Contador para asignar ID unica a los clientes

    // Arreglos principales para manejo de datos
    static String[] estadoAsientos = new String[TOTAL_ASIENTOS]; // Puede ser: "Libre", "Reservado", "Vendido"
    static String[] seccionAsientos = new String[TOTAL_ASIENTOS]; // Guarda la sección de cada asiento
    static int[] tipoCliente = new int[TOTAL_ASIENTOS]; // 1=Niño, 2=Mujer, 3=Estudiante, 4=Tercera Edad, 5=General
    static int[] idCliente = new int[TOTAL_ASIENTOS]; // Relaciona asiento con cliente
    static String[] nombresClientes = new String[TOTAL_ASIENTOS]; // Nombre del comprador o reservante
    static String[] fechaVenta = new String[TOTAL_ASIENTOS]; // Fecha de la compra

    // Listas dinámicas para almacenar datos de clientes
    static ArrayList<String> listaClientes = new ArrayList<>();
    static ArrayList<Integer> listaIDs = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);


    public static void main(String[] args) {
        // Inicializa los asientos
        for (int i = 0; i < TOTAL_ASIENTOS; i++) {
            estadoAsientos[i] = "Libre";
            seccionAsientos[i] = asignarSeccionPorAsiento(i);
        }

        // Inicia el menú
        mostrarMenu();
    }


    // Asigna sección segun número de asiento
    public static String asignarSeccionPorAsiento(int i) {
        if (i < 10) return "VIP";
        else if (i < 20) return "Palco";
        else if (i < 30) return "Platea Baja";
        else if (i < 40) return "Platea Alta";
        else return "Galería";
    }

    // Devuelve el precio base según la sección
    public static int obtenerPrecioPorSeccion(String seccion) {
        return switch (seccion) {
            case "VIP" -> 35000;
            case "Palco" -> 30000;
            case "Platea Baja" -> 25000;
            case "Platea Alta" -> 20000;
            case "Galería" -> 15000;
            default -> 0;
        };
    }


    // Mostrar menú principal
    public static void mostrarMenu() {
        int opcion = 0;
        do {
            System.out.println("\n=== TEATRO MORO ===");
            System.out.println("1. Reservar un asiento");
            System.out.println("2. Modificar una reserva");
            System.out.println("3. Comprar entradas");
            System.out.println("4. Cancelar reserva/compra");
            System.out.println("5. Imprimir boletas");
            System.out.println("6. Mostrar estado de los asientos");
            System.out.println("7. Salir");
            System.out.print("\nSeleccione una opción: ");

            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); // limpiar buffer
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Ingrese un número.");
                scanner.nextLine();
                continue;
            }

            switch (opcion) {
                case 1 -> reservarAsiento();
                case 2 -> modificarReserva();
                case 3 -> comprarEntradas();
                case 4 -> cancelarReserva();
                case 5 -> imprimirBoletas();
                case 6 -> mostrarAsientos();
                case 7 -> System.out.println("Gracias por su visita.");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 7);
    }

    // Mostrar todos los asientos
    public static void mostrarAsientos() {
        System.out.println("\n=== Estado de los Asientos ===");
        String[] secciones = {"VIP", "Palco", "Platea Baja", "Platea Alta", "Galería"};

        for (String seccion : secciones) {
            System.out.print(seccion + ": ");
            for (int i = 0; i < TOTAL_ASIENTOS; i++) {
                if (seccionAsientos[i].equals(seccion)) {
                    System.out.print(estadoAsientos[i].charAt(0) + "(" + (i + 1) + ") ");
                }
            }
            System.out.println();
        }
        System.out.println("L=Libre | R=Reservado | V=Vendido");
    }

    // Reservar asiento
    public static void reservarAsiento() {
        mostrarAsientos();
        int asiento = leerEntero("Ingrese número de asiento a reservar (1-" + TOTAL_ASIENTOS + "): ", 1, TOTAL_ASIENTOS) - 1;

        if (estadoAsientos[asiento].equals("Libre")) {
            estadoAsientos[asiento] = "Reservado";
            System.out.println("Asiento " + (asiento + 1) + " reservado correctamente.");
        } else {
            System.out.println("Asiento no disponible.");
        }
    }

    // Modificar reserva
    public static void modificarReserva() {
        mostrarAsientos();
        int asientoActual = leerEntero("Ingrese número de asiento a modificar (1-" + TOTAL_ASIENTOS + "): ", 1, TOTAL_ASIENTOS) - 1;

        if (estadoAsientos[asientoActual].equals("Reservado")) {
            int nuevoAsiento = leerEntero("Ingrese nuevo número de asiento: ", 1, TOTAL_ASIENTOS) - 1;
            if (estadoAsientos[nuevoAsiento].equals("Libre")) {
                estadoAsientos[asientoActual] = "Libre";
                estadoAsientos[nuevoAsiento] = "Reservado";
                System.out.println("Reserva modificada correctamente.");
            } else {
                System.out.println("Nuevo asiento no disponible.");
            }
        } else {
            System.out.println("No existe reserva en ese asiento.");
        }
    }

    // Comprar entradas
    public static void comprarEntradas() {
        System.out.println("=== Compra de entradas ===");
        System.out.print("Ingrese su nombre: ");
        String nombre = scanner.nextLine();

        // Crear o recuperar ID del cliente
        int idActual;
        int indexExistente = listaClientes.indexOf(nombre);
        if (indexExistente != -1) {
            idActual = listaIDs.get(indexExistente);
        } else {
            contadorIDs++;
            idActual = contadorIDs;
            listaClientes.add(nombre);
            listaIDs.add(idActual);
        }

        int cantidad = leerEntero("Cantidad de entradas a comprar: ", 1, TOTAL_ASIENTOS);

        for (int i = 0; i < cantidad; i++) {
            mostrarAsientos();
            System.out.println("\n=== Compra de la entrada " + (i + 1) + " de " + cantidad + " ===");

            int asiento = leerEntero("Ingrese número de asiento a comprar (1-" + TOTAL_ASIENTOS + "): ", 1, TOTAL_ASIENTOS) - 1;

            if (estadoAsientos[asiento].equals("Vendido")) {
                System.out.println("Asiento ya vendido. Elija otro.");
                i--;
                continue;
            }

            // Aplicar descuento segun tipo de cliente
            int tipo;
            do {
                System.out.println("Seleccione tipo de cliente:");
                System.out.println("1. Niño (5%)");
                System.out.println("2. Mujer (7%)");
                System.out.println("3. Estudiante (25%)");
                System.out.println("4. Tercera Edad (30%)");
                System.out.println("5. Público General (0%)");
                tipo = leerEntero("Ingrese opción (1-5): ", 1, 5);
            } while (tipo < 1 || tipo > 5);

            // Registrar compra
            estadoAsientos[asiento] = "Vendido";
            nombresClientes[asiento] = nombre;
            idCliente[asiento] = idActual;
            tipoCliente[asiento] = tipo;
            fechaVenta[asiento] = new SimpleDateFormat("dd/MM/yyyy").format(new Date());

            // Calcular precio segun tipo de cliente
            int precioBase = obtenerPrecioPorSeccion(seccionAsientos[asiento]);
            int descuento = switch (tipo) {
                case 1 -> precioBase * 5 / 100;
                case 2 -> precioBase * 7 / 100;
                case 3 -> precioBase * 25 / 100;
                case 4 -> precioBase * 30 / 100;
                default -> 0;
            };
            int precioFinal = precioBase - descuento;

            System.out.println("\nAsiento " + (asiento + 1) + " comprado correctamente.");
            System.out.println("Sección: " + seccionAsientos[asiento]);
            System.out.println("Precio base: $" + precioBase);
            System.out.println("Descuento: $" + descuento);
            System.out.println("Total a pagar por esta entrada: $" + precioFinal);
        }

        System.out.println("\nCliente ID: " + idActual + " | " + cantidad + " entradas compradas exitosamente.");
    }

    // Cancelar reserva o compra de entrada
    public static void cancelarReserva() {
        mostrarAsientos();
        int asiento = leerEntero("Ingrese número de asiento a cancelar (1-" + TOTAL_ASIENTOS + "): ", 1, TOTAL_ASIENTOS) - 1;

        if (estadoAsientos[asiento].equals("Vendido") || estadoAsientos[asiento].equals("Reservado")) {
            estadoAsientos[asiento] = "Libre";
            nombresClientes[asiento] = null;
            idCliente[asiento] = 0;
            tipoCliente[asiento] = 0;
            fechaVenta[asiento] = null;
            System.out.println("Asiento cancelado correctamente.");
        } else {
            System.out.println("Asiento ya estaba libre.");
        }
    }

    // Imprimir boleta del cliente 
    public static void imprimirBoletas() {
        System.out.println("\n=== BOLETAS POR CLIENTE ===");
        ArrayList<String> clientesProcesados = new ArrayList<>();

        for (int i = 0; i < TOTAL_ASIENTOS; i++) {
            if (estadoAsientos[i].equals("Vendido") && !clientesProcesados.contains(nombresClientes[i])) {
                String cliente = nombresClientes[i];
                int id = idCliente[i];
                int totalPagar = 0;
                ArrayList<String> detalleAsientos = new ArrayList<>();

                // Recorre todos los asientos vendidos al cliente
                for (int j = 0; j < TOTAL_ASIENTOS; j++) {
                    if (estadoAsientos[j].equals("Vendido") && nombresClientes[j].equals(cliente)) {
                        detalleAsientos.add("Asiento " + (j + 1) + " (" + seccionAsientos[j] + ")");
                        int precioBase = obtenerPrecioPorSeccion(seccionAsientos[j]);
                        int descuento = switch (tipoCliente[j]) {
                            case 1 -> precioBase * 5 / 100;
                            case 2 -> precioBase * 7 / 100;
                            case 3 -> precioBase * 25 / 100;
                            case 4 -> precioBase * 30 / 100;
                            default -> 0;
                        };
                        totalPagar += precioBase - descuento;
                    }
                }

                // Mostrar boleta
                System.out.println("\n--- Boleta ---");
                System.out.println("ID Cliente: " + id);
                System.out.println("Cliente: " + cliente);
                System.out.println("Fecha: " + new SimpleDateFormat("dd/MM/yyyy").format(new Date()));
                System.out.println("Entradas compradas:");
                for (String detalle : detalleAsientos) {
                    System.out.println(" - " + detalle);
                }
                System.out.println("Total a pagar: $" + totalPagar);
                System.out.println("---------------------------");

                clientesProcesados.add(cliente);
            }
        }
    }


    // Función auxiliar para validar que el usuario ingrese número valido
    public static int leerEntero(String mensaje, int min, int max) {
        int valor;
        while (true) {
            System.out.print(mensaje);
            try {
                valor = scanner.nextInt();
                scanner.nextLine();
                if (valor < min || valor > max) {
                    System.out.println("Ingrese un número dentro del rango (" + min + "-" + max + ").");
                    continue;
                }
                return valor;
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Ingrese un número.");
                scanner.nextLine();
            }
        }
    }
}
