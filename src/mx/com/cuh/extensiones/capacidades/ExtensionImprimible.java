package mx.com.cuh.extensiones.capacidades;

/**
 * Extension opcional que aporta capacidad de impresion fisica o en cola de impresion.
 */
public interface ExtensionImprimible extends ExtensionDocumento {
    void imprimir(int copias);
}
