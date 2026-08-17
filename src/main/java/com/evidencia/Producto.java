package com.evidencia;

/**
 * Clase Producto.
 *
 * Representa un producto de la tienda
 * en línea Beauty Store.
 */
public class Producto {

    // Identificador del producto.
    private int id;

    // Nombre del producto.
    private String nombre;

    // Precio del producto.
    private double precio;

    // Cantidad disponible del producto.
    private int stock;


    /**
     * Constructor vacío.
     *
     * Permite crear un producto sin
     * enviar datos inicialmente.
     */
    public Producto() {
    }


    /**
     * Constructor con todos los datos.
     *
     * @param id identificador del producto
     * @param nombre nombre del producto
     * @param precio precio del producto
     * @param stock cantidad disponible
     */
    public Producto(int id, String nombre, double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }


    /**
     * Obtener el identificador.
     */
    public int getId() {
        return id;
    }


    /**
     * Modificar el identificador.
     */
    public void setId(int id) {
        this.id = id;
    }


    /**
     * Obtener el nombre.
     */
    public String getNombre() {
        return nombre;
    }


    /**
     * Modificar el nombre.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    /**
     * Obtener el precio.
     */
    public double getPrecio() {
        return precio;
    }


    /**
     * Modificar el precio.
     */
    public void setPrecio(double precio) {
        this.precio = precio;
    }


    /**
     * Obtener el stock.
     */
    public int getStock() {
        return stock;
    }


    /**
     * Modificar el stock.
     */
    public void setStock(int stock) {
        this.stock = stock;
    }
}