import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Controlador {
    Scanner sc = new Scanner(System.in);

    private Modelo modelo;
    private Vista vista;

    public Controlador() {
    }

    ArrayList<Modelo> listaEquiposEste = new ArrayList<>();
    ArrayList<Modelo> listaEquiposOeste = new ArrayList<>();
    ArrayList<Modelo> listaEquiposCompletos = new ArrayList<>();

    public void equipos() {
        listaEquiposEste.add(new Modelo("Detroit Pistons", "J.B. Bickerstaff", "Este", 10, 10000000, "Little Caesars Arena", "Chicago Bulls", 3, 9));
        listaEquiposEste.add(new Modelo("Boston Celtics", "Joe Mazzulla", "Este", 9, 20000000, "TD Garden", "L.A. Lakers", 18, 13));
        listaEquiposEste.add(new Modelo("New York Knicks", "Tom Thibodeau", "Este", 9, 200000, "Madison Square Garden", "Brooklyn Nets", 5, 14));
        listaEquiposEste.add(new Modelo("Cleveland Cavaliers", "Kenny Atkinson", "Este", 8, 30000000, "Rocket Mortgage FieldHouse", "Golden State Warriors", 1, 11));
        listaEquiposEste.add(new Modelo("Atlanta Hawks", "Quin Snyder", "Este", 7, 40000000, "State Farm Arena", "New York Knicks", 3, 11));
        listaEquiposEste.add(new Modelo("Toronto Raptors", "Darko Rajaković", "Este", 7, 40000000, "Scotiabank Arena", "Philadelphia 76ers", 4, 12));
        listaEquiposEste.add(new Modelo("Orlando Magic", "Jamahl Mosley", "Este", 7, 40000000, "Kia Center", "Miami Heat", 2, 10));
        listaEquiposEste.add(new Modelo("Philadelphia 76ers", "Nick Nurse", "Este", 7, 40000000, "Wells Fargo Center", "Boston Celtics", 3, 12));
        listaEquiposEste.add(new Modelo("Charlotte Hornets", "Charles Lee", "Este", 6, 50000000, "Spectrum Center", "Miami Heat", 3, 8));
        listaEquiposEste.add(new Modelo("Miami Heat", "Erik Spoelstra", "Este", 6, 50000000, "Kaseya Center", "Boston Celtics", 5, 14));
        listaEquiposEste.add(new Modelo("Milwaukee Bucks", "Doc Rivers", "Este", 4, 70000000, "Fiserv Forum", "Chicago Bulls", 7, 13));
        listaEquiposEste.add(new Modelo("Chicago Bulls", "Billy Donovan", "Este", 4, 70000000, "United Center", "Detroit Pistons", 9, 12));
        listaEquiposEste.add(new Modelo("Brooklyn Nets", "Jordi Fernández", "Este", 2, 90000000, "Barclays Center", "New York Knicks", 4, 14));
        listaEquiposEste.add(new Modelo("Indiana Pacers", "Rick Carlisle", "Este", 2, 90000000, "Gainbridge Fieldhouse", "Detroit Pistons", 2, 10));
        listaEquiposEste.add(new Modelo("Washington Wizards", "Brian Keefe", "Este", 1, 100000000, "Capital One Arena", "New York Knicks", 3, 8));

        listaEquiposOeste.add(new Modelo("Oklahoma City Thunder", "Mark Daigneault", "Oeste", 10, 10000000, "Paycom Center", "San Antonio Spurs", 3, 11));
        listaEquiposOeste.add(new Modelo("San Antonio Spurs", "Gregg Popovich", "Oeste", 10, 10000000, "Frost Bank Center", "Dallas Mavericks", 7, 12));
        listaEquiposOeste.add(new Modelo("Denver Nuggets", "Michael Malone", "Oeste", 9, 20000000, "Ball Arena", "Los Angeles Lakers", 3, 12));
        listaEquiposOeste.add(new Modelo("Houston Rockets", "Ime Udoka", "Oeste", 9, 20000000, "Toyota Center", "Dallas Mavericks", 4, 7));
        listaEquiposOeste.add(new Modelo("Los Angeles Lakers", "JJ Redick", "Oeste", 8, 30000000, "Crypto.com Arena", "Boston Celtics", 17, 15));
        listaEquiposOeste.add(new Modelo("Minnesota Timberwolves", "Chris Finch", "Oeste", 8, 30000000, "Target Center", "Denver Nuggets", 1, 8));
        listaEquiposOeste.add(new Modelo("Golden State Warriors", "Steve Kerr", "Oeste", 8, 30000000, "Chase Center", "Cleveland Cavaliers", 9, 15));
        listaEquiposOeste.add(new Modelo("Memphis Grizzlies", "Taylor Jenkins", "Oeste", 7, 40000000, "FedExForum", "New Orleans Pelicans", 1, 10));
        listaEquiposOeste.add(new Modelo("Dallas Mavericks", "Jason Kidd", "Oeste", 7, 40000000, "American Airlines Center", "San Antonio Spurs", 3, 13));
        listaEquiposOeste.add(new Modelo("Los Angeles Clippers", "Tyronn Lue", "Oeste", 6, 50000000, "Intuit Dome", "Los Angeles Lakers", 3, 15));
        listaEquiposOeste.add(new Modelo("Sacramento Kings", "Mike Brown", "Oeste", 6, 50000000, "Golden 1 Center", "Golden State Warriors", 5, 12));
        listaEquiposOeste.add(new Modelo("Phoenix Suns", "Mike Budenholzer", "Oeste", 5, 60000000, "Footprint Center", "Los Angeles Lakers", 2, 13));
        listaEquiposOeste.add(new Modelo("New Orleans Pelicans", "Willie Green", "Oeste", 4, 70000000, "Smoothie King Center", "Memphis Grizzlies", 6, 8));
        listaEquiposOeste.add(new Modelo("Portland Trail Blazers", "Chauncey Billups", "Oeste", 3, 80000000, "Moda Center", "Seattle SuperSonics", 2, 8));
        listaEquiposOeste.add(new Modelo("Utah Jazz", "Will Hardy", "Oeste", 2, 90000000, "Delta Center", "Denver Nuggets", 4, 11));
    }

    public ArrayList<Modelo> getListaEquipos() {
        listaEquiposCompletos.addAll(listaEquiposEste);
        listaEquiposCompletos.addAll(listaEquiposOeste);
        return listaEquiposCompletos;
    }

    public void guardarUsuario(String user, String password) {
        try (FileWriter fw = new FileWriter("usuarios.txt", true)) {
            fw.write(user + ";" + password + "\n");
        } catch (IOException e) {
            System.out.println("Error al guardar el usuario");
        }
    }

    public boolean login(String user, String password) {
        try (BufferedReader br = new BufferedReader(new FileReader("usuarios.txt"))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";");
                if (datos[0].equals(user) && datos[1].equals(password)) {
                    return true;
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer archivo");
        }
        return false;
    }

    public void guardarPartida(String user, String equipo, String entrenador) {
        try (FileWriter fw = new FileWriter("partida.txt", true)) {
            fw.write("Usuario: " + user + "\n");
            fw.write("Equipo: " + equipo + "\n");
            fw.write("Entrenador: " + entrenador + "\n");
            fw.write("--------\n");
        } catch (IOException e) {
            System.out.println("Error al guardar la partida.");
        }
    }

    public void cargarPartidas(Vista vista) {
        boolean hayPartidas = false;

        try (BufferedReader br = new BufferedReader(new FileReader("partida.txt"))) {
            String linea;

            while ((linea = br.readLine()) != null) {

                if (!linea.contains(":")) continue;

                String user = linea.split(": ")[1];
                String equipo = br.readLine().split(": ")[1];
                String entrenador = br.readLine().split(": ")[1];
                br.readLine();

                vista.verPartidas(false, user, entrenador, equipo);
                hayPartidas = true;
            }

            if (!hayPartidas) {
                vista.verPartidas(true, "", "", "");
            }

        } catch (Exception e) {
            vista.verPartidas(true, "", "", "");
        }
    }

    public void mejorarInfraestructura(Modelo equipo) {
        if (equipo.getInfraestructura() < 4) {
            System.out.println("El coste de la mejora son 1.000.000€");
            if (equipo.getDinero() > 1000000) {
                System.out.println("Las infraestructuras del equipo han subido un nivel");
                equipo.setDinero(equipo.getDinero() - 1000000);
                equipo.setInfraestructura(equipo.getInfraestructura() + 1);
            } else {
                System.out.println("El club no dispone de suficiente dinero.");
            }

        } else if (equipo.getInfraestructura() < 7) {
            System.out.println("El coste de la mejora son 5.000.000€");
            if (equipo.getDinero() > 5000000) {
                System.out.println("Las infraestructuras del equipo han subido un nivel");
                equipo.setDinero(equipo.getDinero() - 5000000);
                equipo.setInfraestructura(equipo.getInfraestructura() + 1);
            } else {
                System.out.println("No hay dinero suficiente.");
            }

        } else if (equipo.getInfraestructura() < 10) {
            System.out.println("El coste de la mejora son 10.000.000€");
            if (equipo.getDinero() > 10000000) {
                equipo.setDinero(equipo.getDinero() - 10000000);
                equipo.setInfraestructura(equipo.getInfraestructura() + 1);
            } else {
                System.out.println("No hay dinero suficiente.");
            }

        } else if (equipo.getInfraestructura() < 13) {
            System.out.println("El coste de la mejora son 20.000.000€");
            if (equipo.getDinero() > 20000000) {
                equipo.setDinero(equipo.getDinero() - 20000000);
                equipo.setInfraestructura(equipo.getInfraestructura() + 1);
            } else {
                System.out.println("No hay dinero suficiente.");
            }

        } else if (equipo.getInfraestructura() < 16) {
            System.out.println("El coste de la mejora son 40.000.000€");
            if (equipo.getDinero() > 40000000) {
                equipo.setDinero(equipo.getDinero() - 40000000);
                equipo.setInfraestructura(equipo.getInfraestructura() + 1);
            } else {
                System.out.println("No hay dinero suficiente.");
            }

        } else if (equipo.getInfraestructura() < 20) {
            System.out.println("El coste de la mejora son 80.000.000€");
            if (equipo.getDinero() > 80000000) {
                equipo.setDinero(equipo.getDinero() - 80000000);
                equipo.setInfraestructura(equipo.getInfraestructura() + 1);
            } else {
                System.out.println("No hay dinero suficiente.");
            }

        } else {
            System.out.println("Infraestructura al máximo.");
        }
    }

    public Modelo rivalRandom(Modelo equipo, ArrayList<Modelo> rivalesTemporada) {
        Random rand = new Random();
        Modelo rival = null;

        if (rivalesTemporada.isEmpty()) {
            if (equipo.getConferencia().equals("Este")) {
                rivalesTemporada.addAll(listaEquiposEste);
            } else {
                rivalesTemporada.addAll(listaEquiposOeste);
            }
            rivalesTemporada.removeIf(r -> r.getNombre().equals(equipo.getNombre()));
        }

        int indice = rand.nextInt(rivalesTemporada.size());
        rival = rivalesTemporada.get(indice);
        rivalesTemporada.remove(indice);

        return rival;
    }

    public boolean simularPartido(Modelo local, Modelo visitante, Vista vista, String cambios) {
        Random rand = new Random();
        int puntosLocal = rand.nextInt(20) + 60 + vista.jugadorMercado + local.getNivel() * 5;
        int puntosVisitante = rand.nextInt(20) + 60 + visitante.getNivel() * 5;

        if (cambios.equalsIgnoreCase("si")) {
            boolean volver = true;
            while (volver) {
                System.out.print("¿Cuantos cambios quieres hacer? ");
                int numCambios = sc.nextInt();

                if (numCambios == 1) {
                    vista.energia += 5;
                    if (vista.energia > 100) {
                        vista.energia = 100;
                    }
                    volver = false;
                } else if (numCambios == 2) {
                    puntosLocal -= 10;
                    vista.energia += 10;
                    if (vista.energia > 100) {
                        vista.energia = 100;
                    }
                    volver = false;
                } else if (numCambios == 3) {
                    puntosLocal -= 15;
                    vista.energia += 15;
                    if (vista.energia > 100) {
                        vista.energia = 100;
                    }
                    volver = false;
                } else if (numCambios == 4) {
                    puntosLocal -= 20;
                    vista.energia += 20;
                    if (vista.energia > 100) {
                        vista.energia = 100;
                    }
                    volver = false;
                } else if (numCambios == 5) {
                    puntosLocal -= 30;
                    vista.energia += 25;
                    if (vista.energia > 100) {
                        vista.energia = 100;
                    }
                    volver = false;
                } else {
                    System.out.println("No puedes hacer ese número de cambios");
                    volver = true;
                }
            }
        } else {
        }

        System.out.print("¿Que estrategia quieres usar para este partido? (1. Ofensiva | 2. Neutral | 3. Defensiva) ");
        int estrategia = sc.nextInt();
        System.out.println("");
        try {
            if (estrategia == 1) {
                puntosLocal += rand.nextInt(20);
                puntosVisitante += rand.nextInt(30);
            } else if (estrategia == 2) {
            } else if (estrategia == 3) {
                puntosLocal -= rand.nextInt(20);
                puntosVisitante -= rand.nextInt(30);
            }
        } catch (InputMismatchException e) {
            System.out.println("Debes añadir un numero del 1 al 3");
            sc.next();
        }

        if (vista.energia == 100) {
        } else if (vista.energia < 100 && vista.energia >= 80) {
            puntosLocal -= 10;
        } else if (vista.energia < 80 && vista.energia >= 60) {
            puntosLocal -= 20;
        } else if (vista.energia < 60 && vista.energia >= 40) {
            puntosLocal -= 30;
        } else if (vista.energia < 40 && vista.energia >= 20) {
            puntosLocal -= 40;
        } else if (vista.energia < 20) {
            puntosLocal -= 50;
        }

        System.out.println(local.getNombre() + " " + puntosLocal + " - " + puntosVisitante + " " + visitante.getNombre());

        return puntosLocal > puntosVisitante;
    }

    public void procesarAccion(Vista vista) {
        vista.jugarPartido();
        vista.semana++;
    }
}