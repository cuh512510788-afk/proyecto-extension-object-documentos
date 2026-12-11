package mx.com.cuh.extensiones.cliente;

import java.util.Optional;
import mx.com.cuh.extensiones.base.DocumentoBase;
import mx.com.cuh.extensiones.capacidades.ExtensionExportable;
import mx.com.cuh.extensiones.capacidades.ExtensionImprimible;

/**
 * Cliente que consulta extensiones opcionales mediante obtenerExtension(...)
 * y maneja explicitamente cuando una extension no esta presente.
 */
public class ProcesadorDocumentos {

    public void procesar(DocumentoBase documento, String formatoExportacion, int copias) {
        System.out.println("=================================================================");
        System.out.println("[Procesador] " + documento.obtenerInformacionPrincipal());

        // 1. Uso de extension disponible (ExtensionExportable)
        Optional<ExtensionExportable> exportableOpt = documento.obtenerExtension(ExtensionExportable.class);
        if (exportableOpt.isPresent()) {
            String salida = exportableOpt.get().exportar(formatoExportacion);
            System.out.println("  -> ExtensionExportable disponible: " + salida);
        } else {
            System.out.println("  -> ExtensionExportable NO disponible para " + documento.getCodigo() + ".");
        }

        // 2. Manejo explicito cuando la extension no esta presente (ExtensionImprimible)
        Optional<ExtensionImprimible> imprimibleOpt = documento.obtenerExtension(ExtensionImprimible.class);
        if (imprimibleOpt.isPresent()) {
            imprimibleOpt.get().imprimir(copias);
        } else {
            System.out.println("  -> Aviso controlado: el documento " + documento.getCodigo()
                    + " no soporta ExtensionImprimible (se omite la impresion sin error).");
        }
        System.out.println();
    }
}
