package com.evidencia;

public class PruebaConexion {

    public static void main(String[] args) {

        int id = 1;

        boolean eliminado = ProductoDAO.eliminar(id);

        if (eliminado) {
            System.out.println("PRUEBA DELETE: producto eliminado correctamente.");
        } else {
            System.out.println("PRUEBA DELETE: no se pudo eliminar.");
        }
    }
}