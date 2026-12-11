# Documentación del Flujo Agéntico de Desarrollo

## 1. Objetivo
Diseñar, implementar, modelar y documentar en Java un sistema de documentos con capacidades opcionales (`ExtensionExportable` e `ExtensionImprimible`) aplicando el patrón **Extension Object**, cumpliendo con los criterios de aceptación y entregables en español.

## 2. Entradas
* Caso de uso: documentos con capacidades opcionales de exportación e impresión mediante objetos de extensión separados sin inflar la clase base.
* Criterios de aceptación: contrato base con registro/consulta tipada de extensiones, encapsulación independiente de cada capacidad, demostración de extensión disponible y manejo explícito cuando falta una extensión, y explicación en `README.md` sobre cómo agregar extensiones y la diferencia frente a `Decorator`.
* Restricciones de formato: código Java en español, diagramas UML exclusivamente en `.svg` dentro de `docs/uml/`, infografía en `.pdf` y documentación del flujo agéntico.

## 3. Pasos del Flujo de Trabajo
1. **Diseño del modelo extensible:** Definición de `ObjetoExtensible`, `DocumentoBase`, `ExtensionDocumento`, `ExtensionExportable` y `ExtensionImprimible`.
2. **Implementación en Java:** Codificación de `ReporteArquitectura`, `BorradorNotasTecnicas`, `ExportadorDocumentoImpl`, `ImpresoraDocumentoImpl`, `ProcesadorDocumentos` y `Main`.
3. **Diagramación UML en SVG:** Generación de `docs/uml/diagrama_clases.svg` y `docs/uml/diagrama_secuencia.svg`.
4. **Documentación e infografía:** Redacción de `README.md`, `docs/flujo_agentico.md` y creación de `docs/infografia_patron.pdf`.
5. **Validación:** Verificación de compilación, comportamiento ante extensiones presentes y ausentes, y control de entregables.

## 4. Agentes y Herramientas Utilizadas
* **Asistente de IA (Gemini):** Diseño de arquitectura Extension Object, generación de código Java y documentación técnica, y creación de diagramas SVG.
* **Entorno Python (`reportlab` / `zipfile`):** Generación de `docs/infografia_patron.pdf` y empaquetado del proyecto en `.zip`.
* **JDK (`javac` / `java`):** Compilación y verificación de ejecución en consola.

## 5. Archivos Generados
* `src/mx/com/cuh/extensiones/Main.java`
* `src/mx/com/cuh/extensiones/base/ObjetoExtensible.java`
* `src/mx/com/cuh/extensiones/base/DocumentoBase.java`
* `src/mx/com/cuh/extensiones/base/ReporteArquitectura.java`
* `src/mx/com/cuh/extensiones/base/BorradorNotasTecnicas.java`
* `src/mx/com/cuh/extensiones/capacidades/ExtensionDocumento.java`
* `src/mx/com/cuh/extensiones/capacidades/ExtensionExportable.java`
* `src/mx/com/cuh/extensiones/capacidades/ExtensionImprimible.java`
* `src/mx/com/cuh/extensiones/capacidades/ExportadorDocumentoImpl.java`
* `src/mx/com/cuh/extensiones/capacidades/ImpresoraDocumentoImpl.java`
* `src/mx/com/cuh/extensiones/cliente/ProcesadorDocumentos.java`
* `README.md`
* `docs/flujo_agentico.md`
* `docs/uml/diagrama_clases.svg`
* `docs/uml/diagrama_secuencia.svg`
* `docs/infografia_patron.pdf`

## 6. Validación Humana
* **Verificación de clase base:** Se comprobó que `DocumentoBase` no incluye métodos de exportación ni impresión, delegando en el registro de extensiones tipadas.
* **Comprobación de escenarios:** Se verificó que `ReporteArquitectura` usa ambas extensiones y que `BorradorNotasTecnicas` usa `ExtensionExportable` e informa explícitamente la ausencia de `ExtensionImprimible`.
* **Revisión de entregables:** Se confirmó que los diagramas UML estén en `.svg`, la infografía en `.pdf` y los textos/código en español.
