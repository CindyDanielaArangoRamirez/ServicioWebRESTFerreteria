package com.mycompany.ferreteriabackend;

import com.mycompany.dao.ProductoDAO;
import com.mycompany.model.Producto;
import java.util.List;

public class FerreteriaBackend {

    public static void main(String[] args) {
        ProductoDAO dao = new ProductoDAO();

        System.out.println("--- INICIANDO PRUEBAS CRUD HIBERNATE ---");

        // 1. PROBAR CREATE
        Producto p1 = new Producto();
        p1.setNombre("Alicate de Presión");
        p1.setDescripcion("Alicate profesional 10 pulgadas");
        p1.setPrecioVenta(45000);
        p1.setStock(5);
        dao.guardar(p1);

        // 2. PROBAR READ (LISTAR)
        List<Producto> lista = dao.listar();
        System.out.println("Total de productos en BD: " + lista.size());

        // 3. PROBAR UPDATE (EDITAR)
        if (!lista.isEmpty()) {
            Producto pEditar = lista.get(0);
            pEditar.setStock(100); // Cambiamos el stock a 100
            dao.actualizar(pEditar);
        }

        System.out.println("--- PRUEBAS FINALIZADAS CON ÉXITO ---");
        
        HibernateUtil.shutdown();
    }
}