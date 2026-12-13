package fidnessgymdevissanchez;

// Avance #3 - Solución Completa Cliente-Servidor con Redes (Sockets), Apache Derby y PDF
// Estudiante: Devis Sánchez Murillo
// Universidad Fidélitas
// Credenciales: Usuario: devis | Clave: 1234

import javax.swing.JOptionPane;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.List;

public class Main {
    private static final String HOST = "localhost";
    private static final int PUERTO = 5000;

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        try (Socket socket = new Socket(HOST, PUERTO);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {

            Usuario usuarioActual = null;

            // 1. Login vía Socket
            while (usuarioActual == null) {
                String user = JOptionPane.showInputDialog(null, "FIDNESS GYM (Conectado al Servidor)\nIngrese su usuario:", "Login", JOptionPane.QUESTION_MESSAGE);
                if (user == null) {
                    out.writeObject("SALIR");
                    out.flush();
                    System.exit(0);
                }
                String pass = JOptionPane.showInputDialog(null, "Ingrese su contraseña de Fidness:", "Login", JOptionPane.QUESTION_MESSAGE);
                if (pass == null) {
                    out.writeObject("SALIR");
                    out.flush();
                    System.exit(0);
                }

                out.writeObject("LOGIN");
                out.writeObject(user);
                out.writeObject(pass);
                out.flush();

                String respuesta = (String) in.readObject();
                if ("OK".equals(respuesta)) {
                    usuarioActual = (Usuario) in.readObject();
                    JOptionPane.showMessageDialog(null, "¡Hola, Bienvenido(a) " + usuarioActual.getNombreUsuario() + "!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    String errorMsg = (String) in.readObject();
                    JOptionPane.showMessageDialog(null, errorMsg, "Error de Autenticación", JOptionPane.ERROR_MESSAGE);
                }
            }

            // 2. Menú Principal
            boolean salir = false;
            while (!salir) {
                String[] opciones = {"Crear Rutina", "Ver Mis Rutinas", "Salir"};
                int seleccion = JOptionPane.showOptionDialog(null, "Menú Principal - Fidness Gym", "Seleccione una opción",
                        JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, opciones, opciones[0]);

                if (seleccion == 0) {
                    String nombreRutina = JOptionPane.showInputDialog(null, "Ingrese el nombre de la rutina (ej. Pecho y Biceps):", "Nueva Rutina", JOptionPane.QUESTION_MESSAGE);
                    if (nombreRutina != null && !nombreRutina.trim().isEmpty()) {
                        Rutina nuevaRutina = new Rutina(nombreRutina.trim());
                        boolean anadiendo = true;

                        while (anadiendo) {
                            String categoria = JOptionPane.showInputDialog(null, "Ingrese el grupo muscular a consultar (Biceps, Pecho, Triceps, Espalda, Pierna):", "Catálogo de Ejercicios", JOptionPane.QUESTION_MESSAGE);
                            if (categoria == null) break;

                            // Consultar catálogo al Servidor (BD Derby)
                            out.writeObject("FILTRAR");
                            out.writeObject(categoria);
                            out.flush();

                            List<Ejercicio> ejerciciosFiltrados = (List<Ejercicio>) in.readObject();

                            if (ejerciciosFiltrados.isEmpty()) {
                                JOptionPane.showMessageDialog(null, "No hay ejercicios para ese grupo muscular.", "Aviso", JOptionPane.WARNING_MESSAGE);
                            } else {
                                String[] nombresEjercicios = new String[ejerciciosFiltrados.size()];
                                for (int i = 0; i < ejerciciosFiltrados.size(); i++) {
                                    nombresEjercicios[i] = ejerciciosFiltrados.get(i).getNombre();
                                }

                                String ejercicioSeleccionado = (String) JOptionPane.showInputDialog(null, "Seleccione un ejercicio para ver detalles y agregar:",
                                        "Ejercicios de " + categoria, JOptionPane.QUESTION_MESSAGE, null, nombresEjercicios, nombresEjercicios[0]);

                                if (ejercicioSeleccionado != null) {
                                    Ejercicio ejercicioObj = null;
                                    for (Ejercicio e : ejerciciosFiltrados) {
                                        if (e.getNombre().equals(ejercicioSeleccionado)) {
                                            ejercicioObj = e;
                                            break;
                                        }
                                    }

                                    if (ejercicioObj != null) {
                                        int opcionEjercicio = JOptionPane.showConfirmDialog(null, ejercicioObj.mostrarDetalles() + "\n\n¿Desea agregar este ejercicio a su rutina?",
                                                "Detalle de Ejercicio", JOptionPane.YES_NO_OPTION);

                                        if (opcionEjercicio == JOptionPane.YES_OPTION) {
                                            nuevaRutina.agregarEjercicio(ejercicioObj);
                                            JOptionPane.showMessageDialog(null, "Ejercicio agregado exitosamente a la rutina.", "Confirmación", JOptionPane.INFORMATION_MESSAGE);
                                        }
                                    }
                                }
                            }

                            int continuar = JOptionPane.showConfirmDialog(null, "¿Desea agregar más ejercicios a esta rutina?", "Continuar", JOptionPane.YES_NO_OPTION);
                            if (continuar == JOptionPane.NO_OPTION) {
                                anadiendo = false;
                            }
                        }

                        if (!nuevaRutina.getListaEjercicios().isEmpty()) {
                            // Guardar rutina en BD vía Servidor
                            out.writeObject("GUARDAR_RUTINA");
                            out.writeInt(usuarioActual.getIdUsuario());
                            out.writeObject(nuevaRutina);
                            out.flush();

                            String resGuardado = (String) in.readObject();
                            if ("OK".equals(resGuardado)) {
                                Rutina rutinaGuardada = (Rutina) in.readObject();
                                usuarioActual.agregarRutina(rutinaGuardada);

                                // Exportar PDF real si tiene >= 4 ejercicios (HU 4)
                                if (rutinaGuardada.getListaEjercicios().size() >= 4) {
                                    String rutaPDF = GeneradorPDF.exportarRutinaPDF(usuarioActual, rutinaGuardada);
                                    JOptionPane.showMessageDialog(null,
                                            "Rutina guardada en BD con " + rutinaGuardada.getListaEjercicios().size() + " ejercicios.\n" +
                                            "PDF generado exitosamente en:\n" + rutaPDF,
                                            "Exportar PDF", JOptionPane.INFORMATION_MESSAGE);
                                } else {
                                    JOptionPane.showMessageDialog(null,
                                            "Rutina guardada en BD con éxito (" + rutinaGuardada.getListaEjercicios().size() + " ejercicios).\n" +
                                            "(Nota: Se requieren al menos 4 ejercicios para exportar a PDF).",
                                            "Guardado", JOptionPane.INFORMATION_MESSAGE);
                                }
                            } else {
                                String err = (String) in.readObject();
                                JOptionPane.showMessageDialog(null, err, "Error", JOptionPane.ERROR_MESSAGE);
                            }
                        }
                    }
                } else if (seleccion == 1) {
                    // Consultar rutinas actualizadas desde BD vía Servidor
                    out.writeObject("VER_RUTINAS");
                    out.writeInt(usuarioActual.getIdUsuario());
                    out.flush();

                    List<Rutina> rutinasBD = (List<Rutina>) in.readObject();
                    usuarioActual.setMisRutinas(rutinasBD);

                    if (rutinasBD.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No tiene rutinas registradas en la base de datos.", "Mis Rutinas", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        StringBuilder sb = new StringBuilder();
                        for (Rutina r : rutinasBD) {
                            sb.append(r.mostrarDetalles()).append("\n\n");
                        }
                        JOptionPane.showMessageDialog(null, sb.toString(), "Mis Rutinas Guardadas (BD)", JOptionPane.INFORMATION_MESSAGE);
                    }
                } else {
                    out.writeObject("SALIR");
                    out.flush();
                    salir = true;
                }
            }
            JOptionPane.showMessageDialog(null, "Gracias por usar Fidness Gym.", "Despedida", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    "No se pudo conectar con el Servidor Fidness Gym.\nAsegúrese de ejecutar primero la clase Servidor.java.\nDetalle: " + e.getMessage(),
                    "Error de Red", JOptionPane.ERROR_MESSAGE);
        }
    }
}