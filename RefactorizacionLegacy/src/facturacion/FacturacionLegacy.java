package facturacion;

/**
 * Clase Legacy del sistema de facturación. ADVERTENCIA: Código con alta deuda
 * técnica. No modificar la firma del método.
 */
public class FacturacionLegacy {

    float DESCUENTO_VIP = 0.25f;
    float DESCUENTO_ESTANDAR = 0.05f;
    float DESCUENTO_MEDIO = 0.15f;
        /**
         * 
         * @param importeBase Monto total inicial sobre cual se aplicaran los calculos y descuent
         * @param tipoCliente Identificador numérico del tipo de cliente (1 para clientes prioritarios/VIP, 2 para clientes estándar, u otro para clientes normales).
         * @param esSocioVip ⁠ Valor booleano que indica si el cliente cuenta con la suscripción o estado VIP activo para recibir un descuento superior.
         * @return ⁠ El importe final calculado tras aplicar las cláusulas de guarda y las deducciones correspondientes, o 0 si el importe base no es válido
         */
    // Método a refactorizar
    public double calcularTotal(double importeBase, int tipoCliente, boolean esSocioVip) {
        if (importeBase == 0) {
            return 0;
        }
        if (tipoCliente == 1) {
            if (esSocioVip) {
                return importeBase - (importeBase * DESCUENTO_VIP);
            }
        
        return importeBase - (importeBase * DESCUENTO_MEDIO);
    }
        if (tipoCliente == 2) {
            return importeBase - (importeBase * DESCUENTO_ESTANDAR);

        }
        return importeBase;
    }
}
