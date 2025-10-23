//CURSO: JAVA BACK END
//ALUMNO: JOEL YAMPA
//PRE ENTREGA DE PROYECTO CRUD
import modelos.Articulo;
import servicios.ArticuloService;
import validaciones.InputVal;

public class Main {

    public static void main(String[] args) {
        ArticuloService articuloService = new ArticuloService();
        boolean salir = false;

        while (!salir) {
            System.out.println(" MENU DE ARTICULOS");
            System.out.println("1. Crear articulo");
            System.out.println("2. Listar articulos");
            System.out.println("3. Modificar articulo");
            System.out.println("4. Eliminar articulo");
            System.out.println("5. Salir");

            int opcion = InputVal.leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    String descripcion = InputVal.leerString("Descripcion: ");
                    double precio = InputVal.leerDouble("Precio: $");
                    Articulo nuevo = new Articulo(descripcion, precio);
                    articuloService.crear(nuevo);
                    break;
                case 2:
                    articuloService.listar();
                    break;
                case 3:
                    int idMod = InputVal.leerEntero("Ingrese ID a modificar: ");
                    Articulo existente = articuloService.buscarPorId(idMod);
                    if (existente != null) {
                        String nuevaDesc = InputVal.leerString("Nueva descripcion: ");
                        double nuevoPrecio = InputVal.leerDouble("Nuevo precio: $");
                        Articulo actualizado = new Articulo(nuevaDesc, nuevoPrecio);
                        articuloService.modificar(idMod, actualizado);
                    } else {
                        System.out.println(" No se encontro artcuilo con ese ID.");
                    }
                    break;
                case 4:
                    int idDel = InputVal.leerEntero("Ingrese ID a eliminar: ");
                    articuloService.eliminar(idDel);
                    break;
                case 5:
                    salir = true;
                    System.out.println(" Saliendo del programa.");
                    break;
                default:
                    System.out.println(" Opcion invalida.");
            }
        }
    }
}