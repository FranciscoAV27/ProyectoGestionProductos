/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.miniproyecto;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author franc
 */
public class GestionProductosApp {
    List<Producto> inventario;
    Runnable mostrarCatalogo;
    Runnable calcularEstadisticas;
    Runnable aplicarDescuento;
    
    public GestionProductosApp() {
        this.inventario = new ArrayList<>();
        inicializarRunnables();
    }
    
    public void inicializarInventario() {
        inventario.add(new Producto("Laptop", "Electrónica", 1200.0, 10, true));
        inventario.add(new Producto("Smartphone", "Electrónica", 800.0, 15, true));
        inventario.add(new Producto("Camiseta", "Ropa", 25.0, 50, true));
        inventario.add(new Producto("Zapatos", "Ropa", 80.0, 20, true));
        inventario.add(new Producto("Libro", "Educación", 15.0, 100, true));
        inventario.add(new Producto("Tablet", "Electrónica", 300.0, 5, false));
        inventario.add(new Producto("Auriculares", "Electrónica", 50.0, 30, true));
    }
    
    // Función de orden superior
    public void ejecutarOperacion(String titulo, Runnable operacion) {
        System.out.println("\n" + titulo + "\n");
        operacion.run();
    }
    
    private void inicializarRunnables() {
        // 1. Runnable para mostrar catálogo
        this.mostrarCatalogo = () -> {
            System.out.println("Catálogo de productos:");
            inventario.forEach(producto -> System.out.println("  - " + producto));
        };

        // 2. Runnable para calcular estadísticas
        this.calcularEstadisticas = () -> {
            // Precio promedio de productos disponibles
            double precioPromedio = inventario.stream()
                    .filter(Producto::isDisponible)
                    .mapToDouble(Producto::getPrecio)
                    .average()
                    .orElse(0.0);
            
            // Total de productos en stock
            int totalStock = inventario.stream()
                    .mapToInt(Producto::getStock)
                    .sum();
            
            // Producto más caro
            Optional<Producto> productoMasCaro = inventario.stream()
                    .max(Comparator.comparingDouble(Producto::getPrecio));
            
            // Producto más barato
            Optional<Producto> productoMasBarato = inventario.stream()
                    .min(Comparator.comparingDouble(Producto::getPrecio));

            System.out.printf("Precio promedio de productos disponibles: $%.2f%n", precioPromedio);
            System.out.println("Total de productos en stock: " + totalStock);
            System.out.println("Producto más caro: " + 
                    productoMasCaro.map(p -> p.getNombre() + " - $" + p.getPrecio()).orElse("No disponible"));
            System.out.println("Producto más barato: " + 
                    productoMasBarato.map(p -> p.getNombre() + " - $" + p.getPrecio()).orElse("No disponible"));
        };

        // 3. Runnable para aplicar descuento
        this.aplicarDescuento = () -> {
            String categoriaDescuento = "Electrónica";
            double porcentajeDescuento = 0.10; // 10%
            
            System.out.println("Aplicando 10% de descuento a productos de la categoría: " + categoriaDescuento);
            System.out.println("Productos antes del descuento:");
            inventario.stream()
                    .filter(p -> p.getCategoria().equals(categoriaDescuento))
                    .forEach(p -> System.out.println("  - " + p.getNombre() + ": $" + p.getPrecio()));
            
            // Aplicar descuento
            inventario.stream()
                    .filter(p -> p.getCategoria().equals(categoriaDescuento))
                    .forEach(p -> {
                        double nuevoPrecio = p.getPrecio() * (1 - porcentajeDescuento);
                        p.setPrecio(Math.round(nuevoPrecio * 100.0) / 100.0);
                    });
            
            System.out.println("Productos después del descuento:");
            inventario.stream()
                    .filter(p -> p.getCategoria().equals(categoriaDescuento))
                    .forEach(p -> System.out.println("  - " + p.getNombre() + ": $" + p.getPrecio()));
        };
    }

    public static void main(String[] args) {
        GestionProductosApp app = new GestionProductosApp();
        
        app.inicializarInventario();
        
        // Ejecución de todas las operaciones
        app.ejecutarOperacion("MOSTRAR CATÁLOGO COMPLETO", app.mostrarCatalogo);
        app.ejecutarOperacion("CÁLCULO DE ESTADÍSTICAS", app.calcularEstadisticas);
        app.ejecutarOperacion("APLICAR DESCUENTO A ELECTRÓNICA", app.aplicarDescuento);
        
        // Mostrar ctalogo con el descuento aplicado
        app.ejecutarOperacion("CATÁLOGO FINAL ACTUALIZADO", app.mostrarCatalogo);
    }
}
