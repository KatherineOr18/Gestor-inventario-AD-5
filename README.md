# Gestor de Inventario

Módulo en Java para el cálculo de precios finales, validación de disponibilidad de stock y generación de códigos de lote.

## Cambios realizados en esta versión
- **Corrección de defectos:**
  - Validación de rango válido `` para el porcentaje de descuento en `calcularPrecioFinal`.
  - Corrección de condición límite en `hayStockSuficiente` para aceptar solicitudes iguales al stock disponible (`>=`).
  - Validación de números positivos en `generarCodigoLote` para evitar identificadores inválidos.
- **Pruebas unitarias:** Implementación de suite de pruebas con JUnit 5 (`GestorInventarioTest`) cubriendo casos normales, límites y excepciones.
- **Documentación:** Incorporación de comentarios Javadoc en clase y métodos, y generación de documentación HTML en la carpeta `/docs`.
-