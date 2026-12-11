package mx.com.cuh.extensiones.capacidades;

import mx.com.cuh.extensiones.base.DocumentoBase;

/**
 * Implementacion concreta de la extension Imprimible.
 */
public class ImpresoraDocumentoImpl implements ExtensionImprimible {
    private final DocumentoBase documento;
    private final String colaImpresion;

    public ImpresoraDocumentoImpl(DocumentoBase documento, String colaImpresion) {
        this.documento = documento;
        this.colaImpresion = colaImpresion;
    }

    @Override
    public void imprimir(int copias) {
        System.out.println("  [Cola: " + colaImpresion + "] Imprimiendo " + copias
                + " copia(s) de \"" + documento.getTitulo() + "\" (" + documento.getCodigo() + ")...");
        System.out.println("  [Contenido impreso] " + documento.getContenido());
    }

    @Override
    public String getNombreExtension() {
        return "EXTENSION_IMPRIMIBLE";
    }
}
