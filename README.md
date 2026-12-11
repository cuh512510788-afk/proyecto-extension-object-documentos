# Capacidades Opcionales en Documentos — Patrón Extension Object

## 1. Problema y Caso de Uso
En un sistema de gestión de documentos de mi proyecto personal, distintos tipos de documento requieren capacidades opcionales —como exportar a un formato o imprimir— que no aplican por igual a todos los documentos (por ejemplo, un `ReporteArquitectura` puede exportarse e imprimirse, mientras que un `BorradorNotasTecnicas` puede exportarse pero no enviarse a impresión oficial). Si se colocan métodos como `exportar()` o `imprimir()` directamente en `DocumentoBase`, la clase base se infla con operaciones que algunos tipos no soportan o deben rechazar.

Este proyecto implementa en Java el patrón **Extension Object** para que `DocumentoBase` mantenga únicamente su contrato principal y exponga capacidades opcionales mediante objetos de extensión tipados (`ExtensionExportable` y `ExtensionImprimible`).

---

## 2. Patrón Aplicado: Agregar Extensiones y Diferencia con Decorator

### ¿Cómo se agregan nuevas extensiones?
1. Crear una interfaz de extensión que extienda `ExtensionDocumento` (por ejemplo, `ExtensionFirmable`).
2. Implementar la lógica de la capacidad en una clase dedicada (`FirmadorDocumentoImpl`).
3. Registrar la extensión mediante `registrarExtension(ExtensionFirmable.class, new FirmadorDocumentoImpl(this))` en los tipos de documento que ofrezcan esa capacidad, y consultarla con `obtenerExtension(ExtensionFirmable.class)` sin modificar `DocumentoBase` ni los documentos que no la necesiten.

### Diferencia frente al patrón Decorator
* **Extension Object** adjunta objetos con interfaces específicas y separadas (`ExtensionExportable`, `ExtensionImprimible`) a un objeto base para consultar y usar capacidades opcionales distintas a su interfaz principal.
* **Decorator** envuelve un objeto para ampliar o modificar su comportamiento conservando **la misma interfaz** del objeto decorado, de modo que el cliente sigue interactuando con el mismo tipo original sin consultar capacidades separadas.

---

## 3. Estructura de Carpetas
```text
proyecto-extension-object-documentos/
├── README.md
├── docs/
│   ├── flujo_agentico.md
│   ├── infografia_patron.pdf
│   └── uml/
│       ├── diagrama_clases.svg
│       └── diagrama_secuencia.svg
└── src/
    └── mx/com/cuh/extensiones/
        ├── Main.java
        ├── base/
        │   ├── BorradorNotasTecnicas.java
        │   ├── DocumentoBase.java
        │   ├── ObjetoExtensible.java
        │   └── ReporteArquitectura.java
        ├── capacidades/
        │   ├── ExportadorDocumentoImpl.java
        │   ├── ExtensionDocumento.java
        │   ├── ExtensionExportable.java
        │   ├── ExtensionImprimible.java
        │   └── ImpresoraDocumentoImpl.java
        └── cliente/
            └── ProcesadorDocumentos.java
```

---

## 4. Requisitos e Instrucciones de Ejecución
* **Requisitos:** Java Development Kit (JDK) 17 o superior. No requiere dependencias externas.

### Compilación y Ejecución (Linux / macOS / Git Bash)
```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out mx.com.cuh.extensiones.Main
```

### Compilación y Ejecución (Windows PowerShell)
```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName } > sources.txt
javac -d out "@sources.txt"
java -cp out mx.com.cuh.extensiones.Main
```
