package app;

import java.util.Scanner;
import jakarta.persistence.*; // ✅ Import actualizado

import model.Categoria;
import model.Inventario;
import model.Productos;

public class RegistroApellido {

    private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("miUnidadPersistencia");
    private static EntityManager em = emf.createEntityManager();

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("=== Registro o actualización de inventario ===");

            System.out.print("Ingrese el ID del producto: ");
            int idProducto = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            Productos producto = em.find(Productos.class, idProducto);

            if (producto == null) {
                System.out.println("Producto no encontrado con ID: " + idProducto);
                return;
            }

            System.out.print("Ingrese costo de ingreso: ");
            double costoIngreso = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Ingrese motivo de ingreso: ");
            String motivoIngreso = scanner.nextLine();

            em.getTransaction().begin();

            Inventario inventario = new Inventario();
            inventario.setProductos(producto);
            inventario.setCosto_ingreso(costoIngreso);
            inventario.setMotivo_ingreso(motivoIngreso);
            // La fecha se asigna automáticamente en el constructor de Inventario

            em.persist(inventario);

            em.getTransaction().commit();

            System.out.println("Inventario registrado con éxito. Número de inventario: " + inventario.getNro_inventario());

        } catch (Exception e) {
            if (em.getTransaction().isActive())
                em.getTransaction().rollback();

            System.out.println("Error al registrar inventario: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
            em.close();
            emf.close();
        }

    }

}

