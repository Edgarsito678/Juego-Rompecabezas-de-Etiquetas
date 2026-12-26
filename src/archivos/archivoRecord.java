package archivos;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;

/**
 * Administra el mejor tiempo de cada nivel y los movimientos de esa partida.
 * Formato TXT: nivel;segundos;movimientos
 */
public class archivoRecord {
    private final File archivo;

    public archivoRecord(String ruta) {
        archivo = new File(ruta);
    }

    // CREA EL ARCHIVO VACIO SI TODAVIA NO EXISTE
    public void crearArchivo() throws IOException {
        if (!archivo.exists()) {
            archivo.createNewFile();
        }
    }

    public ArrayList<String> listarRecords() throws IOException {
        ArrayList<String> records = new ArrayList<>();
        if (!archivo.exists()) {
            return records;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";", -1);
                try {
                    if (datos.length != 3) {
                        throw new IllegalArgumentException();
                    }
                    validar(Integer.parseInt(datos[0]),
                            Integer.parseInt(datos[1]), Integer.parseInt(datos[2]));
                } catch (IllegalArgumentException ex) {
                    throw new IOException("Registro incorrecto: " + linea, ex);
                }
                records.add(linea);
            }
        }
        return records;
    }

    public String buscarPorNivel(int nivel) throws IOException {
        for (String record : listarRecords()) {
            if (record.startsWith(nivel + ";")) {
                return record;
            }
        }
        return null;
    }

    public synchronized boolean guardarRecord(int nivel, int segundos,
            int movimientos) throws IOException {
        validar(nivel, segundos, movimientos);
        ArrayList<String> records = listarRecords();
        String nuevo = nivel + ";" + segundos + ";" + movimientos;

        for (int i = 0; i < records.size(); i++) {
            String[] datos = records.get(i).split(";");
            if (Integer.parseInt(datos[0]) == nivel) {
                int anterior = Integer.parseInt(datos[1]);
                int movAnterior = Integer.parseInt(datos[2]);
                // Gana el menor tiempo; en empate, los menores movimientos.
                if (segundos > anterior
                        || (segundos == anterior && movimientos >= movAnterior)) {
                    return false;
                }
                records.set(i, nuevo);
                actualizarArchivo(records);
                return true;
            }
        }
        records.add(nuevo);
        actualizarArchivo(records);
        return true;
    }

    private void actualizarArchivo(ArrayList<String> records) throws IOException {
        File destino = archivo.getAbsoluteFile();
        File temporal = File.createTempFile("records-", ".tmp", destino.getParentFile());
        try {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(temporal))) {
                for (String record : records) {
                    bw.write(record);
                    bw.newLine();
                }
            }
            Files.move(temporal.toPath(), destino.toPath(),
                    StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temporal.toPath());
        }
    }

    private void validar(int nivel, int segundos, int movimientos) {
        if ((nivel != 4 && nivel != 6) || segundos < 0
                || movimientos < nivel * nivel) {
            throw new IllegalArgumentException("Datos del record incorrectos.");
        }
    }
}
