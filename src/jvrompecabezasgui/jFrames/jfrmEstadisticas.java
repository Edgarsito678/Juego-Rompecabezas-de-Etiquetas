package jvrompecabezasgui.jFrames;

import archivos.archivoRecord;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.io.IOException;
import java.net.URL;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class jfrmEstadisticas extends javax.swing.JFrame {

    // OBJETO DE LA CLASE ARCHIVO
    private archivoRecord objArchivo;

    // LABELS
    private JLabel jlblFondo;
    private JLabel jlblTitulo;
    private JLabel jlblTiempo4x4;
    private JLabel jlblMovimientos4x4;
    private JLabel jlblTiempo6x6;
    private JLabel jlblMovimientos6x6;
    private JLabel jlblMensaje;

    // PANELES Y BOTÓN
    private JPanel jpnl4x4;
    private JPanel jpnl6x6;
    private JButton jbtnVolveralMenu;

    public jfrmEstadisticas() {
        initComponents();
        getContentPane().setLayout(null);
        objArchivo = new archivoRecord("records.txt");
        crearObjetosGraficos();
        cargarEstadisticas();
    }

    public void mostrarImagen(JLabel imagenFondo, String urlImg) {
        URL urlImagen = this.getClass().getResource(urlImg);
        ImageIcon imgL = new ImageIcon(urlImagen);
        Icon imagen = new ImageIcon(imgL.getImage().getScaledInstance(
                imagenFondo.getWidth(), imagenFondo.getHeight(),
                Image.SCALE_DEFAULT));
        imagenFondo.setIcon(imagen);
        this.repaint();
    }

    public void crearObjetosGraficos() {
        // FONDO
        jlblFondo = new JLabel();
        jlblFondo.setBounds(0, 0, 1370, 700);
        mostrarImagen(jlblFondo, "/imagenes/estadisticas/fondo.jpeg");
        getContentPane().add(jlblFondo);

        // TITULO
        jlblTitulo = new JLabel("ESTADÍSTICAS", SwingConstants.CENTER);
        jlblTitulo.setBounds(350, 40, 670, 80);
        jlblTitulo.setFont(new Font("OCR A Extended", Font.BOLD, 42));
        jlblTitulo.setForeground(new Color(255, 241, 72));
        getContentPane().add(jlblTitulo);
        getContentPane().setComponentZOrder(jlblTitulo, 0);

        // ESTADISTICAS DEL NIVEL 4X4
        jpnl4x4 = new JPanel(null);
        jpnl4x4.setBounds(220, 175, 440, 360);
        jpnl4x4.setBackground(new Color(67, 34, 115));
        jpnl4x4.setBorder(BorderFactory.createLineBorder(new Color(161, 115, 225), 4));
        getContentPane().add(jpnl4x4);
        getContentPane().setComponentZOrder(jpnl4x4, 0);

        crearEtiqueta(jpnl4x4, "NIVEL 4X4", 30, 20, 380, 60, 32);
        crearEtiqueta(jpnl4x4, "MEJOR TIEMPO", 30, 105, 380, 40, 22);
        jlblTiempo4x4 = crearEtiqueta(jpnl4x4, "--:--", 30, 145, 380, 65, 42);
        crearEtiqueta(jpnl4x4, "MOVIMIENTOS", 30, 230, 380, 40, 22);
        jlblMovimientos4x4 = crearEtiqueta(jpnl4x4, "--", 30, 270, 380, 65, 36);

        // ESTADISTICAS DEL NIVEL 6X6
        jpnl6x6 = new JPanel(null);
        jpnl6x6.setBounds(710, 175, 440, 360);
        jpnl6x6.setBackground(new Color(67, 34, 115));
        jpnl6x6.setBorder(BorderFactory.createLineBorder(new Color(161, 115, 225), 4));
        getContentPane().add(jpnl6x6);
        getContentPane().setComponentZOrder(jpnl6x6, 0);

        crearEtiqueta(jpnl6x6, "NIVEL 6X6", 30, 20, 380, 60, 32);
        crearEtiqueta(jpnl6x6, "MEJOR TIEMPO", 30, 105, 380, 40, 22);
        jlblTiempo6x6 = crearEtiqueta(jpnl6x6, "--:--", 30, 145, 380, 65, 42);
        crearEtiqueta(jpnl6x6, "MOVIMIENTOS", 30, 230, 380, 40, 22);
        jlblMovimientos6x6 = crearEtiqueta(jpnl6x6, "--", 30, 270, 380, 65, 36);

        // MENSAJE
        jlblMensaje = new JLabel("", SwingConstants.CENTER);
        jlblMensaje.setBounds(160, 550, 1050, 60);
        jlblMensaje.setFont(new Font("OCR A Extended", Font.BOLD, 18));
        jlblMensaje.setForeground(Color.WHITE);
        getContentPane().add(jlblMensaje);
        getContentPane().setComponentZOrder(jlblMensaje, 0);

        // BOTON VOLVER AL MENU
        jbtnVolveralMenu = new JButton();
        jbtnVolveralMenu.setBounds(36, 38, 204, 43);
        ImageIcon iconVolveralMenu = new ImageIcon(getClass().getResource(
                "/imagenes/estadisticas/VolveralMenu.jpeg"));
        Image imagenVolveralMenuEscalada = iconVolveralMenu.getImage()
                .getScaledInstance(200, 50, Image.SCALE_SMOOTH);
        jbtnVolveralMenu.setIcon(new ImageIcon(imagenVolveralMenuEscalada));
        jbtnVolveralMenu.setOpaque(false);
        jbtnVolveralMenu.setContentAreaFilled(false);
        jbtnVolveralMenu.setBorderPainted(false);
        jbtnVolveralMenu.setFocusPainted(false);
        jbtnVolveralMenu.setCursor(new Cursor(Cursor.HAND_CURSOR));
        getContentPane().add(jbtnVolveralMenu);
        getContentPane().setComponentZOrder(jbtnVolveralMenu, 0);

        // EVENTO CLICK DEL BOTON VOLVER AL MENU
        jbtnVolveralMenu.addActionListener(e -> {
            jfrmInicio objFrm = new jfrmInicio();
            objFrm.setVisible(true);
            this.dispose();
        });

        getContentPane().setPreferredSize(new Dimension(1370, 700));
        pack();
        setLocationRelativeTo(null);
    }

    // CREAR ETIQUETAS DE LOS PANELES
    private JLabel crearEtiqueta(JPanel panel, String texto, int x, int y,
            int ancho, int alto, int tamanio) {
        JLabel etiqueta = new JLabel(texto, SwingConstants.CENTER);
        etiqueta.setBounds(x, y, ancho, alto);
        etiqueta.setFont(new Font("OCR A Extended", Font.BOLD, tamanio));
        etiqueta.setForeground(new Color(255, 241, 72));
        panel.add(etiqueta);
        return etiqueta;
    }

    // LEER LOS RECORDS DEL ARCHIVO
    public void cargarEstadisticas() {
        try {
            String record4x4 = objArchivo.buscarPorNivel(4);
            String record6x6 = objArchivo.buscarPorNivel(6);

            if (record4x4 != null) {
                String[] datos = record4x4.split(";");
                jlblTiempo4x4.setText(formatoTiempo(Integer.parseInt(datos[1])));
                jlblMovimientos4x4.setText(datos[2]);
            }
            if (record6x6 != null) {
                String[] datos = record6x6.split(";");
                jlblTiempo6x6.setText(formatoTiempo(Integer.parseInt(datos[1])));
                jlblMovimientos6x6.setText(datos[2]);
            }
            if (record4x4 == null && record6x6 == null) {
                jlblMensaje.setText("AÚN NO HAY RÉCORDS REGISTRADOS");
            } else if (record4x4 == null || record6x6 == null) {
                jlblMensaje.setText("LOS GUIONES INDICAN UN NIVEL SIN RÉCORD");
            }
        } catch (IOException ex) {
            jlblMensaje.setText("NO SE PUDIERON LEER LOS RÉCORDS");
        }
    }

    // CONVERTIR SEGUNDOS A MINUTOS Y SEGUNDOS
    private String formatoTiempo(int segundos) {
        return String.format("%02d:%02d", segundos / 60, segundos % 60);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );
        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new jfrmEstadisticas().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
