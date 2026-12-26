package jvrompecabezasgui.jFrames;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.net.URL;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

public class jfrmFinjuego extends javax.swing.JFrame {
    //LABEL
    private JLabel jlblTitulo;
    private JLabel jlblFondo;
    private JLabel jlblEtiquetaMovimientos;
    private JLabel jlblMovimientos;
    private JLabel jlblImagenRompecabezas;
    
    //BOTONES
    private JButton jbtnJugardeNuevo;
    private JButton jbtnVolveralMenu;
    
    //ZONA GLOBAL
    int nivel;
    int movs;
    
    public jfrmFinjuego(int nivel, int movs) {
        initComponents();
        this.nivel = nivel;
        this.movs = movs;
        crearObjetosGraficos();
    }
    
    public void mostrarImagen(JLabel imagenFondo, String urlImg){
        URL urlImagen = this.getClass().getResource(urlImg);
        ImageIcon imgL = new ImageIcon(urlImagen);
         Icon imagen = new ImageIcon(imgL.getImage().getScaledInstance(
            imagenFondo.getWidth(), imagenFondo.getHeight(),
            Image.SCALE_DEFAULT));
        imagenFondo.setIcon(imagen);
        this.repaint();
    }
    public void crearObjetosGraficos(){
    // ==========================================
    // JLABEL / FONDO
    // ==========================================    
    jlblFondo = new JLabel ();
    jlblFondo.setSize(1370, 700);
    jlblFondo.setPreferredSize(new Dimension(1370, 700));
    mostrarImagen(jlblFondo, "/imagenes/finjuego/final.jpeg");
    getContentPane().add(jlblFondo, BorderLayout.CENTER);
    
    // ==========================================
    // TITULO
    // ==========================================
    jlblTitulo = new JLabel ("¡ROMPECABEZAS COMPLETADO!");
    jlblTitulo.setBounds(400, 35, 900, 80);
    jlblTitulo.setFont(new Font("OCR A Extended", Font.BOLD, 40));
    jlblTitulo.setForeground(new Color(255, 241, 72));
    getContentPane().add(jlblTitulo);
    getContentPane().setComponentZOrder(jlblTitulo, 0);
    
    // ==========================================
    // IMAGEN ROMPECABEZAS
    // ==========================================
    jlblImagenRompecabezas = new JLabel ();
    jlblImagenRompecabezas.setBounds(550, 110, 300, 300);
    //SWITCH PARA MOSTRAR EL ROMPECABEZAS QUE SE COMPLETO
    switch(nivel){
        case 4:
            mostrarImagen(jlblImagenRompecabezas, "/imagenes/finjuego/Tec.jpeg");
            break;
        case 6:
            mostrarImagen(jlblImagenRompecabezas, "/imagenes/finjuego/Reloj.jpeg");
            break;
    }
    getContentPane().add(jlblImagenRompecabezas);
    getContentPane().setComponentZOrder(jlblImagenRompecabezas, 0);
    
    // ==========================================
    // ETIQUETA MOVIMIENTOS
    // ==========================================
    jlblEtiquetaMovimientos = new JLabel();
    jlblEtiquetaMovimientos.setBounds(550, 450, 310, 60);
    ImageIcon iconTotalMovimientos = new ImageIcon(getClass().getResource("/imagenes/finjuego/TotalMovimientos.jpeg"));
    Image imagenTotalMovimientosEscalada = iconTotalMovimientos.getImage().getScaledInstance(310, 60, Image.SCALE_SMOOTH);
    jlblEtiquetaMovimientos.setIcon(new ImageIcon (imagenTotalMovimientosEscalada));
    jlblEtiquetaMovimientos.setOpaque(false);
    getContentPane().add(jlblEtiquetaMovimientos);
    getContentPane().setComponentZOrder( jlblEtiquetaMovimientos, 0);
    
    // ==========================================
    // MOVIMIENTOS
    // ==========================================
    jlblMovimientos = new JLabel(String.valueOf(movs));
    jlblMovimientos.setBounds(550, 450, 310, 60);
    jlblMovimientos.setFont(new Font("OCR A Extended", Font.BOLD, 20));
    jlblMovimientos.setForeground(new Color(255, 241, 72));
    jlblMovimientos.setHorizontalAlignment(JLabel.CENTER);
    jlblMovimientos.setOpaque(false);
    getContentPane().add(jlblMovimientos);
    getContentPane().setComponentZOrder(jlblMovimientos, 0);
    
    // ==========================================
    // VOLVER AL MENU
    // ==========================================
    jbtnVolveralMenu = new JButton();
    jbtnVolveralMenu.setBounds(550, 530, 310, 60);
    ImageIcon iconVolveralMenu = new ImageIcon(getClass().getResource("/imagenes/finjuego/Volveralmenu.jpeg"));
    Image imagenVolveralMenuEscalada = iconVolveralMenu.getImage().getScaledInstance(280, 50, Image.SCALE_SMOOTH);
    jbtnVolveralMenu.setIcon(new ImageIcon (imagenVolveralMenuEscalada));
    jbtnVolveralMenu.setOpaque(false);
    jbtnVolveralMenu.setContentAreaFilled(false);
    jbtnVolveralMenu.setBorderPainted(false);
    jbtnVolveralMenu.setFocusPainted(false);
    getContentPane().add(jbtnVolveralMenu);
    getContentPane().setComponentZOrder(jbtnVolveralMenu, 0);
    jbtnVolveralMenu.setCursor(new Cursor(Cursor.HAND_CURSOR));
    
    //=========================================================
    // EVENTO CLICK DEL BOTON VOLVER AL MENU
    // =========================================================
    jbtnVolveralMenu.addActionListener(e ->{
        jfrmInicio objFrm = new jfrmInicio();
        objFrm.setVisible(true);
        this.dispose();
    });
   
    // ==========================================
    // JUGAR DE NUEVO
    // ==========================================
    jbtnJugardeNuevo = new JButton();
    jbtnJugardeNuevo.setBounds(550, 590, 310, 60);
    ImageIcon iconJugardeNuevo = new ImageIcon(getClass().getResource("/imagenes/finjuego/JugardeNuevo.jpeg"));
    Image imagenJugardeNuevoEscalada = iconJugardeNuevo.getImage().getScaledInstance(260, 50, Image.SCALE_SMOOTH);
    jbtnJugardeNuevo.setIcon(new ImageIcon (imagenJugardeNuevoEscalada));
    jbtnJugardeNuevo.setOpaque(false);
    jbtnJugardeNuevo.setContentAreaFilled(false);
    jbtnJugardeNuevo.setBorderPainted(false);
    jbtnJugardeNuevo.setFocusPainted(false);
    getContentPane().add(jbtnJugardeNuevo);
    getContentPane().setComponentZOrder(jbtnJugardeNuevo, 0);
    jbtnJugardeNuevo.setCursor(new Cursor(Cursor.HAND_CURSOR));
    
    //=========================================================
    // EVENTO CLICK DEL BOTON VOLVER AL MENU
    // =========================================================
    jbtnJugardeNuevo.addActionListener(e ->{
        jfrmSeleccion objFrm = new jfrmSeleccion();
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
        java.awt.EventQueue.invokeLater(() -> new jfrmFinjuego(4, 20).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
