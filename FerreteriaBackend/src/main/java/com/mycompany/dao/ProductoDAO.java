package com.mycompany.dao;

import com.mycompany.model.Producto;
import com.mycompany.ferreteriabackend.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

/**
 * Clase ProductoDAO: Gestiona las operaciones CRUD en la base de datos
 * utilizando el framework Hibernate para la entidad Producto.
 * @author Cindy Arango
 */
public class ProductoDAO {

    /**
     * CREATE: Guarda un nuevo producto en la base de datos.
     */
    public void guardar(Producto p) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.save(p);
            tx.commit();
            System.out.println("DEBUG: Producto guardado correctamente.");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    /**
     * READ: Obtiene la lista completa de productos.
     */
    public List<Producto> listar() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from Producto", Producto.class).list();
        } finally {
            session.close();
        }
    }

    /**
     * UPDATE: Actualiza la información de un producto existente.
     */
    public void actualizar(Producto p) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.update(p);
            tx.commit();
            System.out.println("DEBUG: Producto actualizado correctamente.");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    /**
     * DELETE: Elimina un producto por su ID.
     */
    public void eliminar(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            Producto p = session.get(Producto.class, id);
            if (p != null) {
                session.delete(p);
                tx.commit();
                System.out.println("DEBUG: Producto eliminado correctamente.");
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}