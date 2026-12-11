package mx.com.cuh.extensiones.base;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import mx.com.cuh.extensiones.capacidades.ExtensionDocumento;

/**
 * Clase base del dominio de documentos. Conserva unicamente su contrato principal
 * (identificador, titulo y contenido) y un registro de extensiones opcionales.
 */
public abstract class DocumentoBase implements ObjetoExtensible {
    private final String codigo;
    private final String titulo;
    private final String contenido;
    private final Map<Class<? extends ExtensionDocumento>, ExtensionDocumento> extensiones = new HashMap<>();

    protected DocumentoBase(String codigo, String titulo, String contenido) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.contenido = contenido;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getContenido() {
        return contenido;
    }

    public String obtenerInformacionPrincipal() {
        return "Documento [" + codigo + "] \"" + titulo + "\" -> " + contenido;
    }

    @Override
    public <T extends ExtensionDocumento> void registrarExtension(Class<T> tipoExtension, T extension) {
        if (tipoExtension != null && extension != null) {
            extensiones.put(tipoExtension, extension);
        }
    }

    @Override
    public <T extends ExtensionDocumento> Optional<T> obtenerExtension(Class<T> tipoExtension) {
        ExtensionDocumento encontrada = extensiones.get(tipoExtension);
        if (encontrada == null) {
            return Optional.empty();
        }
        return Optional.of(tipoExtension.cast(encontrada));
    }

    @Override
    public <T extends ExtensionDocumento> boolean tieneExtension(Class<T> tipoExtension) {
        return extensiones.containsKey(tipoExtension);
    }
}
