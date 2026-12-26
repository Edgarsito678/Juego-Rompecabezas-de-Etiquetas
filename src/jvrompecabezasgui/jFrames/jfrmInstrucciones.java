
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


public class jfrmInstrucciones extends javax.swing.JFrame {
    
    private JLabel jlblFondo;
    private JButton jbtnVolveralMenu;
    
    public jfrmInstrucciones() {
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
       JLabel jlblFondo = new JLabel ();
       jlblFondo.setSize (1370, 700);
       jlblFondo.setPreferredSize(new Dimension(1370, 700));
       mostrarImagen(jlblFondo, "/imagenes/instrucciones/reglas.jpeg");
       getContentPane().add(jlblFondo, BorderLayout.CENTER);
       
       // ==========================================
    // VOLVER AL MENU
    // ==========================================
    jbtnVolveralMenu = new JButton();
    jbtnVolveralMenu.setBounds(36, 38, 204, 43);
    ImageIcon iconVolveralMenu = new ImageIcon(getClass().getResource("/imagenes/instrucciones/VolveralMenu.jpeg"));
    Image imagenVolveralMenuEscalada = iconVolveralMenu.getImage().getScaledInstance(200, 50, Image.SCALE_SMOOTH);
    jbtnVolveralMenu.setIcon(new ImageIcon (imagenVolveralMenuEscalada));
    jbtnVolveralMenu.setOpaque(false);
    jbtnVolveralMenu.setContentAreaFilled(false);
    jbtnVolveralMenu.setBorderPainted(false);
    jbtnVolveralMenu.setFocusPainted(false);
    getContentPane().add(jbtnVolveralMenu);
    getContentPane().setComponentZOrder(jbtnVolveralMenu, 0);
    jbtnVolveralMenu.setCursor(new Cursor(Cursor.HAND_CURSOR));
    
    // =========================================================
    // EVENTO CLICK DEL BOTON VOLVER A MENU
    // =========================================================
    jbtnVolveralMenu.addActionListener(e ->{
       jfrmInicio objFrm = new jfrmInicio();
       objFrm.setVisible(true);
       this.dispose();
    });
       
       // ==========================================
       // CONFIGURACIÓN DEL FORMULARIO
       // ==========================================
       setSize(1370, 730);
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
        
        java.awt.EventQueue.invokeLater(() -> new jfrmInstrucciones().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
