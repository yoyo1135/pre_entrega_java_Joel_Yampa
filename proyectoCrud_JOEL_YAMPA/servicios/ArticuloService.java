package servicios;

import java.util.ArrayList;
import java.util.List;

import interfaces.Crud;
import modelos.Articulo;

public class ArticuloService implements Crud<Articulo> {

    private List<Articulo> articulos = new ArrayList<>();
    private int siguienteId = 1;

    private int generarId() {
        return siguienteId++;
    }

    @Override
    public void crear(Articulo articulo) {
        // Evitar duplicados si intenta cargar con ID manual
        if (articulo.getId() != 0) {
            if (buscarPorId(articulo.getId()) != null) {
                System.out.println("Ya existe un articulo con ID " + articulo.getId());
                return;
            }
        } else {
            articulo.setId(generarId());
        }

        articulos.add(articulo);
        System.out.println("Articulo agregado con ID: " + articulo.getId());
    }

    @Override
    public List<Articulo> listar() {
        if (articulos.isEmpty()) {
            System.out.println("No hay articulos cargados.");
        } else {
            System.out.println("\nLista de articulos:");
            for (Articulo a : articulos) {
                a.mostrarInfo();
            }
        }
        return articulos;
    }

    @Override
    public void modificar(int id, Articulo articuloNuevo) {
        Articulo existente = buscarPorId(id);
        if (existente != null) {
            existente.setDescripcion(articuloNuevo.getDescripcion());
            existente.setPrecio(articuloNuevo.getPrecio());
            System.out.println("Articulo con ID " + id + " modificado con exito.");
        } else {
            System.out.println("Articulo no encontrado.");
        }
    }

    @Override
    public void eliminar(int id) {
        Articulo articulo = buscarPorId(id);
        if (articulo != null) {
            articulos.remove(articulo);
            System.out.println("Articulo eliminado con exito.");
        } else {
            System.out.println("Articulo no encontrado.");
        }
    }

    @Override
    public Articulo buscarPorId(int id) {
        for (Articulo a : articulos) {
            if (a.getId() == id) return a;
        }
        return null;
    }
}