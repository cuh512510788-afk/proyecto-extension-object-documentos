package mx.com.cuh.extensiones.base;

import java.util.Optional;
import mx.com.cuh.extensiones.capacidades.ExtensionDocumento;

/**
 * Contrato base para objetos extensibles: permite registrar y consultar
 * extensiones tipadas de forma segura sin contaminar la clase base.
 */
public interface ObjetoExtensible {
    <T extends ExtensionDocumento> void registrarExtension(Class<T> tipoExtension, T extension);
    <T extends ExtensionDocumento> Optional<T> obtenerExtension(Class<T> tipoExtension);
    <T extends ExtensionDocumento> boolean tieneExtension(Class<T> tipoExtension);
}
