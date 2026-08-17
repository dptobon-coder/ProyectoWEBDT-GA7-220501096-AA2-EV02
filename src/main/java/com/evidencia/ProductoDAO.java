package com.evidencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductoDAO {

    public static boolean guardar(Producto producto) {

        String sql = "INSERT INTO productos (id, nombre, precio, stock) VALUES (?, ?, ?, ?)";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, producto.getId());
            sentencia.setString(2, producto.getNombre());
            sentencia.setDouble(3, producto.getPrecio());
            sentencia.setInt(4, producto.getStock());

            sentencia.executeUpdate();

            System.out.println("Producto guardado correctamente en MySQL.");

            return true;

        } catch (SQLException e) {

            System.out.println("Error al guardar el producto: " + e.getMessage());

            return false;
        }
    }

    // NUEVO MÉTODO: consultar productos
    public static void listar() {

        String sql = "SELECT id, nombre, precio, stock FROM productos";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            System.out.println("===== PRODUCTOS REGISTRADOS =====");

            while (resultado.next()) {

                System.out.println(
                        "ID: " + resultado.getInt("id")
                                + " | Nombre: " + resultado.getString("nombre")
                                + " | Precio: " + resultado.getDouble("precio")
                                + " | Stock: " + resultado.getInt("stock")
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al consultar productos: " + e.getMessage()
            );
        }
    }public static boolean actualizar(Producto producto) {

        String sql = "UPDATE productos SET nombre = ?, precio = ?, stock = ? WHERE id = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, producto.getNombre());
            sentencia.setDouble(2, producto.getPrecio());
            sentencia.setInt(3, producto.getStock());
            sentencia.setInt(4, producto.getId());

            int filasActualizadas = sentencia.executeUpdate();

            if (filasActualizadas > 0) {
                System.out.println("Producto actualizado correctamente en MySQL.");
                return true;
            } else {
                System.out.println("No se encontró el producto con ese ID.");
                return false;
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al actualizar el producto: " + e.getMessage()
            );

            return false;
        }
    }public static boolean eliminar(int id) {

        String sql = "DELETE FROM productos WHERE id = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, id);

            int filasEliminadas = sentencia.executeUpdate();

            if (filasEliminadas > 0) {
                System.out.println("Producto eliminado correctamente de MySQL.");
                return true;
            } else {
                System.out.println("No se encontró el producto con ese ID.");
                return false;
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al eliminar el producto: " + e.getMessage()
            );

            return false;
        }
    }
}