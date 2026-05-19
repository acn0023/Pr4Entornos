/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.antoniojesus.pr4entornos;

import java.util.ArrayList;

/**
 *
 * @author Antonio
 */
import java.util.ArrayList;

public class Cajero {
    private String nombreCajero;
    private int contadorTickets;
    private double totalFacturadoDia;
    private ArrayList<Producto> listaProductos;

    
    private static final double PORCENTAJE_IVA = 0.21;

    public Cajero(String nombreCajero) {
        this.nombreCajero = nombreCajero;
        this.contadorTickets = 0;
        this.totalFacturadoDia = 0;
        this.listaProductos = new ArrayList<>();
    }

    
    public void anadirProducto(Producto producto) {
        listaProductos.add(producto);
    }

   
    public void eliminarProducto(Producto producto) {
        listaProductos.remove(producto);
    }

    public void cobrar() {
        double subtotal = calcularSubtotal();
        double iva = subtotal * PORCENTAJE_IVA;
        double totalTicket = subtotal + iva;

        imprimirTicket(subtotal, iva, totalTicket);

        contadorTickets = contadorTickets + 1;
        totalFacturadoDia = totalFacturadoDia + totalTicket;
        listaProductos.clear();
    }

    private double calcularSubtotal() {
        double subtotal = 0;
        for (Producto producto : listaProductos) {
            subtotal = subtotal + producto.calcularImporte();
        }
        return subtotal;
    }

    private void imprimirTicket(double subtotal, double iva, double totalTicket) {
        System.out.println("===== TICKET =====");
        System.out.println("Cajero: " + nombreCajero);
        for (Producto producto : listaProductos) {
            System.out.println(producto.getNombre() + " x" + producto.getCantidad()
                    + " = " + String.format("%.2f", producto.calcularImporte()) + " EUR");
        }
        System.out.println("------------------");
        System.out.println("Subtotal: " + String.format("%.2f", subtotal) + " EUR");
        System.out.println("IVA (21%): " + String.format("%.2f", iva) + " EUR");
        System.out.println("TOTAL: " + String.format("%.2f", totalTicket) + " EUR");
        System.out.println("==================");
    }

    private double calcularIvaRecaudado(double total) {
        return total - (total / (1 + PORCENTAJE_IVA));
    }

    public void cierreCaja() {
        double ivaRecaudado = calcularIvaRecaudado(totalFacturadoDia);
        
        System.out.println("===== CIERRE DE CAJA =====");
        System.out.println("Cajero: " + nombreCajero);
        System.out.println("--------------------------");
        System.out.println("Tickets emitidos: " + contadorTickets);
        System.out.println("Total facturado: " + String.format("%.2f", totalFacturadoDia) + " EUR");
        System.out.println("IVA recaudado: " + String.format("%.2f", ivaRecaudado) + " EUR");
        System.out.println("==========================");
    }

    public boolean ticketVacio() {
        return listaProductos.isEmpty();
    }

    public int getTicketsEmitidos() {
        return contadorTickets;
    }

    public double getTotalDia() {
        return totalFacturadoDia;
    }
}


