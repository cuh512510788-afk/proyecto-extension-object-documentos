package mx.com.cuh.extensiones.capacidades;

import mx.com.cuh.extensiones.base.DocumentoBase;

/**
 * Implementacion concreta de la extension Exportable.
 */
public class ExportadorDocumentoImpl implements ExtensionExportable {
    private final DocumentoBase documento;

    public ExportadorDocumentoImpl(DocumentoBase documento) {
        this.documento = documento;
    }

    @Override
    public String exportar(String formato) {
        return "[EXPORTADO en " + formato.toUpperCase() + "] "
                + documento.getCodigo() + " - " + documento.getTitulo()
                + " | Cuerpo: " + documento.getContenido();
    }

    @Override
    public String getNombreExtension() {
        return "EXTENSION_EXPORTABLE";
    }
}
