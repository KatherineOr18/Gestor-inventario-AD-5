package com.example;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GestorInventarioTest {

    private GestorInventario gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorInventario();
    }

    // --- Pruebas para calcularPrecioFinal ---

    @Test
    void calcularPrecioFinal_CasoNormalYClienteFrecuente_CalculaCorrectamente() {
        // Arrange
        double precioBase = 100.0;
        double descuento = 10.0;
        boolean esFrecuente = true;
        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, descuento, esFrecuente);
        // Assert (100 - 10% = 90; 90 - 5% = 85.5)
        assertEquals(85.5, resultado, 0.001);
    }

    @Test
    void calcularPrecioFinal_DescuentosLimiteCeroYCien_RetornaValoresEsperados() {
        // Arrange & Act
        double sinDescuento = gestor.calcularPrecioFinal(200.0, 0.0, false);
        double descuentoTotal = gestor.calcularPrecioFinal(200.0, 100.0, true);

        // Assert
        assertEquals(200.0, sinDescuento, 0.001);
        assertEquals(0.0, descuentoTotal, 0.001);
    }

    @Test
    void calcularPrecioFinal_ParametrosInvalidos_LanzaExcepcion() {
        // Arrange, Act & Assert
        assertThrows(IllegalArgumentException.class, () -> 
            gestor.calcularPrecioFinal(-50.0, 10.0, false)
        );
        assertThrows(IllegalArgumentException.class, () -> 
            gestor.calcularPrecioFinal(100.0, -5.0, false)
        );
        assertThrows(IllegalArgumentException.class, () -> 
            gestor.calcularPrecioFinal(100.0, 105.0, false)
        );
    }

    // --- Pruebas para hayStockSuficiente ---

    @Test
    void hayStockSuficiente_StockMayorOIgual_RetornaTrue() {
        // Arrange & Act
        boolean stockMayor = gestor.hayStockSuficiente(10, 5);
        boolean stockExacto = gestor.hayStockSuficiente(10, 10);

        // Assert
        assertTrue(stockMayor);
        assertTrue(stockExacto);
    }

    @Test
    void hayStockSuficiente_StockInsuficienteOInvalido_RetornaFalse() {
        // Arrange & Act
        boolean stockMenor = gestor.hayStockSuficiente(5, 10);
        boolean stockNegativo = gestor.hayStockSuficiente(-1, 5);
        boolean solicitudCero = gestor.hayStockSuficiente(10, 0);

        // Assert
        assertFalse(stockMenor);
        assertFalse(stockNegativo);
        assertFalse(solicitudCero);
    }

    // --- Pruebas para generarCodigoLote ---

    @Test
    void generarCodigoLote_DatosValidos_FormateaCorrectamente() {
        // Arrange
        String categoria = "  elec ";
        int numero = 42;

        // Act
        String codigo = gestor.generarCodigoLote(categoria, numero);

        // Assert
        assertEquals("ELEC-42", codigo);
    }

    @Test
    void generarCodigoLote_DatosInvalidos_RetornaNull() {
        // Arrange, Act & Assert
        assertNull(gestor.generarCodigoLote(null, 10));
        assertNull(gestor.generarCodigoLote("   ", 10));
        assertNull(gestor.generarCodigoLote("ROPA", 0));
        assertNull(gestor.generarCodigoLote("ROPA", -3));
    }
}