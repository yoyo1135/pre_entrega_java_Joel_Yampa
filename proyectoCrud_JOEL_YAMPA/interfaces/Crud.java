package interfaces;

import java.util.List;

public interface Crud<T> {
    void crear(T objeto);
    List<T> listar();
    void modificar(int id, T objetoNuevo);
    void eliminar(int id);
    T buscarPorId(int id);
}