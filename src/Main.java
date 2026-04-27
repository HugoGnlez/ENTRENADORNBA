import java.util.InputMismatchException;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Controlador controlador = new Controlador();
        controlador.equipos();
        Vista vista = new Vista(controlador);

        //INICIO DE SESION
        vista.login();

        //MENU
        boolean volver = true;
        while (volver) {
        System.out.println("\n== Menú Inicial ==");
        int accion = vista.menuInicial();
            if (accion == 1) {
                vista.verEquipos(controlador.getListaEquipos());
                vista.partidaCreacion(controlador.getListaEquipos());
                vista.guardarPartida();
                vista.partidaBucle();
                vista.finalTemporada();
            } else if (accion == 2) {
                controlador.cargarPartidas(vista);
            }
        }
    }
}