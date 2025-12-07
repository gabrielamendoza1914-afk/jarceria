/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jarceria;


public class Producto {
    private String codigo;
    private String nombre;
    private String marca;
    private String descripcion;
    private double precio;
    private double costoVenta;
    private int unidades;
    private boolean estado; // true = activo, false = descontinuado

    public Producto(String codigo, String nombre, String marca, String descripcion,
                    double precio, double costoVenta, int unidades, boolean estado) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.marca = marca;
        this.descripcion = descripcion;
        this.precio = precio;
        this.costoVenta = costoVenta;
        this.unidades = unidades;
        this.estado = estado;
    }

    // Getters
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getMarca() { return marca; }
    public String getDescripcion() { return descripcion; }
    public double getPrecio() { return precio; }
    public double getCostoVenta() { return costoVenta; }
    public int getUnidades() { return unidades; }

    // boolean getter: es buena práctica usar isX para boolean
    public boolean isEstado() { return estado; }
    // y también proporcionar getEstado por si lo usas en el código
    public boolean getEstado() { return estado; }

    public void setEstado(boolean estado) { this.estado = estado; }
    // (puedes agregar setters si necesitas editar)
}

