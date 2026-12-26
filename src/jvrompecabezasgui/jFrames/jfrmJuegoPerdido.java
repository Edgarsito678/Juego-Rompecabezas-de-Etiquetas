package jvrompecabezasgui.jFrames;

import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Image;
import java.net.URL;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;


public class jfrmJuegoPerdido extends javax.swing.JFrame {
   //LABEL
    private JLabel jlblFondo;
    
   //BOTON 
    private JButton jbtnJugarNuevo;
    private JButton jbtnVolverMenu;
  
    public jfrmJuegoPerdido() {
        initComponents();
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
        jlblFondo = new JLabel();
        // Asigna el tamaño inicial que ocupará el fondo
        jlblFondo.setSize(1370, 700);
        jlblFondo.setPreferredSize(new Dimension(1370, 700)); 
        mostrarImagen(jlblFondo, "/imagenes/perdiste/JuegoPerdido.jpg");
        getContentPane().add(jlblFondo, BorderLayout.CENTER);
        
        // ==========================================
        // VOLVER AL MENU
        // ==========================================
        jbtnVolverMenu = new JButton();
        jbtnVolverMenu.setBounds(500, 450, 310, 60);
        ImageIcon iconVolverMenu = new ImageIcon(getClass().getResource("/imagenes/perdiste/volvermenu.jpeg"));
        Image imagenVolverMenuEscalada = iconVolverMenu.getImage().getScaledInstance(280, 50, Image.SCALE_SMOOTH);
        jbtnVolverMenu.setIcon(new ImageIcon (imagenVolverMenuEscalada));
        jbtnVolverMenu.setOpaque(false);
        jbtnVolverMenu.setContentAreaFilled(false);
        jbtnVolverMenu.setBorderPainted(false);
        jbtnVolverMenu.setFocusPainted(false);
        getContentPane().add(jbtnVolverMenu);
        getContentPane().setComponentZOrder(jbtnVolverMenu, 0);
        jbtnVolverMenu.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // =========================================================
        // EVENTO CLICK DEL BOTON VOLVER AL MENU
        // =========================================================
        jbtnVolverMenu.addActionListener(e ->{
           jfrmInicio objFrm = new jfrmInicio();
           objFrm.setVisible(true);
           this.dispose();
        });

        // ==========================================
        // JUGAR DE NUEVO
        // ==========================================
        jbtnJugarNuevo = new JButton();
        jbtnJugarNuevo.setBounds(500, 510, 310, 60);
        ImageIcon iconJugarNuevo = new ImageIcon(getClass().getResource("/imagenes/perdiste/volverJugar.jpeg"));
        Image imagenJugarNuevoEscalada = iconJugarNuevo.getImage().getScaledInstance(260, 50, Image.SCALE_SMOOTH);
        jbtnJugarNuevo.setIcon(new ImageIcon (imagenJugarNuevoEscalada));
        jbtnJugarNuevo.setOpaque(false);
        jbtnJugarNuevo.setContentAreaFilled(false);
        jbtnJugarNuevo.setBorderPainted(false);
        jbtnJugarNuevo.setFocusPainted(false);
        getContentPane().add(jbtnJugarNuevo);
        getContentPane().setComponentZOrder(jbtnJugarNuevo, 0);
        jbtnJugarNuevo.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        //=========================================================
        // EVENTO CLICK DEL BOTON VOLVER AL MENU
        // =========================================================
        jbtnJugarNuevo.addActionListener(e ->{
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
        java.awt.EventQueue.invokeLater(() -> new jfrmJuegoPerdido().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
