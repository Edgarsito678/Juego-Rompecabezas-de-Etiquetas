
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



public class jfrmSeleccion extends javax.swing.JFrame {
    //LABEL
    private JLabel jlblFondo;
    private JLabel jlblTitulo;
    
    //BUTTON
    private JButton jbtn4x4;
    private JButton jbtn6x6;
    private JButton jbtnVolveralMenu;
    
    public jfrmSeleccion() {
        initComponents();
        //CREACION DEL OBJETO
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
    jlblFondo.setSize (1370, 700);
    jlblFondo.setPreferredSize(new Dimension(1370, 700));
    mostrarImagen(jlblFondo, "/imagenes/seleccion/seleccion.jpeg");
    getContentPane().add(jlblFondo, BorderLayout.CENTER);
    
    // ==========================================
    // TITULO
    // ==========================================
    jlblTitulo = new JLabel ("SELECCIONA EL TABLERO");
    jlblTitulo.setBounds(350, 35, 900, 80);
    jlblTitulo.setFont(new Font("OCR A Extended", Font.BOLD, 50));
    jlblTitulo.setForeground(new Color(255, 255, 255));
    getContentPane().add(jlblTitulo);
    getContentPane().setComponentZOrder(jlblTitulo, 0);
    
    // ==========================================
    // 4x4
    // ==========================================
    jbtn4x4 = new JButton();
    jbtn4x4.setBounds (255, 160, 310, 360);
    // Cargar y ajustar la imagen al tamaño exacto del botón 
    ImageIcon iconPlay = new ImageIcon(getClass().getResource("/imagenes/seleccion/4x4.jpeg"));
    Image imagenPlayEscalada = iconPlay.getImage().getScaledInstance(310, 360, Image.SCALE_SMOOTH);
    jbtn4x4.setIcon(new ImageIcon (imagenPlayEscalada));
    // Quitar fondo y bordes para que solo se vea tu imagen
    jbtn4x4.setOpaque(false);
    jbtn4x4.setContentAreaFilled(false);
    jbtn4x4.setBorderPainted(false);
    jbtn4x4.setFocusPainted(false);
    getContentPane().add(jbtn4x4);
    getContentPane().setComponentZOrder (jbtn4x4, 0);
    jbtn4x4.setCursor(new Cursor(Cursor.HAND_CURSOR)); // <-- Cambia el cursor a mano
    
    // =========================================================
    // EVENTO CLICK DEL BOTON TABLERO 4X4
    // =========================================================
    jbtn4x4.addActionListener(e ->{
       jfrmTab4x4 objFrm = new jfrmTab4x4();
       objFrm.setVisible(true);
       this.dispose();
    });
    
    // ==========================================
    // 6x6
    // ==========================================
    jbtn6x6 = new JButton();
    jbtn6x6.setBounds(715, 160, 310, 360);
    ImageIcon icon6x6 = new ImageIcon(getClass().getResource("/imagenes/seleccion/6x6.jpeg"));
    Image imagen6x6Escalada = icon6x6.getImage().getScaledInstance(310, 360, Image.SCALE_SMOOTH);
    jbtn6x6.setIcon(new ImageIcon (imagen6x6Escalada));
    jbtn6x6.setOpaque(false);
    jbtn6x6.setContentAreaFilled(false);
    jbtn6x6.setBorderPainted(false);
    jbtn6x6.setFocusPainted(false);
    getContentPane().add(jbtn6x6);
    getContentPane().setComponentZOrder(jbtn6x6, 0);
    jbtn6x6.setCursor(new Cursor(Cursor.HAND_CURSOR));
    
    // =========================================================
    // EVENTO CLICK DEL BOTON TABLERO 6x6
    // =========================================================
    jbtn6x6.addActionListener(e ->{
       jfrmTab6x6 objFrm = new jfrmTab6x6();
       objFrm.setVisible(true);
       this.dispose();
    });
    
    // ==========================================
    // VOLVER AL MENU
    // ==========================================
    jbtnVolveralMenu = new JButton();
    jbtnVolveralMenu.setBounds(485, 565, 310, 60);
    ImageIcon iconVolveralMenu = new ImageIcon(getClass().getResource("/imagenes/seleccion/VolveralMneu.jpeg"));
    Image imagenVolveralMenuEscalada = iconVolveralMenu.getImage().getScaledInstance(310, 60, Image.SCALE_SMOOTH);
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
        
        java.awt.EventQueue.invokeLater(() -> new jfrmSeleccion().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
