package app;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import model.Inventario;

import java.util.List;

public class ListadoApellido {
	
	public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("miUnidadPersistencia");
        EntityManager em = emf.createEntityManager();

        try {
            String jpql = "SELECT i FROM Inventario i";
            TypedQuery<Inventario> query = em.createQuery(jpql, Inventario.class);
            List<Inventario> inventarios = query.getResultList();

            System.out.println("Listado de inventarios:");
            System.out.println("Nro_Inventario | Fecha       | Producto       | Categoria | Costo_Ingreso");
            System.out.println("-----------------------------------------------------------------------");

            for (Inventario i : inventarios) {
                // Acceder a los datos relacionados:
                String nombreProductos = i.getProductos().getNom_prod();
                int nroCategoria = i.getProductos().getCategoria().getId_cate();
                System.out.printf("%14d | %10s | %-13s | %8d | %12.2f\n",
                        i.getNro_inventario(),
                        i.getFecha(),
                        nombreProductos,
                        nroCategoria,
                        i.getCosto_ingreso());
            }

        } catch (Exception e) {
            System.err.println("Error al obtener inventarios: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}
