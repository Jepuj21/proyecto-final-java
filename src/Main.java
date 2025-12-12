import com.cine.Model.*;
import com.cine.Data.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean salir = false;
        while (!salir) {
            System.out.println("\n=== GESTION DE CINE ===");
            System.out.println("1. Actores");
            System.out.println("2. Ciudades");
            System.out.println("3. Paises");
            System.out.println("4. Peliculas");
            System.out.println("5. Clientes");
            System.out.println("6. Alquileres");
            System.out.println("7. Tiendas");
            System.out.println("8. Inventario");
            System.out.println("9. Idiomas");
            System.out.println("10. Salir");
            System.out.print("Opcion: ");
            
            switch (sc.nextInt()) {
                case 1: menuActores(); break;
                case 2: menuCiudades(); break;
                case 3: menuPaises(); break;
                case 4: menuPeliculas(); break;
                case 5: menuClientes(); break;
                case 6: menuAlquileres(); break;
                case 7: menuTiendas(); break;
                case 8: menuInventario(); break;
                case 9: menuIdiomas(); break;
                case 10: salir = true; break;
            }
            sc.nextLine();
        }
        System.out.println("Hasta luego!");
        sc.close();
    }

    // ACTORES
    static void menuActores() {
        sc.nextLine();
        boolean back = false;
        while (!back) {
            System.out.println("\nACTORES\n1. Ver todos\n2. ID\n3. Nombre\n4. Atras");
            System.out.print("Opcion: ");
            int op = sc.nextInt();
            sc.nextLine();
            
            switch (op) {
                case 1: mostrarActores(); break;
                case 2: buscarActorID(); break;
                case 3: buscarActorNombre(); break;
                case 4: back = true; break;
            }
        }
    }

    static void mostrarActores() {
        ActorModel model = new ActorModel();
        ArrayList<Actor> actores = model.getAll();
        mostrarTablaActores(actores);
        model.close();
    }

    static void buscarActorID() {
        System.out.print("ID: ");
        ActorModel model = new ActorModel();
        mostrarTablaActores(model.getById(sc.nextShort()));
        model.close();
    }

    static void buscarActorNombre() {
        System.out.print("Nombre: ");
        ActorModel model = new ActorModel();
        mostrarTablaActores(model.getByName(sc.nextLine()));
        model.close();
    }

    static void mostrarTablaActores(ArrayList<Actor> actores) {
        if (!actores.isEmpty()) {
            System.out.println("\n" + "-".repeat(65));
            System.out.printf("%-6s %-20s %-20s%n", "ID", "NOMBRE", "APELLIDO");
            System.out.println("-".repeat(65));
            for (Actor a : actores) {
                System.out.printf("%-6d %-20s %-20s%n", a.ID, a.FirstName, a.LastName);
            }
            System.out.println("-".repeat(65));
        } else {
            System.out.println("Sin resultados");
        }
    }

    // CIUDADES
    static void menuCiudades() {
        sc.nextLine();
        boolean back = false;
        while (!back) {
            System.out.println("\nCIUDADES\n1. Ver todas\n2. ID\n3. Nombre\n4. Atras");
            System.out.print("Opcion: ");
            int op = sc.nextInt();
            sc.nextLine();
            
            switch (op) {
                case 1: mostrarCiudades(); break;
                case 2: buscarCiudadID(); break;
                case 3: buscarCiudadNombre(); break;
                case 4: back = true; break;
            }
        }
    }

    static void mostrarCiudades() {
        CityModel model = new CityModel();
        ArrayList<City> ciudades = model.getAll();
        mostrarTablaCiudades(ciudades);
        model.close();
    }

    static void buscarCiudadID() {
        System.out.print("ID: ");
        CityModel model = new CityModel();
        mostrarTablaCiudades(model.getById(sc.nextShort()));
        model.close();
    }

    static void buscarCiudadNombre() {
        System.out.print("Nombre: ");
        CityModel model = new CityModel();
        mostrarTablaCiudades(model.getByName(sc.nextLine()));
        model.close();
    }

    static void mostrarTablaCiudades(ArrayList<City> ciudades) {
        if (!ciudades.isEmpty()) {
            System.out.println("\n" + "-".repeat(65));
            System.out.printf("%-6s %-25s %-30s%n", "ID", "CIUDAD", "PAIS");
            System.out.println("-".repeat(65));
            for (City c : ciudades) {
                System.out.printf("%-6d %-25s %-30s%n", c.ID, c.Name, c.CountryName);
            }
            System.out.println("-".repeat(65));
        } else {
            System.out.println("Sin resultados");
        }
    }

    // PAISES
    static void menuPaises() {
        sc.nextLine();
        boolean back = false;
        while (!back) {
            System.out.println("\nPAISES\n1. Ver todos\n2. ID\n3. Nombre\n4. Atras");
            System.out.print("Opcion: ");
            int op = sc.nextInt();
            sc.nextLine();
            
            switch (op) {
                case 1: mostrarPaises(); break;
                case 2: buscarPaisID(); break;
                case 3: buscarPaisNombre(); break;
                case 4: back = true; break;
            }
        }
    }

    static void mostrarPaises() {
        CoutryModel model = new CoutryModel();
        ArrayList<Coutry> paises = model.getAll();
        mostrarTablaPaises(paises);
        model.close();
    }

    static void buscarPaisID() {
        System.out.print("ID: ");
        CoutryModel model = new CoutryModel();
        mostrarTablaPaises(model.getById(sc.nextShort()));
        model.close();
    }

    static void buscarPaisNombre() {
        System.out.print("Nombre: ");
        CoutryModel model = new CoutryModel();
        mostrarTablaPaises(model.getByName(sc.nextLine()));
        model.close();
    }

    static void mostrarTablaPaises(ArrayList<Coutry> paises) {
        if (!paises.isEmpty()) {
            System.out.println("\n" + "-".repeat(65));
            System.out.printf("%-6s %-55s%n", "ID", "PAIS");
            System.out.println("-".repeat(65));
            for (Coutry p : paises) {
                System.out.printf("%-6d %-55s%n", p.ID, p.Name);
            }
            System.out.println("-".repeat(65));
        } else {
            System.out.println("Sin resultados");
        }
    }

    // PELICULAS
    static void menuPeliculas() {
        sc.nextLine();
        boolean back = false;
        while (!back) {
            System.out.println("\nPELICULAS\n1. Ver todas\n2. ID\n3. Titulo\n4. Atras");
            System.out.print("Opcion: ");
            int op = sc.nextInt();
            sc.nextLine();
            
            switch (op) {
                case 1: mostrarPeliculas(); break;
                case 2: buscarPeliculaID(); break;
                case 3: buscarPeliculaTitulo(); break;
                case 4: back = true; break;
            }
        }
    }

    static void mostrarPeliculas() {
        FilmModel model = new FilmModel();
        ArrayList<Film> peliculas = model.getAll();
        mostrarTablaPeliculas(peliculas);
        model.close();
    }

    static void buscarPeliculaID() {
        System.out.print("ID: ");
        FilmModel model = new FilmModel();
        mostrarTablaPeliculas(model.getById(sc.nextShort()));
        model.close();
    }

    static void buscarPeliculaTitulo() {
        System.out.print("Titulo: ");
        FilmModel model = new FilmModel();
        mostrarTablaPeliculas(model.getByTitle(sc.nextLine()));
        model.close();
    }

    static void mostrarTablaPeliculas(ArrayList<Film> peliculas) {
        if (!peliculas.isEmpty()) {
            System.out.println("\n" + "-".repeat(90));
            System.out.printf("%-6s %-30s %-6s %-8s %-12s%n", "ID", "TITULO", "ANIO", "MINUTOS", "PRECIO");
            System.out.println("-".repeat(90));
            for (Film f : peliculas) {
                System.out.printf("%-6d %-30s %-6d %-8d $%-11.2f%n", f.ID, f.Title, f.ReleaseYear, f.Length, f.RentalRate);
            }
            System.out.println("-".repeat(90));
        } else {
            System.out.println("Sin resultados");
        }
    }

    // CLIENTES
    static void menuClientes() {
        sc.nextLine();
        boolean back = false;
        while (!back) {
            System.out.println("\nCLIENTES\n1. Ver todos\n2. ID\n3. Nombre\n4. Atras");
            System.out.print("Opcion: ");
            int op = sc.nextInt();
            sc.nextLine();
            
            switch (op) {
                case 1: mostrarClientes(); break;
                case 2: buscarClienteID(); break;
                case 3: buscarClienteNombre(); break;
                case 4: back = true; break;
            }
        }
    }

    static void mostrarClientes() {
        CustomerModel model = new CustomerModel();
        ArrayList<Customer> clientes = model.getAll();
        mostrarTablaClientes(clientes);
        model.close();
    }

    static void buscarClienteID() {
        System.out.print("ID: ");
        CustomerModel model = new CustomerModel();
        mostrarTablaClientes(model.getById(sc.nextInt()));
        model.close();
    }

    static void buscarClienteNombre() {
        System.out.print("Nombre: ");
        CustomerModel model = new CustomerModel();
        mostrarTablaClientes(model.getByName(sc.nextLine()));
        model.close();
    }

    static void mostrarTablaClientes(ArrayList<Customer> clientes) {
        if (!clientes.isEmpty()) {
            System.out.println("\n" + "-".repeat(80));
            System.out.printf("%-6s %-20s %-20s %-25s %-6s%n", "ID", "NOMBRE", "APELLIDO", "EMAIL", "ACTIVO");
            System.out.println("-".repeat(80));
            for (Customer c : clientes) {
                System.out.printf("%-6d %-20s %-20s %-25s %-6s%n", c.ID, c.FirstName, c.LastName, c.Email, c.Active ? "Si" : "No");
            }
            System.out.println("-".repeat(80));
        } else {
            System.out.println("Sin resultados");
        }
    }

    // ALQUILERES
    static void menuAlquileres() {
        sc.nextLine();
        boolean back = false;
        while (!back) {
            System.out.println("\nALQUILERES\n1. Ver todos\n2. ID\n3. Por fecha\n4. Atras");
            System.out.print("Opcion: ");
            int op = sc.nextInt();
            sc.nextLine();
            
            switch (op) {
                case 1: mostrarAlquileres(); break;
                case 2: buscarAlquilerID(); break;
                case 3: buscarAlquilerFecha(); break;
                case 4: back = true; break;
            }
        }
    }

    static void mostrarAlquileres() {
        RentalModel model = new RentalModel();
        ArrayList<Rental> alquileres = model.getAll();
        mostrarTablaAlquileres(alquileres);
        model.close();
    }

    static void buscarAlquilerID() {
        System.out.print("ID: ");
        RentalModel model = new RentalModel();
        mostrarTablaAlquileres(model.getById(sc.nextInt()));
        model.close();
    }

    static void buscarAlquilerFecha() {
        System.out.print("Fecha (YYYY-MM-DD): ");
        RentalModel model = new RentalModel();
        mostrarTablaAlquileres(model.getByDate(sc.nextLine()));
        model.close();
    }

    static void mostrarTablaAlquileres(ArrayList<Rental> alquileres) {
        if (!alquileres.isEmpty()) {
            System.out.println("\n" + "-".repeat(80));
            System.out.printf("%-8s %-12s %-10s %-12s %-8s%n", "ID", "CLIENTE", "INVENTARIO", "DEVOLUCION", "STAFF");
            System.out.println("-".repeat(80));
            for (Rental r : alquileres) {
                String retorno = r.ReturnDate != null ? r.ReturnDate.toString() : "PENDIENTE";
                System.out.printf("%-8d %-12d %-10d %-12s %-8d%n", r.ID, r.CustomerID, r.InventoryID, retorno, r.StaffID);
            }
            System.out.println("-".repeat(80));
        } else {
            System.out.println("Sin resultados");
        }
    }

    // TIENDAS
    static void menuTiendas() {
        sc.nextLine();
        boolean back = false;
        while (!back) {
            System.out.println("\nTIENDAS\n1. Ver todas\n2. ID\n3. Atras");
            System.out.print("Opcion: ");
            int op = sc.nextInt();
            sc.nextLine();
            
            switch (op) {
                case 1: mostrarTiendas(); break;
                case 2: buscarTiendaID(); break;
                case 3: back = true; break;
            }
        }
    }

    static void mostrarTiendas() {
        StoreModel model = new StoreModel();
        ArrayList<Store> tiendas = model.getAll();
        mostrarTablaTiendas(tiendas);
        model.close();
    }

    static void buscarTiendaID() {
        System.out.print("ID: ");
        StoreModel model = new StoreModel();
        mostrarTablaTiendas(model.getById(sc.nextByte()));
        model.close();
    }

    static void mostrarTablaTiendas(ArrayList<Store> tiendas) {
        if (!tiendas.isEmpty()) {
            System.out.println("\n" + "-".repeat(50));
            System.out.printf("%-6s %-20s %-20s%n", "ID", "GERENTE", "DIRECCION");
            System.out.println("-".repeat(50));
            for (Store s : tiendas) {
                System.out.printf("%-6d %-20d %-20d%n", s.ID, s.ManagerStaffID, s.AddressID);
            }
            System.out.println("-".repeat(50));
        } else {
            System.out.println("Sin resultados");
        }
    }

    // INVENTARIO
    static void menuInventario() {
        sc.nextLine();
        boolean back = false;
        while (!back) {
            System.out.println("\nINVENTARIO\n1. Ver todo\n2. ID\n3. Por pelicula\n4. Atras");
            System.out.print("Opcion: ");
            int op = sc.nextInt();
            sc.nextLine();
            
            switch (op) {
                case 1: mostrarInventario(); break;
                case 2: buscarInventarioID(); break;
                case 3: buscarInventarioPelicula(); break;
                case 4: back = true; break;
            }
        }
    }

    static void mostrarInventario() {
        InventoryModel model = new InventoryModel();
        ArrayList<Inventory> inventario = model.getAll();
        mostrarTablaInventario(inventario);
        model.close();
    }

    static void buscarInventarioID() {
        System.out.print("ID: ");
        InventoryModel model = new InventoryModel();
        mostrarTablaInventario(model.getById(sc.nextInt()));
        model.close();
    }

    static void buscarInventarioPelicula() {
        System.out.print("ID Pelicula: ");
        InventoryModel model = new InventoryModel();
        mostrarTablaInventario(model.getByFilmId(sc.nextShort()));
        model.close();
    }

    static void mostrarTablaInventario(ArrayList<Inventory> inventario) {
        if (!inventario.isEmpty()) {
            System.out.println("\n" + "-".repeat(50));
            System.out.printf("%-8s %-10s %-10s%n", "ID", "PELICULA", "TIENDA");
            System.out.println("-".repeat(50));
            for (Inventory i : inventario) {
                System.out.printf("%-8d %-10d %-10d%n", i.ID, i.FilmID, i.StoreID);
            }
            System.out.println("-".repeat(50));
        } else {
            System.out.println("Sin resultados");
        }
    }

    // IDIOMAS
    static void menuIdiomas() {
        sc.nextLine();
        boolean back = false;
        while (!back) {
            System.out.println("\nIDIONAS\n1. Ver todos\n2. ID\n3. Nombre\n4. Atras");
            System.out.print("Opcion: ");
            int op = sc.nextInt();
            sc.nextLine();
            
            switch (op) {
                case 1: mostrarIdiomas(); break;
                case 2: buscarIdiomaID(); break;
                case 3: buscarIdiomaNombre(); break;
                case 4: back = true; break;
            }
        }
    }

    static void mostrarIdiomas() {
        LanguageModel model = new LanguageModel();
        ArrayList<Language> idiomas = model.getAll();
        mostrarTablaIdiomas(idiomas);
        model.close();
    }

    static void buscarIdiomaID() {
        System.out.print("ID: ");
        LanguageModel model = new LanguageModel();
        mostrarTablaIdiomas(model.getById(sc.nextByte()));
        model.close();
    }

    static void buscarIdiomaNombre() {
        System.out.print("Nombre: ");
        LanguageModel model = new LanguageModel();
        mostrarTablaIdiomas(model.getByName(sc.nextLine()));
        model.close();
    }

    static void mostrarTablaIdiomas(ArrayList<Language> idiomas) {
        if (!idiomas.isEmpty()) {
            System.out.println("\n" + "-".repeat(40));
            System.out.printf("%-6s %-30s%n", "ID", "IDIOMA");
            System.out.println("-".repeat(40));
            for (Language l : idiomas) {
                System.out.printf("%-6d %-30s%n", l.ID, l.Name);
            }
            System.out.println("-".repeat(40));
        } else {
            System.out.println("Sin resultados");
        }
    }
}

