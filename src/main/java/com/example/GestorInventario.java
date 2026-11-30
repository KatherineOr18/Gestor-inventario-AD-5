package com.example;
/**
 * Gestiona operaciones comerciales y de control de existencias del inventario,
 * incluyendo cálculo de precios con descuentos, validación de stock y generación de códigos de lote
 *
 * @author Katherine Ordoñez Pachecoc
 * @version 1.1
 */
public class GestorInventario {

    /**
     * Calcula el precio final de un producto aplicando un porcentaje de descuento
     * y un beneficio adicional del 5% si pertenece al programa de clientes frecuentes
     *
     * @param precioBase Precio original del producto antes de descuentos (debe ser mayor o igual a 0)
     * @param porcentajeDescuento Porcentaje de descuento a aplicar (rango válido de 0 a 100)
     * @param esClienteFrecuente Indica si el comprador recibe el 5% de descuento adicional sobre el subtotal
     * @return El monto final a pagar tras aplicar todos los descuentos correspondientes
     * @throws IllegalArgumentException Si el precio base es negativo o el descuento está fuera del rango permitido
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El porcentaje de descuento debe estar entre 0 y 100");
        }
        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }
        return total;
    }

    /**
     * Verifica si existe disponibilidad suficiente en almacén para cubrir un pedido
     * Se considera suficiente si el inventario actual es mayor o igual a la cantidad requerida
     *
     * @param stockActual Cantidad de unidades disponibles actualmente en inventario
     * @param cantidadSolicitada Número de unidades requeridas por el cliente (debe ser mayor a 0)
     * @return {@code true} si el stock cubre la solicitud y los parámetros son válidos; {@code false} en caso contrario
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }

     /**
     * Genera un identificador estandarizado de lote combinando la categoría en mayúsculas
     * y el número consecutivo separados por un guion
     *
     * @param categoria Nombre o clave de la categoría del producto (no debe ser nula ni estar en blanco)
     * @param numero Número identificador positivo del lote
     * @return Cadena con formato {@code CATEGORIA-NUMERO}, o {@code null} si la categoría es inválida o el número no es positivo
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (categoria == null || categoria.isBlank() || numero <= 0) {
            return null;
        }
        return categoria.trim().toUpperCase() + "-" + numero;
    }
}