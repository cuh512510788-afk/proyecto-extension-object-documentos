package mx.com.cuh.extensiones.capacidades;

/**
 * Extension opcional que aporta capacidad de exportacion a un formato estructurado.
 */
public interface ExtensionExportable extends ExtensionDocumento {
    String exportar(String formato);
}
