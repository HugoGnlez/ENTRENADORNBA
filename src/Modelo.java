public class Modelo {
    private String nombre;
    private String conferencia;
    private String estadio;
    private String entrenador;
    private String rival;
    private int dinero;
    private int trofeos;
    private int nivel;
    private int infraestructura;

    public Modelo(String nombre, String entrenador, String conferencia, int nivel, int dinero, String estadio, String rival, int infraestructura, int trofeos) {
        this.nombre = nombre;
        this.entrenador = entrenador;
        this.conferencia = conferencia;
        this.nivel = nivel;
        this.dinero = dinero;
        this.estadio = estadio;
        this.rival = rival;
        this.infraestructura = infraestructura;
        this.trofeos = trofeos;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEntrenador() {
        return entrenador;
    }
    public void setEntrenador(String entrenador) {
        this.entrenador = entrenador;
    }

    public String getConferencia() {
        return conferencia;
    }
    public void setConferencia(String conferencia) {
        this.conferencia = conferencia;
    }

    public int getNivel() {
        return nivel;
    }
    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getDinero() {
        return dinero;
    }
    public void setDinero(int dinero) {
        this.dinero = dinero;
    }

    public String getEstadio() {
        return estadio;
    }
    public void setEstadio(String estadio) {
        this.estadio = estadio;
    }

    public String getRival() {
        return rival;
    }
    public void setRival(String rival) {
        this.rival = rival;
    }

    public int getInfraestructura() {
        return infraestructura;
    }
    public void setInfraestructura(int infraestructura) {
        this.infraestructura = infraestructura;
    }

    public int getTrofeos() {
        return trofeos;
    }
    public void setTrofeos(int trofeos) {
        this.trofeos = trofeos;
    }
}
