package fidnessgymdevissanchez;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class GeneradorPDF {

    public static String exportarRutinaPDF(Usuario usuario, Rutina rutina) throws IOException {
        String nombreLimpio = rutina.getNombreRutina().replaceAll("[^a-zA-Z0-9_-]", "_");
        String nombreArchivo = "Rutina_" + usuario.getNombreUsuario() + "_" + nombreLimpio + ".pdf";
        File archivo = new File(nombreArchivo);

        List<String> lineas = new ArrayList<>();
        lineas.add("FIDNESS GYM - PLAN DE ENTRENAMIENTO");
        lineas.add("==========================================");
        lineas.add("Cliente: " + limpiarTexto(usuario.getNombreUsuario()));
        lineas.add("Rutina: " + limpiarTexto(rutina.getNombreRutina()));
        lineas.add("Fecha de creacion: " + rutina.getFechaCreado());
        lineas.add("------------------------------------------");
        lineas.add("EJERCICIOS INCLUIDOS:");
        lineas.add("");

        int num = 1;
        for (Ejercicio ej : rutina.getListaEjercicios()) {
            lineas.add(num + ". " + limpiarTexto(ej.getNombre()) + " [" + limpiarTexto(ej.getGrupoMuscular()) + "]");
            for (String instLinea : ej.getInstruccionesEjecucion().split("\n")) {
                lineas.add("    " + limpiarTexto(instLinea));
            }
            lineas.add("");
            num++;
        }

        escribirPDF(archivo, lineas);
        return archivo.getAbsolutePath();
    }

    private static String limpiarTexto(String texto) {
        return texto.replace("á", "a").replace("é", "e").replace("í", "i")
                    .replace("ó", "o").replace("ú", "u").replace("ñ", "n")
                    .replace("Á", "A").replace("É", "E").replace("Í", "I")
                    .replace("Ó", "O").replace("Ú", "U").replace("Ñ", "N")
                    .replace("(", "[").replace(")", "]");
    }

    private static void escribirPDF(File archivo, List<String> lineas) throws IOException {
        StringBuilder contenido = new StringBuilder();
        contenido.append("BT\n/F1 12 Tf\n50 750 Td\n16 TL\n");
        for (String linea : lineas) {
            contenido.append("(").append(linea).append(") Tj\nT*\n");
        }
        contenido.append("ET\n");
        byte[] streamBytes = contenido.toString().getBytes(StandardCharsets.ISO_8859_1);

        List<Integer> offsets = new ArrayList<>();
        StringBuilder pdf = new StringBuilder();
        pdf.append("%PDF-1.4\n");

        offsets.add(pdf.length());
        pdf.append("1 0 obj\n<< /Type /Catalog /Pages 2 0 R >>\nendobj\n");

        offsets.add(pdf.length());
        pdf.append("2 0 obj\n<< /Type /Pages /Kids [3 0 R] /Count 1 >>\nendobj\n");

        offsets.add(pdf.length());
        pdf.append("3 0 obj\n<< /Type /Page /Parent 2 0 R /Resources << /Font << /F1 4 0 R >> >> /MediaBox [0 0 612 792] /Contents 5 0 R >>\nendobj\n");

        offsets.add(pdf.length());
        pdf.append("4 0 obj\n<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica >>\nendobj\n");

        offsets.add(pdf.length());
        pdf.append("5 0 obj\n<< /Length ").append(streamBytes.length).append(" >>\nstream\n");
        pdf.append(new String(streamBytes, StandardCharsets.ISO_8859_1));
        pdf.append("endstream\nendobj\n");

        int xrefPos = pdf.length();
        pdf.append("xref\n0 6\n");
        pdf.append("0000000000 65535 f \n");
        for (int off : offsets) {
            pdf.append(String.format("%010d 00000 n \n", off));
        }
        pdf.append("trailer\n<< /Size 6 /Root 1 0 R >>\nstartxref\n").append(xrefPos).append("\n%%EOF");

        try (FileOutputStream fos = new FileOutputStream(archivo)) {
            fos.write(pdf.toString().getBytes(StandardCharsets.ISO_8859_1));
        }
    }
}
