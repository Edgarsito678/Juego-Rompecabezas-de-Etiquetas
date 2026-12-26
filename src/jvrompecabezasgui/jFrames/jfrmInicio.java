package jvrompecabezasgui.jFrames;

import java.awt.BorderLayout;
import javax.swing.JLabel;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.net.URL;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;

public class jfrmInicio extends javax.swing.JFrame {
    
    //LABELS
    private JLabel jlblTitulo;
    private JLabel jlblFondo;
    //BOTONES
    private JButton jbtnPlay;
    private JButton jbtnInstrucciones;
    private JButton jbtnSalir;
    private JButton jbtnAcercadelEquipo;
    private JButton jbtnEstadisticas;
  
    public jfrmInicio() {
        initComponents();
        //CREACION DEL OBJETO PRINCIPAL
        crearObjetosGraficos();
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
    // ==========================================
    // JLABEL / FONDO
    // ==========================================
    jlblFondo = new JLabel();
    // Asigna el tamaño inicial que ocupará el fondo
    jlblFondo.setSize(1370, 700);
    jlblFondo.setPreferredSize(new Dimension(1370, 700)); 
    mostrarImagen(jlblFondo, "/imagenes/inicio/inicio.jpeg");
    getContentPane().add(jlblFondo, BorderLayout.CENTER);
    
    // ==========================================
    // TITULO
    // ==========================================
    jlblTitulo = new JLabel("PUZZLE");
    jlblTitulo.setBounds(150, 100, 450, 400); 
    jlblTitulo.setFont(new Font("OCR A Extended", Font.BOLD, 80));
    jlblTitulo.setForeground(new Color(255, 255, 255));
    // Lo agregamos a la ventana
    getContentPane().add(jlblTitulo);
    // Forzamos a que el título se dibuje en la capa superior (encima del fondo)
    getContentPane().setComponentZOrder(jlblTitulo, 0);
    
    // =========================================================
    // BOTÓN INICIAR
    // =========================================================
    jbtnPlay = new JButton();
    jbtnPlay.setBounds (170, 350, 260, 30);
     // Cargar y ajustar la imagen al tamaño exacto del botón 
    ImageIcon iconPlay = new ImageIcon(getClass().getResource("/imagenes/inicio/play.jpeg"));
    Image imagenPlayEscalada = iconPlay.getImage().getScaledInstance(260, 60, Image.SCALE_SMOOTH);
    jbtnPlay.setIcon(new ImageIcon (imagenPlayEscalada));
    // Quitar fondo y bordes para que solo se vea tu imagen
    jbtnPlay.setOpaque(false);
    jbtnPlay.setContentAreaFilled(false);
    jbtnPlay.setBorderPainted(false);
    jbtnPlay.setFocusPainted(false);
    jbtnPlay.setCursor(new Cursor(Cursor.HAND_CURSOR)); // <-- Cambia el cursor a mano
    getContentPane().add(jbtnPlay);
    getContentPane().setComponentZOrder (jbtnPlay, 0);
    
    // =========================================================
    // EVENTO CLICK DEL BOTON INICIAR
    // =========================================================
    jbtnPlay.addActionListener(e ->{
       jfrmSeleccion objFrm = new jfrmSeleccion();
       objFrm.setVisible(true);
       this.dispose();
    });
    
    // =========================================================
    // BOTÓN INSTRUCCIONES
    // =========================================================
    jbtnInstrucciones = new JButton ();
    jbtnInstrucciones.setBounds (170, 400, 260, 30);
    // Cargar y ajustar la imagen al tamaño exacto del botón 
    ImageIcon iconoInstrucciones = new ImageIcon(getClass().getResource("/imagenes/inicio/instrucciones.jpeg"));
    Image imagenInstruccionesEscalada = iconoInstrucciones.getImage().getScaledInstance(260, 60, Image.SCALE_SMOOTH);
    jbtnInstrucciones.setIcon(new ImageIcon(imagenInstruccionesEscalada));
    // Quitar fondo y bordes para que solo se vea tu imagen
    jbtnInstrucciones.setOpaque(false);
    jbtnInstrucciones.setContentAreaFilled(false);
    jbtnInstrucciones.setBorderPainted(false);
    jbtnInstrucciones.setFocusPainted(false);
    getContentPane(). add (jbtnInstrucciones);
    getContentPane(). setComponentZOrder (jbtnInstrucciones, 0);
    jbtnInstrucciones.setCursor(new Cursor(Cursor.HAND_CURSOR)); // <-- Cambia el cursor a mano
    
    // =========================================================
    // EVENTO CLICK DEL BOTON INSTRUCCIONES
    // =========================================================
    jbtnInstrucciones.addActionListener(e ->{
       jfrmInstrucciones objFrm = new jfrmInstrucciones();
       objFrm.setVisible(true);
       this.dispose();
    });
    
    // =========================================================
    // BOTÓN SALIR
    // =========================================================
    jbtnSalir = new JButton();
    jbtnSalir.setBounds(170, 450, 260, 30);
    // Cargar y ajustar la imagen al tamaño exacto del botón 
    ImageIcon iconoOriginal = new ImageIcon(getClass().getResource("/imagenes/inicio/salir.jpeg"));
    Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(260,50, Image.SCALE_SMOOTH);
    jbtnSalir.setIcon(new ImageIcon(imagenEscalada));
    // Quitar fondo y bordes para que solo se vea tu imagen
    jbtnSalir.setOpaque(false);
    jbtnSalir.setContentAreaFilled(false);
    jbtnSalir.setBorderPainted(false);
    jbtnSalir.setFocusPainted(false);
    getContentPane().add(jbtnSalir);
    getContentPane(). setComponentZOrder (jbtnSalir, 0);
    jbtnSalir.setCursor(new Cursor(Cursor.HAND_CURSOR)); // <-- Cambia el cursor a mano
    
    // =========================================================
    // EVENTO CLICK DEL BOTON SALIR
    // =========================================================
    jbtnSalir.addActionListener(e ->{
       this.dispose();
    });
    
    // =========================================================
    // BOTÓN ACERCA DEL EQUIPO
    // =========================================================
    jbtnAcercadelEquipo = new JButton ();
    jbtnAcercadelEquipo.setBounds (175, 500, 260, 30);
    // Cargar y ajustar la imagen al tamaño exacto del botón (260x30)
    ImageIcon iconoAcercaDe = new ImageIcon(getClass().getResource("/imagenes/inicio/acercadelequipo.jpeg"));
    Image imagenAcercaDeEscalada = iconoAcercaDe.getImage().getScaledInstance(280, 60, Image.SCALE_SMOOTH);
    jbtnAcercadelEquipo.setIcon(new ImageIcon(imagenAcercaDeEscalada));
    // Quitar fondo y bordes para que solo se vea tu imagen
    jbtnAcercadelEquipo.setOpaque(false);
    jbtnAcercadelEquipo.setContentAreaFilled(false);
    jbtnAcercadelEquipo.setBorderPainted(false);
    jbtnAcercadelEquipo.setFocusPainted(false);
    getContentPane().add(jbtnAcercadelEquipo);
    getContentPane().setComponentZOrder(jbtnAcercadelEquipo, 0);
    jbtnAcercadelEquipo.setCursor(new Cursor(Cursor.HAND_CURSOR)); // <-- Cambia el cursor a mano
    
    // =========================================================
    // EVENTO CLICK DEL BOTON ACERCA DEL EQUIPO
    // =========================================================
    jbtnAcercadelEquipo.addActionListener(e ->{
       jfrmEquipo objFrm = new jfrmEquipo();
       objFrm.setVisible(true);
       this.dispose();
    });
    
    // =========================================================
    // BOTÓN ESTADÍSTICAS
    // =========================================================
    jbtnEstadisticas = new JButton();
    jbtnEstadisticas.setBounds(170, 550, 260, 30);
    ImageIcon iconoEstadisticas = new ImageIcon(getClass().getResource("/imagenes/inicio/estadisticas.jpeg"));
    Image imagenEstadisticasEscalada = iconoEstadisticas.getImage().getScaledInstance(280, 60, Image.SCALE_SMOOTH);
    jbtnEstadisticas.setIcon(new ImageIcon(imagenEstadisticasEscalada));
    jbtnEstadisticas.setOpaque(false);
    jbtnEstadisticas.setContentAreaFilled(false);
    jbtnEstadisticas.setBorderPainted(false);
    jbtnEstadisticas.setFocusPainted(false);
    jbtnEstadisticas.setCursor(new Cursor(Cursor.HAND_CURSOR));
    getContentPane().add(jbtnEstadisticas);
    getContentPane().setComponentZOrder(jbtnEstadisticas, 0);

    // EVENTO CLICK DEL BOTÓN ESTADÍSTICAS
    jbtnEstadisticas.addActionListener(e -> {
        jfrmEstadisticas objFrm = new jfrmEstadisticas();
        objFrm.setVisible(true);
        this.dispose();
    });

    // ==========================================
    // CONFIGURACIÓN DEL FORMULARIO
    // ==========================================
    setSize(1370, 700);
    setLocationRelativeTo(null);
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
       
        java.awt.EventQueue.invokeLater(() -> new jfrmInicio().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
