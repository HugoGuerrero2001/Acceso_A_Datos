package dam;

import java.util.Scanner;

public class Planetas {

    public static void main(String[] args) {

        // 1. Conectar y preparar la tabla
        PlanetasDAO p = new PlanetasDAO();
        
        p.conectarBD();
        
        if (!p.estaConectado()) {
            System.out.println("No hay conexión, el programa termina.");
            return;
        }
        p.crearTabla();

        // 2. Menú
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== PLANETAS =====");
            System.out.println("1. Insertar planeta");
            System.out.println("2. Listar planetas");
            System.out.println("3. Consultar planeta por nombre");
            System.out.println("4. Modificar planeta");
            System.out.println("5. Borrar planeta");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
            case 1:
                System.out.print("Nombre: ");
                String name = sc.nextLine();
                System.out.print("Tipo: ");
                String type = sc.nextLine();
                System.out.print("Tamaño: ");
                double size = Double.parseDouble(sc.nextLine());
                System.out.print("¿Tiene anillos? (s/n): ");
                boolean rings = sc.nextLine().equalsIgnoreCase("s");
                System.out.print("Fecha (AAAA-MM-DD): ");
                String fecha = sc.nextLine();
                
                p.insertarPlaneta(name, type, size, rings, fecha);
                break;

            case 2:
                p.listarPlanetas();
                break;

            case 3:
                System.out.print("Nombre a buscar: ");
                p.consultarPlaneta(sc.nextLine());
                break;

            case 4:
                System.out.print("ID del planeta a modificar: ");
                int idMod = Integer.parseInt(sc.nextLine());
                System.out.print("Nuevo nombre: ");
                String nuevoNombre = sc.nextLine();
                System.out.print("Nuevo tipo: ");
                String nuevoTipo = sc.nextLine();
                System.out.print("Nuevo tamaño: ");
                double nuevoSize = Double.parseDouble(sc.nextLine());
                p.modificarPlaneta(idMod, nuevoNombre, nuevoTipo, nuevoSize);
                break;

            case 5:
                System.out.print("ID del planeta a borrar: ");
                int idBorrar = Integer.parseInt(sc.nextLine());
                p.borrarPlaneta(idBorrar);
                break;

            case 0:
                System.out.println("Adiós");
                break;

            default:
                System.out.println("Opción no válida");
            }

        } while (opcion != 0);

        // 3. Cerrar todo
        sc.close();
        p.cerrarConexion();
    }
}