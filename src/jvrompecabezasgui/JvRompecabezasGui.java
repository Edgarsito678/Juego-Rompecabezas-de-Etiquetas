package jvrompecabezasgui;

import jvrompecabezasgui.jFrames.jfrmInicio;
import archivos.archivoRecord;
import java.io.IOException;
import javax.swing.JOptionPane;

public class JvRompecabezasGui {

    public static void main(String[] args) {
      archivoRecord objArchivo = new archivoRecord("records.txt");
      try {
          objArchivo.crearArchivo();
      } catch (IOException ex) {
          JOptionPane.showMessageDialog(null, "No se pudo crear records.txt: " + ex.getMessage());
      }
      jfrmInicio objFrm = new jfrmInicio();
      objFrm.setVisible(true);
      
    }
    
}
