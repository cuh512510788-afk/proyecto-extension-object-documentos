package mx.com.cuh.extensiones;

import mx.com.cuh.extensiones.base.BorradorNotasTecnicas;
import mx.com.cuh.extensiones.base.DocumentoBase;
import mx.com.cuh.extensiones.base.ReporteArquitectura;
import mx.com.cuh.extensiones.cliente.ProcesadorDocumentos;

public class Main {
    public static void main(String[] args) {
        System.out.println("=================================================================");
        System.out.println("   DEMOSTRACION PATRON EXTENSION OBJECT - CAPACIDADES EN DOCUMENTOS ");
        System.out.println("=================================================================\n");

        ProcesadorDocumentos procesador = new ProcesadorDocumentos();

        DocumentoBase reporteOficial = new ReporteArquitectura(
            "DOC-ARQ-01",
            "Especificacion de Patrones Estructurales",
            "Resumen de diseno y criterios de calidad del sistema."
        );

        DocumentoBase borradorTrabajo = new BorradorNotasTecnicas(
            "BOR-NOT-04",
            "Notas preliminares de diseno",
            "Pendiente de revision por el equipo de arquitectura."
        );

        // 1. Documento con ExtensionExportable y ExtensionImprimible disponibles
        procesador.procesar(reporteOficial, "PDF", 2);

        // 2. Documento con ExtensionExportable disponible pero sin ExtensionImprimible
        procesador.procesar(borradorTrabajo, "MARKDOWN", 1);
    }
}
