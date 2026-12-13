package fidnessgymdevissanchez;

import java.io.Serializable;

public class Ejercicio implements Serializable {
    private static final long serialVersionUID = 1L;
    private int idEjercicio;
    private String nombre;
    private String grupoMuscular;
    private String instruccionesEjecucion;

    public Ejercicio(int idEjercicio, String nombre, String grupoMuscular, String instruccionesEjecucion) {
        this.idEjercicio = idEjercicio;
        this.nombre = nombre;
        this.grupoMuscular = grupoMuscular;
        this.instruccionesEjecucion = instruccionesEjecucion;
    }

    public Ejercicio(String nombre, String grupoMuscular, String instruccionesEjecucion) {
        this(0, nombre, grupoMuscular, instruccionesEjecucion);
    }

    public int getIdEjercicio() {
        return idEjercicio;
    }

    public String getNombre() {
        return nombre;
    }

    public String getGrupoMuscular() {
        return grupoMuscular;
    }

    public String getInstruccionesEjecucion() {
        return instruccionesEjecucion;
    }

    public String mostrarDetalles() {
        return "Ejercicio: " + nombre + "\nGrupo Muscular: " + grupoMuscular + "\n\nInstrucciones:\n" + instruccionesEjecucion;
    }
}