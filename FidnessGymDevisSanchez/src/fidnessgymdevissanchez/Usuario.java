package fidnessgymdevissanchez;

import java.util.ArrayList;
import java.util.List;

public class Usuario extends Persona {
    private static final long serialVersionUID = 1L;
    private int idUsuario;
    private List<Rutina> misRutinas;

    public Usuario(int idUsuario, String nombreUsuario, String contrasena) {
        super(nombreUsuario, contrasena);
        this.idUsuario = idUsuario;
        this.misRutinas = new ArrayList<>();
    }

    public Usuario(String nombreUsuario, String contrasena) {
        this(0, nombreUsuario, contrasena);
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public List<Rutina> getMisRutinas() {
        return misRutinas;
    }

    public void setMisRutinas(List<Rutina> misRutinas) {
        this.misRutinas = misRutinas;
    }

    public void agregarRutina(Rutina rutina) {
        this.misRutinas.add(rutina);
    }

    @Override
    public String mostrarDetalles() {
        return "Cliente: " + nombreUsuario + " | Rutinas registradas: " + misRutinas.size();
    }
}