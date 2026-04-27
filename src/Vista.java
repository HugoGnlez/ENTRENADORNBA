import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Vista {
    Scanner sc = new Scanner(System.in);
    Controlador controlador;

    public Vista(Controlador controlador) {
        this.controlador = controlador;
    }

    String user;
    String password;

    public void login() {
        boolean volver = true;
        while (volver) {
            try {
                System.out.println("== Inicio De Sesión ==");
                System.out.print("1. Iniciar sesión | 2. Crear cuenta: ");
                int inicio = sc.nextInt();
                sc.nextLine();

                if (inicio == 1) {
                    System.out.print("Introduce tu nombre de usuario: ");
                    user = sc.nextLine();
                    System.out.print("Introduce tu contraseña: ");
                    password = sc.next();
                    if (controlador.login(user, password)) {
                        System.out.println("Has iniciado sesion a tu cuenta " + user);
                        volver = false;
                    } else {
                        System.out.println("Usuario o contraseña incorrectos");
                        System.out.println("");
                        volver = true;
                    }

                } else if (inicio == 2) {
                    System.out.print("Introduce tu nombre de usuario: ");
                    user = sc.nextLine();
                    System.out.print("Introduce tu contraseña: ");
                    password = sc.next();
                    controlador.guardarUsuario(user, password);
                    System.out.println("Cuenta creada correctamente.");
                    volver = false;
                }
            } catch (InputMismatchException e) {
                System.out.println("Introduce un numero de las opciones");
                System.out.println("");
                sc.next();
            }
        }
    }

    public int menuInicial() {
        boolean volver = true;
        while (volver) {
            System.out.print("¿Que acción deseas realizar (1. Empezar partida nueva / 2. Ver partidas / 3. Salir)? ");
            try {
                int accion = sc.nextInt();
                sc.nextLine();
                if (accion >= 1 && accion <= 3) {
                    return accion;
                } else {
                    System.out.println("Opción no válida");
                }

            } catch (InputMismatchException e) {
                System.out.println("Introduce un numero de las opciones");
                System.out.println("");
                sc.nextLine();
            }
        }
        return 0;
    }

    public void verEquipos(ArrayList<Modelo> equipos) {
        System.out.println("\n== Equipos ==");
        for (int i = 0; i < equipos.size(); i++) {
            Modelo teams = equipos.get(i);
            System.out.print((i + 1) + ". " + teams.getNombre() + " | ");

            if ((i + 1) % 5 == 0) {
                System.out.println();
            }
        }
        System.out.println();
    }

    int elegirEquipo;
    Modelo elegido;
    String equipo;
    String entrenador;
    int dineroInicial;
    int infraestructuraInical;

    public void partidaCreacion(ArrayList<Modelo> equipos) {
        boolean correcto = false;

        while (!correcto) {
            try {
                System.out.print("¿Con que equipo quieres iniciar tu partida? ");
                elegirEquipo = sc.nextInt();
                sc.nextLine();

                elegido = equipos.get(elegirEquipo - 1);
                correcto = true;

            } catch (InputMismatchException e) {
                System.out.println("Introduce un numero de las opciones\n");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Opción no válida\n");
            }
        }

        equipo = elegido.getNombre();

        dineroInicial = elegido.getDinero();
        infraestructuraInical = elegido.getInfraestructura();

        System.out.print("Introduce el nombre del entrenador: ");
        entrenador = sc.next();
        System.out.println("¡" + entrenador + " ha fichado por los " + elegido.getNombre() + "!");

        System.out.println("\n== Información de " + elegido.getNombre() + " ==");
        System.out.println("Conferencia: " + elegido.getConferencia() + " | Estadio: " + elegido.getEstadio()
                + " | Maximo rival: " + elegido.getRival() + " | Ligas ganadas: " + elegido.getTrofeos()
                + " | Nivel actual de la plantilla: " + elegido.getNivel() + " | Presupuesto: " + elegido.getDinero() + "$"
                + " | Infraestructuras: " + elegido.getInfraestructura());

        System.out.println("\n== Objetivo de la dirigencia ==");
        if (elegido.getNivel() <= 5) {
            System.out.print("· Gana 5 partidos o más.");
        } else if (elegido.getNivel() > 5 && elegido.getNivel() < 8) {
            System.out.print("· Gana 7 partidos o más partidos.");
        } else {
            System.out.print("· Gana más de 10 partidos.");
        }
    }

    public void guardarPartida() {
        try {
            System.out.println("");
            System.out.println("\nPulsa G para guardar partida");
            String tecla = sc.next();

            if (tecla.equalsIgnoreCase("G")) {
                controlador.guardarPartida(user, equipo, entrenador);
                System.out.println("Partida guardada correctamente.");
                System.out.println("");
            } else {
                System.out.println("Has seleccionado una tecla incorrecta.");
            }

        } catch (InputMismatchException e) {
            System.out.println("Introduce un numero de las opciones");
            sc.nextLine();
        }
    }

    public void verPartidas(boolean error, String user, String entrenador, String equipo) {
        System.out.println("\n== Partida Guardada ==");
        System.out.println("Usuario: " + user);
        System.out.println("Equipo: " + equipo);
        System.out.println("Entrenador: " + entrenador);

        if (error) {
            System.out.println("Aún no hay ninguna partida guardada");
        }
    }

    int semana = 1;
    int temporada = 1;

    public void partidaBucle() {
        boolean season = true;
        while (season) {
            System.out.println("******************");
            System.out.println("   TEMPORADA " + temporada);
            System.out.println("******************");
            System.out.println("== Información de inicio de temporada ==");
            System.out.println("Nivel actual de la plantilla: " + elegido.getNivel() + " | Presupuesto: " + elegido.getDinero() + "$");
            System.out.println("");

            boolean bucle = true;
            while (bucle) {
                System.out.println("== SEMANA " + semana + " ==");

                controlador.procesarAccion(this);
                System.out.println("");

                if (semana == 7) {
                    mercado();
                }

                if (semana > 14) {
                    bucle = false;
                }
            }

            finalTemporada();

            if (elegido.getNivel() <= 2) {
            } else if (elegido.getNivel() > 2 && elegido.getNivel() <= 6) {
                elegido.setNivel(elegido.getNivel() - 1);
            } else if (elegido.getNivel() > 6 && elegido.getNivel() <= 10) {
                elegido.setNivel(elegido.getNivel() - 2);
            }

            temporada++;
            semana = 1;
            victorias = 0;
            elegido.setDinero(elegido.getDinero() + 20000000);
            System.out.println("Se han ingresado 20.000.000$ por haber cumplido el objetivo.");
            elegido.setNivel(elegido.getNivel());
            System.out.println("");
        }
    }

    int victorias = 0;
    int energia = 100;
    ArrayList<Modelo> rivalesTemporada = new ArrayList<>();

    public void jugarPartido() {
        Modelo rival = controlador.rivalRandom(elegido, rivalesTemporada);
        System.out.println("\n== Dia de partido VS " + rival.getNombre() + " (Nivel actual: " + rival.getNivel() + ") ==");

        System.out.print("La energia del equipo para este partido es del " + energia + "%. ¿Deseas realizar algun en cambio en la alineación? ");
        String cambios = sc.next();

        boolean victoria = controlador.simularPartido(elegido, rival, this, cambios);

        if (victoria) {
            victorias++;
            System.out.println("¡VICTORIA! -- Victorias: " + victorias + "/" + semana);
        } else {
            System.out.println("DERROTA:( -- Victorias: " + victorias + "/" + semana);
        }
        energia -= 10;
    }

    public void finalTemporada() {
        System.out.println("\n== Revisión de la temporada ==");
        int nivel = elegido.getNivel();

        if (nivel <= 5) {
            if (victorias < 5) {
                System.out.println("No has ganado lo suficiente. Despedido.");
                System.exit(0);
            } else {
                System.out.println("¡Objetivo cumplido! Sigues en el cargo para la siguiente temporada.");
            }

        } else if (nivel > 5 && nivel < 8) {

            if (victorias >= 7) {
                System.out.println("Buen trabajo. La dirigencia confía en ti para la siguiente temporada.");
            } else {
                System.out.println("Nivel insuficiente para este club. Despedido.");
                System.exit(0);
            }

        } else if (nivel >= 8) {
            if (victorias > 8 && victorias < 12) {
                System.out.println("No has cumplido el objetivo. Aún asi la dirigencia confia en ti para la siguiente temporada.");
            } else if (victorias >= 11) {
                System.out.println("Temporada excelente. ¡A por la siguiente!");
            } else {
                System.out.println("Exigencia máxima no cumplida. Despedido.");
                System.exit(0);
            }
        } else if (victorias == 14) {
            System.out.println("¡HAS GANADO LA LIGA. LA DIRIGENCIA ESTÁ ENCANTADA CONTIGO!");
        }
    }

    int jugadorMercado = 0;

    public void mercado() {
        System.out.println("== MERCADO ==");
        System.out.println("Se ha abierto el mercado de mitad de temporada, ahora puedes reforzar el equipo.");
        boolean fichaje = true;
        while (fichaje) {
            try {
                System.out.print("El club dispone de " + elegido.getDinero() + "$. ¿Que deseas fichar? ");
                System.out.print("\n1. Jugador Estrella (70.000.000$) | 2. Buen lanzador de triples (30.000.000$) | 3. Jugador normal (10.000.000$) | 4. Nada: ");
                int mercado = sc.nextInt();

                if (mercado == 1) {
                    if (elegido.getDinero() >= 70000000) {
                        System.out.println("Has fichado a una estrella.");
                        elegido.setDinero(elegido.getDinero() - 70000000);
                        this.jugadorMercado += 20;
                        elegido.setNivel(elegido.getNivel() + 3);
                    } else {
                        System.out.println("No tienes dinero suficiente.");
                    }
                } else if (mercado == 2) {
                    if (elegido.getDinero() >= 30000000) {
                        System.out.println("Has fichado a un buen tirador.");
                        elegido.setDinero(elegido.getDinero() - 30000000);
                        this.jugadorMercado += 10;
                        elegido.setNivel(elegido.getNivel() + 1);
                    } else {
                        System.out.println("No tienes dinero suficiente.");
                    }
                } else if (mercado == 3) {
                    if (elegido.getDinero() >= 10000000) {
                        System.out.println("Has fichado a un jugador normal.");
                        elegido.setDinero(elegido.getDinero() - 10000000);
                        this.jugadorMercado += 5;
                    } else {
                        System.out.println("No tienes dinero suficiente.");
                    }
                } else if (mercado == 4) {
                    System.out.println("");
                    fichaje = false;
                }

            } catch (InputMismatchException e) {
                System.out.println("Introduce un numero de las opciones");
                sc.nextLine();
            }
        }
    }
}