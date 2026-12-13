package fidnessgymdevissanchez;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Rutina implements Serializable {
    private static final long serialVersionUID = 1L;
    private int idRutina;
    private String nombreRutina;
    private List<Ejercicio> listaEjercicios;
    private LocalDate fechaCreado;

    public Rutina(String nombreRutina) {
        this.nombreRutina = nombreRutina;
        this.listaEjercicios = new ArrayList<>();
        this.fechaCreado = LocalDate.now();
    }

    public Rutina(int idRutina, String nombreRutina, LocalDate fechaCreado) {
        this.idRutina = idRutina;
        this.nombreRutina = nombreRutina;
        this.listaEjercicios = new ArrayList<>();
        this.fechaCreado = fechaCreado;
    }

    public int getIdRutina() {
        return idRutina;
    }

    public void setIdRutina(int idRutina) {
        this.idRutina = idRutina;
    }

    public String getNombreRutina() {
        return nombreRutina;
    }

    public List<Ejercicio> getListaEjercicios() {
        return listaEjercicios;
    }

    public LocalDate getFechaCreado() {
        return fechaCreado;
    }

    public void agregarEjercicio(Ejercicio ejercicio) {
        this.listaEjercicios.add(ejercicio);
    }

    public String mostrarDetalles() {
        StringBuilder sb = new StringBuilder();
        sb.append("Rutina: ").append(nombreRutina).append("\nFecha: ").append(fechaCreado).append("\nEjercicios:\n");
        for (int i = 0; i < listaEjercicios.size(); i++) {
            sb.append((i + 1)).append(". ").append(listaEjercicios.get(i).getNombre())
              .append(" (").append(listaEjercicios.get(i).getGrupoMuscular()).append(")\n");
        }
        return sb.toString();
    }
}