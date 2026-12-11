package mx.com.cuh.extensiones.base;

import mx.com.cuh.extensiones.capacidades.ExportadorDocumentoImpl;
import mx.com.cuh.extensiones.capacidades.ExtensionExportable;

/**
 * Tipo de documento que solo expone ExtensionExportable y NO registra
 * ExtensionImprimible (por ejemplo, un borrador de trabajo no apto para impresion oficial).
 */
public class BorradorNotasTecnicas extends DocumentoBase {

    public BorradorNotasTecnicas(String codigo, String titulo, String contenido) {
        super(codigo, titulo, contenido);
        registrarExtension(ExtensionExportable.class, new ExportadorDocumentoImpl(this));
    }
}
