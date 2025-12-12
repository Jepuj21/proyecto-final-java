import com.cine.Model.ActorModel;
import com.cine.Model.CityModel;
import com.cine.Model.CoutryModel;
import com.cine.Data.Actor;
import com.cine.Data.City;
import com.cine.Data.Coutry;
import com.cine.Data.Entity;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ActorModel actorModel;
    private static CityModel cityModel;
    private static CoutryModel coutryModel;
    private static Scanner scanner;

    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        inicializarModelos();
        
        boolean continuar = true;
        while (continuar) {
            mostrarMenu();
            int opcion = obtenerOpcion();
            
            switch (opcion) {
                case 1:
                    menuActores();
                    break;
                case 2:
                    menuCiudades();
                    break;
                case 3:
                    menuPaises();
                    break;
                case 4:
                    continuar = false;
                    cerrarConexiones();
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
        scanner.close();
    }

    private static void inicializarModelos() {
        actorModel = new ActorModel();
        cityModel = new CityModel();
        coutryModel = new CoutryModel();
        
        System.out.println("Modelos inicializados correctamente.");
        System.out.println("\n⚠️  IMPORTANTE: Asegúrate de que:");
        System.out.println("   1. MySQL está ejecutándose en localhost:3306");
        System.out.println("   2. Tienes la base de datos 'sakila' creada");
        System.out.println("   3. El usuario 'root' con contraseña vacía existe");
        System.out.println("   4. El conector MySQL (mysql-connector-java) está en el classpath\n");
        
        // Verificar conexión
        if (actorModel.getMessage() != null && actorModel.getMessage().contains("Error")) {
            System.err.println("❌ Error de conexión: " + actorModel.getMessage());
            System.err.println("La aplicación continuará pero las operaciones de base de datos fallarán.\n");
        } else {
            System.out.println("✅ Conexión a base de datos establecida.\n");
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n========== MENU PRINCIPAL ==========");
        System.out.println("1. Gestionar Actores");
        System.out.println("2. Gestionar Ciudades");
        System.out.println("3. Gestionar Países");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void menuActores() {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n========== MENU ACTORES ==========");
            System.out.println("1. Ver todos los actores");
            System.out.println("2. Buscar actor por ID");
            System.out.println("3. Buscar actores por nombre");
            System.out.println("4. Volver al menú principal");
            System.out.print("Seleccione una opción: ");
            
            int opcion = obtenerOpcion();
            switch (opcion) {
                case 1:
                    verTodosActores();
                    break;
                case 2:
                    buscarActorPorID();
                    break;
                case 3:
                    buscarActoresPorNombre();
                    break;
                case 4:
                    volver = true;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    private static void menuCiudades() {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n========== MENU CIUDADES ==========");
            System.out.println("1. Ver todas las ciudades");
            System.out.println("2. Buscar ciudad por ID");
            System.out.println("3. Buscar ciudades por nombre");
            System.out.println("4. Volver al menú principal");
            System.out.print("Seleccione una opción: ");
            
            int opcion = obtenerOpcion();
            switch (opcion) {
                case 1:
                    verTodasCiudades();
                    break;
                case 2:
                    buscarCiudadPorID();
                    break;
                case 3:
                    buscarCiudadesPorNombre();
                    break;
                case 4:
                    volver = true;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    private static void menuPaises() {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n========== MENU PAÍSES ==========");
            System.out.println("1. Ver todos los países");
            System.out.println("2. Buscar país por ID");
            System.out.println("3. Buscar países por nombre");
            System.out.println("4. Volver al menú principal");
            System.out.print("Seleccione una opción: ");
            
            int opcion = obtenerOpcion();
            switch (opcion) {
                case 1:
                    verTodosPaises();
                    break;
                case 2:
                    buscarPaisPorID();
                    break;
                case 3:
                    buscarPaisesPorNombre();
                    break;
                case 4:
                    volver = true;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    // MÉTODOS PARA ACTORES
    private static void verTodosActores() {
        ArrayList<? extends Entity> actores = actorModel.Get();
        if (actorModel.getMessage() != null && actorModel.getMessage().contains("Error")) {
            System.err.println("\n❌ " + actorModel.getMessage());
            return;
        }
        if (actores == null || actores.isEmpty()) {
            System.out.println("No hay actores disponibles.");
            return;
        }
        System.out.println("\n========== LISTA DE ACTORES ==========");
        System.out.printf("%-5s %-20s %-20s %s\n", "ID", "Nombre", "Apellido", "Última Actualización");
        System.out.println("-----------------------------------------------------------");
        for (Entity e : actores) {
            Actor actor = (Actor) e;
            System.out.printf("%-5d %-20s %-20s %s\n", actor.ID, actor.FirsName, actor.LastName, actor.UpdateDate);
        }
    }

    private static void buscarActorPorID() {
        System.out.print("Ingrese el ID del actor: ");
        short id = scanner.nextShort();
        ArrayList<? extends Entity> resultado = actorModel.Get(id);
        if (resultado != null && !resultado.isEmpty()) {
            Actor actor = (Actor) resultado.get(0);
            System.out.println("\nActor encontrado:");
            System.out.printf("ID: %d\nNombre: %s\nApellido: %s\nÚltima Actualización: %s\n", 
                actor.ID, actor.FirsName, actor.LastName, actor.UpdateDate);
        } else {
            System.out.println("Actor no encontrado.");
        }
    }

    private static void buscarActoresPorNombre() {
        System.out.print("Ingrese el nombre o apellido a buscar: ");
        scanner.nextLine();
        String busqueda = scanner.nextLine();
        ArrayList<? extends Entity> resultado = actorModel.Get(busqueda);
        if (resultado != null && !resultado.isEmpty()) {
            System.out.println("\n========== RESULTADOS DE BÚSQUEDA ==========");
            System.out.printf("%-5s %-20s %-20s %s\n", "ID", "Nombre", "Apellido", "Última Actualización");
            System.out.println("-----------------------------------------------------------");
            for (Entity e : resultado) {
                Actor actor = (Actor) e;
                System.out.printf("%-5d %-20s %-20s %s\n", actor.ID, actor.FirsName, actor.LastName, actor.UpdateDate);
            }
        } else {
            System.out.println("No se encontraron actores.");
        }
    }

    // MÉTODOS PARA CIUDADES
    private static void verTodasCiudades() {
        ArrayList<? extends Entity> ciudades = cityModel.Get();
        if (ciudades == null || ciudades.isEmpty()) {
            System.out.println("No hay ciudades disponibles.");
            return;
        }
        System.out.println("\n========== LISTA DE CIUDADES ==========");
        System.out.printf("%-5s %-30s %-30s %s\n", "ID", "Ciudad", "País", "Última Actualización");
        System.out.println("-----------------------------------------------------------");
        for (Entity e : ciudades) {
            City city = (City) e;
            System.out.printf("%-5d %-30s %-30s %s\n", city.ID, city.Name, city.CoutryName, city.UpdateDate);
        }
    }

    private static void buscarCiudadPorID() {
        System.out.print("Ingrese el ID de la ciudad: ");
        short id = scanner.nextShort();
        ArrayList<? extends Entity> resultado = cityModel.Get(id);
        if (resultado != null && !resultado.isEmpty()) {
            City city = (City) resultado.get(0);
            System.out.println("\nCiudad encontrada:");
            System.out.printf("ID: %d\nCiudad: %s\nPaís: %s\nÚltima Actualización: %s\n", 
                city.ID, city.Name, city.CoutryName, city.UpdateDate);
        } else {
            System.out.println("Ciudad no encontrada.");
        }
    }

    private static void buscarCiudadesPorNombre() {
        System.out.print("Ingrese el nombre de la ciudad a buscar: ");
        scanner.nextLine();
        String busqueda = scanner.nextLine();
        ArrayList<? extends Entity> resultado = cityModel.Get(busqueda);
        if (resultado != null && !resultado.isEmpty()) {
            System.out.println("\n========== RESULTADOS DE BÚSQUEDA ==========");
            System.out.printf("%-5s %-30s %-30s %s\n", "ID", "Ciudad", "País", "Última Actualización");
            System.out.println("-----------------------------------------------------------");
            for (Entity e : resultado) {
                City city = (City) e;
                System.out.printf("%-5d %-30s %-30s %s\n", city.ID, city.Name, city.CoutryName, city.UpdateDate);
            }
        } else {
            System.out.println("No se encontraron ciudades.");
        }
    }

    // MÉTODOS PARA PAÍSES
    private static void verTodosPaises() {
        ArrayList<? extends Entity> paises = coutryModel.Get();
        if (paises == null || paises.isEmpty()) {
            System.out.println("No hay países disponibles.");
            return;
        }
        System.out.println("\n========== LISTA DE PAÍSES ==========");
        System.out.printf("%-5s %-40s %s\n", "ID", "País", "Última Actualización");
        System.out.println("---------------------------------------------------");
        for (Entity e : paises) {
            Coutry pais = (Coutry) e;
            System.out.printf("%-5d %-40s %s\n", pais.ID, pais.Name, pais.UpdateDate);
        }
    }

    private static void buscarPaisPorID() {
        System.out.print("Ingrese el ID del país: ");
        short id = scanner.nextShort();
        ArrayList<? extends Entity> resultado = coutryModel.Get(id);
        if (resultado != null && !resultado.isEmpty()) {
            Coutry pais = (Coutry) resultado.get(0);
            System.out.println("\nPaís encontrado:");
            System.out.printf("ID: %d\nPaís: %s\nÚltima Actualización: %s\n", 
                pais.ID, pais.Name, pais.UpdateDate);
        } else {
            System.out.println("País no encontrado.");
        }
    }

    private static void buscarPaisesPorNombre() {
        System.out.print("Ingrese el nombre del país a buscar: ");
        scanner.nextLine();
        String busqueda = scanner.nextLine();
        ArrayList<? extends Entity> resultado = coutryModel.Get(busqueda);
        if (resultado != null && !resultado.isEmpty()) {
            System.out.println("\n========== RESULTADOS DE BÚSQUEDA ==========");
            System.out.printf("%-5s %-40s %s\n", "ID", "País", "Última Actualización");
            System.out.println("---------------------------------------------------");
            for (Entity e : resultado) {
                Coutry pais = (Coutry) e;
                System.out.printf("%-5d %-40s %s\n", pais.ID, pais.Name, pais.UpdateDate);
            }
        } else {
            System.out.println("No se encontraron países.");
        }
    }

    private static int obtenerOpcion() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine();
            return -1;
        }
    }

    private static void cerrarConexiones() {
        System.out.println("Cerrando conexiones...");
        actorModel.close();
        cityModel.close();
        coutryModel.close();
    }
}