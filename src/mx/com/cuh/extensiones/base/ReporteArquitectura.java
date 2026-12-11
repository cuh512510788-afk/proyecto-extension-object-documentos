package mx.com.cuh.extensiones.base;

import mx.com.cuh.extensiones.capacidades.ExportadorDocumentoImpl;
import mx.com.cuh.extensiones.capacidades.ExtensionExportable;
import mx.com.cuh.extensiones.capacidades.ExtensionImprimible;
import mx.com.cuh.extensiones.capacidades.ImpresoraDocumentoImpl;

/**
 * Tipo de documento que expone tanto ExtensionExportable como ExtensionImprimible.
 */
public class ReporteArquitectura extends DocumentoBase {

    public ReporteArquitectura(String codigo, String titulo, String contenido) {
        super(codigo, titulo, contenido);
        registrarExtension(ExtensionExportable.class, new ExportadorDocumentoImpl(this));
        registrarExtension(ExtensionImprimible.class, new ImpresoraDocumentoImpl(this, "IMPRESORA-ARQUITECTURA-01"));
    }
}
