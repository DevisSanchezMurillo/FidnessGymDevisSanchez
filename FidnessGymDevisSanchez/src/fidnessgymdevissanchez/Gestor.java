package fidnessgymdevissanchez;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Gestor {

    public Gestor() {
        ConexionBD.inicializarBaseDatos();
        precargarEjercicios();
    }

    public void precargarEjercicios() {
        try (Connection conn = ConexionBD.obtenerConexion()) {
            // Precargar usuarios si la tabla está vacía
            try (Statement st = conn.createStatement();
                 ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM USUARIOS")) {
                if (rs.next() && rs.getInt(1) == 0) {
                    String sqlUser = "INSERT INTO USUARIOS (NOMBRE_USUARIO, CONTRASENA) VALUES (?, ?)";
                    try (PreparedStatement ps = conn.prepareStatement(sqlUser)) {
                        ps.setString(1, "devis");
                        ps.setString(2, "1234");
                        ps.executeUpdate();

                        ps.setString(1, "cliente");
                        ps.setString(2, "admin");
                        ps.executeUpdate();
                    }
                }
            }

            // Precargar catálogo de ejercicios (6 por cada grupo muscular)
            try (Statement st = conn.createStatement();
                 ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM EJERCICIOS")) {
                if (rs.next() && rs.getInt(1) == 0) {
                    String sqlEj = "INSERT INTO EJERCICIOS (NOMBRE, GRUPO_MUSCULAR, INSTRUCCIONES) VALUES (?, ?, ?)";
                    try (PreparedStatement ps = conn.prepareStatement(sqlEj)) {
                        // --- BICEPS (6) ---
                        insertarEjercicioInicial(ps, "Curl de Bicep Mancuerna", "Biceps", "1- Toma las mancuernas\n2- Codos pegados al torso\n3- Baja en 3 seg y sube en 1");
                        insertarEjercicioInicial(ps, "Curl Bicep Polea", "Biceps", "1- Ajusta la polea baja\n2- Manten la postura firme al flexionar\n3- Controla el regreso");
                        insertarEjercicioInicial(ps, "Curl Martillo", "Biceps", "1- Sujeta las mancuernas con agarre neutro\n2- Sube sin balancear el torso\n3- Desciende controlado");
                        insertarEjercicioInicial(ps, "Curl Banco Scott", "Biceps", "1- Apoya los brazos en el predicador\n2- Extiende casi por completo\n3- Flexiona apretando el bicep arriba");
                        insertarEjercicioInicial(ps, "Curl con Barra Z", "Biceps", "1- Agarre ancho a la altura de los hombros\n2- Sube la barra hasta el pecho\n3- Baja en 3 segundos");
                        insertarEjercicioInicial(ps, "Curl Concentrado", "Biceps", "1- Apoya el codo en la cara interna del muslo\n2- Flexiona la mancuerna hacia el hombro\n3- Controla la bajada");

                        // --- PECHO (6) ---
                        insertarEjercicioInicial(ps, "Press Banca", "Pecho", "1- Acuestate en el banco plano\n2- Baja la barra controlada al pecho\n3- Empuja explosivo hacia arriba");
                        insertarEjercicioInicial(ps, "Press Banca Inclinada", "Pecho", "1- Ajusta el banco a 30 grados\n2- Baja la barra a la parte superior del pecho\n3- Ejecuta el press controlado");
                        insertarEjercicioInicial(ps, "Peck Deck (Mariposa)", "Pecho", "1- Ajusta el asiento a la altura del pecho\n2- Junta los brazos al centro\n3- Regresa abriendo suavemente");
                        insertarEjercicioInicial(ps, "Press Bajo Polea (Cruce)", "Pecho", "1- Colocate en medio de las poleas altas\n2- Lleva los agarres hacia abajo y al centro\n3- Manten 1 seg la contraccion");
                        insertarEjercicioInicial(ps, "Aperturas con Mancuernas", "Pecho", "1- Acuestate en banco plano con leve flexion de codos\n2- Abre los brazos hasta sentir estiramiento\n3- Cierra arriba");
                        insertarEjercicioInicial(ps, "Fondos en Paralelas (Pecho)", "Pecho", "1- Inclina ligeramente el torso hacia adelante\n2- Baja hasta que los hombros pasen los codos\n3- Empuja hasta extender");

                        // --- TRICEPS (6) ---
                        insertarEjercicioInicial(ps, "Press Frances", "Triceps", "1- Acuestate con barra EZ\n2- Flexiona los codos bajando hacia la frente\n3- Extiende sin abrir los codos");
                        insertarEjercicioInicial(ps, "Extension de Triceps en Polea", "Triceps", "1- Sujeta la barra recta en polea alta\n2- Pega los codos al costado\n3- Empuja hasta extender por completo");
                        insertarEjercicioInicial(ps, "Extension con Cuerda Polea", "Triceps", "1- Toma la cuerda en polea alta\n2- Extiende hacia abajo separando las puntas al final\n3- Sube controlado");
                        insertarEjercicioInicial(ps, "Copa a Dos Manos", "Triceps", "1- Sujeta una mancuerna por encima de la cabeza\n2- Baja detras de la nuca flexionando codos\n3- Extiende arriba");
                        insertarEjercicioInicial(ps, "Patada de Triceps Mancuerna", "Triceps", "1- Inclina el torso paralelo al suelo\n2- Manten el codo fijo arriba\n3- Extiende el antebrazo hacia atras");
                        insertarEjercicioInicial(ps, "Fondos entre Bancos", "Triceps", "1- Apoya las manos en el borde del banco\n2- Baja la cadera verticalmente\n3- Empuja con los triceps hasta subir");

                        // --- ESPALDA (6) ---
                        insertarEjercicioInicial(ps, "Jalon al Pecho", "Espalda", "1- Toma la barra polea alta con agarre amplio\n2- Baja la barra hacia el pecho arqueando levemente la espalda\n3- Sube controlado");
                        insertarEjercicioInicial(ps, "Remo con Barra", "Espalda", "1- Inclina el torso a 45 grados con espalda recta\n2- Lleva la barra hacia el abdomen\n3- Baja sin encorvar");
                        insertarEjercicioInicial(ps, "Remo Gironda (Polea Baja)", "Espalda", "1- Sientate con la espalda erguida\n2- Tira del agarre estrecho hacia el ombligo\n3- Junta las escapulas");
                        insertarEjercicioInicial(ps, "Remo Unilateral Mancuerna", "Espalda", "1- Apoya una rodilla y mano en el banco\n2- Tira de la mancuerna hacia la cadera\n3- Desciende estirando el dorsal");
                        insertarEjercicioInicial(ps, "Pull Over en Polea Alta", "Espalda", "1- Toma la barra con brazos casi extendidos\n2- Baja la barra en arco hasta los muslos\n3- Regresa controlando la tension");
                        insertarEjercicioInicial(ps, "Dominadas Pronas", "Espalda", "1- Cuelgate de la barra con agarre abierto\n2- Sube hasta pasar la barbilla sobre la barra\n3- Baja completamente");

                        // --- PIERNA (6) ---
                        insertarEjercicioInicial(ps, "Prensa de Pierna", "Pierna", "1- Coloca los pies al ancho de hombros en la plataforma\n2- Desciende de forma controlada a 90 grados\n3- Empuja sin bloquear rodillas");
                        insertarEjercicioInicial(ps, "Sentadilla Libre con Barra", "Pierna", "1- Apoya la barra sobre los trapecios\n2- Baja llevando la cadera atras y abajo\n3- Sube manteniendo el core firme");
                        insertarEjercicioInicial(ps, "Extension de Cuadriceps", "Pierna", "1- Ajusta el rodillo sobre los tobillos\n2- Extiende las piernas hasta quedar paralelas al suelo\n3- Baja en 3 segundos");
                        insertarEjercicioInicial(ps, "Curl Femoral Tumbado", "Pierna", "1- Acuestate boca abajo en la maquina\n2- Flexiona las rodillas llevando el rodillo hacia los gluteos\n3- Desciende lento");
                        insertarEjercicioInicial(ps, "Peso Muerto Rumano", "Pierna", "1- Sujeta la barra con rodillas semiflexionadas\n2- Baja deslizando la barra pegada a las piernas\n3- Sube contrayendo gluteos e isquios");
                        insertarEjercicioInicial(ps, "Zancadas con Mancuernas", "Pierna", "1- Da un paso largo hacia adelante\n2- Baja hasta que ambas rodillas formen 90 grados\n3- Impulsate para volver");
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al precargar datos en Derby: " + e.getMessage());
        }
    }

    private void insertarEjercicioInicial(PreparedStatement ps, String nombre, String grupo, String inst) throws SQLException {
        ps.setString(1, nombre);
        ps.setString(2, grupo);
        ps.setString(3, inst);
        ps.executeUpdate();
    }

    public Usuario autenticar(String user, String pass) throws Exception {
        if (user == null || user.trim().isEmpty() || pass == null || pass.trim().isEmpty()) {
            throw new IllegalArgumentException("El usuario y la contraseña no pueden estar vacíos.");
        }
        String sql = "SELECT ID_USUARIO, NOMBRE_USUARIO, CONTRASENA FROM USUARIOS WHERE LOWER(NOMBRE_USUARIO) = LOWER(?) AND CONTRASENA = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.trim());
            ps.setString(2, pass.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario u = new Usuario(
                        rs.getInt("ID_USUARIO"),
                        rs.getString("NOMBRE_USUARIO"),
                        rs.getString("CONTRASENA")
                    );
                    u.setMisRutinas(obtenerRutinasUsuario(u.getIdUsuario()));
                    return u;
                }
            }
        }
        throw new Exception("Credenciales incorrectas. Acceso denegado.");
    }

    public List<Ejercicio> filtrarPorGrupoMuscular(String categoria) {
        List<Ejercicio> filtrados = new ArrayList<>();
        String sql = "SELECT ID_EJERCICIO, NOMBRE, GRUPO_MUSCULAR, INSTRUCCIONES FROM EJERCICIOS WHERE LOWER(GRUPO_MUSCULAR) = LOWER(?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, categoria.trim());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    filtrados.add(new Ejercicio(
                        rs.getInt("ID_EJERCICIO"),
                        rs.getString("NOMBRE"),
                        rs.getString("GRUPO_MUSCULAR"),
                        rs.getString("INSTRUCCIONES")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error filtrando ejercicios: " + e.getMessage());
        }
        return filtrados;
    }

    public void guardarRutina(int idUsuario, Rutina rutina) throws SQLException {
        String sqlRutina = "INSERT INTO RUTINAS (NOMBRE_RUTINA, FECHA_CREADO, ID_USUARIO) VALUES (?, ?, ?)";
        String sqlDetalle = "INSERT INTO RUTINA_EJERCICIOS (ID_RUTINA, ID_EJERCICIO) VALUES (?, ?)";

        try (Connection conn = ConexionBD.obtenerConexion()) {
            conn.setAutoCommit(false);
            try (PreparedStatement psRutina = conn.prepareStatement(sqlRutina, Statement.RETURN_GENERATED_KEYS)) {
                psRutina.setString(1, rutina.getNombreRutina());
                psRutina.setDate(2, Date.valueOf(rutina.getFechaCreado()));
                psRutina.setInt(3, idUsuario);
                psRutina.executeUpdate();

                int idRutinaGenerado = 0;
                try (ResultSet keys = psRutina.getGeneratedKeys()) {
                    if (keys.next()) {
                        idRutinaGenerado = keys.getInt(1);
                        rutina.setIdRutina(idRutinaGenerado);
                    }
                }

                try (PreparedStatement psDetalle = conn.prepareStatement(sqlDetalle)) {
                    for (Ejercicio ej : rutina.getListaEjercicios()) {
                        psDetalle.setInt(1, idRutinaGenerado);
                        psDetalle.setInt(2, ej.getIdEjercicio());
                        psDetalle.addBatch();
                    }
                    psDetalle.executeBatch();
                }
                conn.commit();
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            }
        }
    }

    public List<Rutina> obtenerRutinasUsuario(int idUsuario) {
        List<Rutina> rutinas = new ArrayList<>();
        String sqlRutinas = "SELECT ID_RUTINA, NOMBRE_RUTINA, FECHA_CREADO FROM RUTINAS WHERE ID_USUARIO = ?";
        String sqlEjercicios = "SELECT E.ID_EJERCICIO, E.NOMBRE, E.GRUPO_MUSCULAR, E.INSTRUCCIONES " +
                               "FROM EJERCICIOS E INNER JOIN RUTINA_EJERCICIOS RE ON E.ID_EJERCICIO = RE.ID_EJERCICIO " +
                               "WHERE RE.ID_RUTINA = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement psR = conn.prepareStatement(sqlRutinas)) {
            psR.setInt(1, idUsuario);
            try (ResultSet rsR = psR.executeQuery()) {
                while (rsR.next()) {
                    Rutina r = new Rutina(
                        rsR.getInt("ID_RUTINA"),
                        rsR.getString("NOMBRE_RUTINA"),
                        rsR.getDate("FECHA_CREADO").toLocalDate()
                    );

                    try (PreparedStatement psE = conn.prepareStatement(sqlEjercicios)) {
                        psE.setInt(1, r.getIdRutina());
                        try (ResultSet rsE = psE.executeQuery()) {
                            while (rsE.next()) {
                                r.agregarEjercicio(new Ejercicio(
                                    rsE.getInt("ID_EJERCICIO"),
                                    rsE.getString("NOMBRE"),
                                    rsE.getString("GRUPO_MUSCULAR"),
                                    rsE.getString("INSTRUCCIONES")
                                ));
                            }
                        }
                    }
                    rutinas.add(r);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error consultando rutinas: " + e.getMessage());
        }
        return rutinas;
    }
}