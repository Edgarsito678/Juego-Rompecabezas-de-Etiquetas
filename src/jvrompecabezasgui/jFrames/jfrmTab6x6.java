package jvrompecabezasgui.jFrames;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;
import java.io.IOException;
import archivos.archivoRecord;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import jvrompecabezasgui.clsJuego;

public class jfrmTab6x6 extends javax.swing.JFrame {
    // =========================================================
    // CREAMOS EL OBJETO DE LA CLASE JUEGO
    // =========================================================
    clsJuego objJuego;
    archivoRecord objArchivo = new archivoRecord("records.txt");
    long tiempoInicio;
    // =========================================================
    // VARIABLES DE POSICION ORIGINAL
    // =========================================================
    private int posOriginalX;
    private int posOriginalY;
    // =========================================================
    // VARIABLES DE DESPLAZAMIENTO DEL RATON
    // =========================================================
    private int desplazamientoX;
    private int desplazamientoY;
    // =========================================================
    // MATRICES DE LABELS
    // =========================================================
    JLabel[][] jlblSelecTab6x6 = new JLabel[6][6];
    JLabel[][] jlblTab6x6 = new JLabel[6][6];
    // =========================================================
    // LABEL
    // =========================================================
    private JLabel jlblMensaje;
    private JLabel jlblMovimientos;
    private JLabel jlblTimer;
    // =========================================================
    // BOTON
    // =========================================================
    private JButton jbtnMenu;
    private JButton jbtnReiniciar;
    private JButton jbtnMezclar;
    
    // CREACION DEL OBJETO TIMER
    int contadorSegundos = 0;
    int contadorMinutos = 4;
    Timer tmrContador = new Timer(1000, 
        new ActionListener(){
            public void actionPerformed(ActionEvent e){
                contadorSegundos--;
                if(contadorSegundos < 0){
                    contadorSegundos = 59;
                    contadorMinutos--;
                }
                jlblTimer.setText
                                (String.format("%02d : %02d",contadorMinutos, 
                                contadorSegundos));
                
                if(contadorMinutos == 0 && contadorSegundos == 0){
                    tmrContador.stop();
                    jfrmJuegoPerdido objPerdido = new jfrmJuegoPerdido();
                    objPerdido.setVisible(true);
                    dispose();
                }
            }
        }
    ); 
    
    public jfrmTab6x6() {
        initComponents();
        getContentPane().setLayout(null);
        objJuego = new clsJuego();
        crearObjetosGraficos();
        tiempoInicio = System.currentTimeMillis();
    }
    
    // =========================================================
    // MOSTRAR IMAGENES
    // =========================================================
    public void mostrarImagen(JLabel imagenFondo, String urlImg){
        URL urlImagen = this.getClass().getResource(urlImg);
        if(urlImagen == null){
            throw new IllegalArgumentException(
                    "Imagen no encontrada: " + urlImg);
        }
        ImageIcon imgL = new ImageIcon(urlImagen);
        Icon imagen = new ImageIcon(
                imgL.getImage().getScaledInstance(
                        imagenFondo.getWidth(),
                        imagenFondo.getHeight(),
                        Image.SCALE_SMOOTH));
        imagenFondo.setIcon(imagen);
        this.repaint();
    }

    // =========================================================
    // ARRASTRAR PIEZAS DEL TABLERO 6X6
    // =========================================================
    public void arrastrarPieza6x6(int renglon, int columna){
        JLabel pieza = jlblSelecTab6x6[renglon][columna];
        MouseAdapter evento = new MouseAdapter(){
            // CUANDO EL USUARIO PRESIONA UNA PIEZA
            @Override
            public void mousePressed(MouseEvent e){
                if(objJuego.getSelecTab6x6(renglon, columna) != 0){
                    // GUARDAR POSICION ORIGINAL
                    posOriginalX = pieza.getX();
                    posOriginalY = pieza.getY();
                    // GUARDAR DESPLAZAMIENTO DEL RATON
                    desplazamientoX = e.getX();
                    desplazamientoY = e.getY();
                    // COLOCAR PIEZA SOBRE LOS DEMAS COMPONENTES
                    getContentPane().setComponentZOrder(pieza, 0);
                    // CAMBIAR CURSOR
                    pieza.setCursor(new Cursor(Cursor.MOVE_CURSOR));
                }
            }

            // CUANDO EL USUARIO ARRASTRA LA PIEZA
            @Override
            public void mouseDragged(MouseEvent e){
                if(objJuego.getSelecTab6x6(renglon, columna) != 0){
                    Point posicion = SwingUtilities.convertPoint(
                            pieza,
                            e.getPoint(),
                            getContentPane());
                    // ACTUALIZAR POSICION DE LA PIEZA
                    pieza.setLocation(
                            posicion.x - desplazamientoX,
                            posicion.y - desplazamientoY);
                }
            }
            // CUANDO EL USUARIO SUELTA LA PIEZA
            @Override
            public void mouseReleased(MouseEvent e){
                if(objJuego.getSelecTab6x6(renglon, columna) != 0){
                    // DETECTAR POSICION FINAL
                    detectarPosicion6x6(renglon, columna);
                    // RESTAURAR CURSOR
                    pieza.setCursor(new Cursor(Cursor.HAND_CURSOR));
                }
            }
        };
        // AGREGAR EVENTOS AL LABEL
        pieza.addMouseListener(evento);
        pieza.addMouseMotionListener(evento);
    }

    // =========================================================
    // DETECTAR POSICION DE LA PIEZA EN EL TABLERO 6X6
    // =========================================================
    public void detectarPosicion6x6(int renglon, int columna){
        JLabel pieza = jlblSelecTab6x6[renglon][columna];
        // GUARDAR NUMERO DE LA PIEZA
        int numeroPieza = objJuego.getSelecTab6x6(
                renglon, columna);
        // OBTENER EL CENTRO DE LA PIEZA
        Point centro = new Point(
                pieza.getX() + pieza.getWidth() / 2,
                pieza.getY() + pieza.getHeight() / 2);
        // RECORRER EL TABLERO PRINCIPAL
        for(int i = 0; i < objJuego.getTab6x6Renglones(); i++){
            for(int j = 0; j < objJuego.getTab6x6Columnas(); j++){
                // DETECTAR CASILLA DONDE SE SOLTO LA PIEZA
                if(jlblTab6x6[i][j].getBounds().contains(centro)){
                    // CONSULTAR VALIDACION EN LA CLASE CLSJUEGO
                    if(objJuego.validarMovimiento6x6(
                            renglon, columna, i, j) == 1){
                        // MOSTRAR IMAGEN EN EL TABLERO PRINCIPAL
                        mostrarImagen(jlblTab6x6[i][j],
                                "/imagenes/piezasTab6x6/pieza"
                                + numeroPieza + ".png");
                        // REGRESAR LABEL A SU POSICION ORIGINAL
                        pieza.setLocation(
                                posOriginalX, posOriginalY);
                        // ELIMINAR IMAGEN DEL LABEL DE SELECCION
                        pieza.setIcon(null);
                        // CAMBIAR COLOR DEL LABEL A GRIS
                        pieza.setOpaque(true);
                        pieza.setBackground(
                                new Color(220, 220, 220));
                        // ACTUALIZAR MOVIMIENTOS
                        jlblMovimientos.setText(
                                "Movimientos: "
                                + objJuego.getMovimientos());
                        repaint();
                        // VALIDAR SI EL USUARIO GANO
                        if(objJuego.validarVictoria6x6() == 1){
                            // GUARDAR EL RECORD DE LA PARTIDA
                            tmrContador.stop();
                            int tiempo = (int) ((System.currentTimeMillis() - tiempoInicio) / 1000);
                            try {
                                objArchivo.guardarRecord(6, tiempo, objJuego.getMovimientos());
                            } catch (IOException ex) {
                                JOptionPane.showMessageDialog(this, "No se pudo guardar el récord: " + ex.getMessage());
                            }
                            jfrmFinjuego objFin = new jfrmFinjuego(
                                6,
                                objJuego.getMovimientos());
                            objFin.setVisible(true);
                            this.dispose();
                        }
                        return;
                    }
                    else{
                        // REGRESAR PIEZA A SU POSICION ORIGINAL
                        pieza.setLocation(
                                posOriginalX, posOriginalY);
                        // ACTUALIZAR MOVIMIENTOS
                        jlblMovimientos.setText(
                                "Movimientos: "
                                + objJuego.getMovimientos());
                        repaint();
                        // MOSTRAR MENSAJE DE ERROR
                        JOptionPane.showMessageDialog(this,
                                "Movimiento equivocado",
                                "Rompecabezas",
                                JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                }
            }
        }
        // SI LA PIEZA SE SUELTA FUERA DEL TABLERO
        pieza.setLocation(posOriginalX, posOriginalY);

        repaint();
    }

    // =========================================================
    // ACTUALIZAR TABLERO DE SELECCION DE PIEZAS 6X6
    // =========================================================
    public void actualizarPiezas6x6(){
        for(int i = 0; i < objJuego.getTab6x6Renglones(); i++){
            for(int j = 0; j < objJuego.getTab6x6Columnas(); j++){
                if(objJuego.getSelecTab6x6(i, j) != 0){

                    mostrarImagen(jlblSelecTab6x6[i][j],
                            "/imagenes/piezasTab6x6/pieza"
                            + objJuego.getSelecTab6x6(i, j)
                            + ".png");
                    jlblSelecTab6x6[i][j].setOpaque(false);
                }
                else{
                    jlblSelecTab6x6[i][j].setIcon(null);
                    jlblSelecTab6x6[i][j].setOpaque(true);
                    jlblSelecTab6x6[i][j].setBackground(
                            new Color(220, 220, 220));
                }
            }
        }
        repaint();
    }

    // =========================================================
    // CREAR OBJETOS GRAFICOS
    // =========================================================
    public void crearObjetosGraficos(){
        //INICIAMOS CONTADOR
        tmrContador.start();
            
        // ==========================================
        // JLABEL / FONDO
        // ==========================================
        JLabel jlblFondo = new JLabel();
        jlblFondo.setBounds(0, 0, 1370, 700);
        jlblFondo.setPreferredSize(
                new Dimension(1370, 700));
        mostrarImagen(jlblFondo, "/imagenes/tab6x6/juego.jpeg");
        getContentPane().add(jlblFondo);

        // ==========================================
        // MOVIMIENTOS
        // ==========================================
        jlblMovimientos = new JLabel("Movimientos: 0");
        jlblMovimientos.setBounds(280, 10, 320, 80);
        jlblMovimientos.setFont(
                new Font("OCR A Extended", Font.BOLD, 30));
        jlblMovimientos.setForeground(
                new Color(255, 241, 72));
        getContentPane().add(jlblMovimientos);
        getContentPane().setComponentZOrder(
                jlblMovimientos, 0);

        // ==========================================
        // PUNTAJE
        // ==========================================
        jlblTimer = new JLabel("0" + contadorMinutos + ":00");
        jlblTimer.setBounds(600, 10, 240, 80);
        jlblTimer.setFont(
                new Font("OCR A Extended", Font.BOLD, 30));
        jlblTimer.setForeground(
                new Color(255, 241, 72));
        getContentPane().add(jlblTimer);
        getContentPane().setComponentZOrder(
                jlblTimer, 0);

        // ==========================================
        // MENSAJE
        // ==========================================
        jlblMensaje = new JLabel(
                "ARRASTRA UNA PIEZA Y COLOCALA EN EL ESPACIO VACIO EN EL TABLERO");
        jlblMensaje.setBounds(290, 565, 900, 60);
        jlblMensaje.setFont(
                new Font("OCR A Extended", Font.BOLD, 20));
        jlblMensaje.setForeground(
                new Color(245, 199, 54));
        getContentPane().add(jlblMensaje);
        getContentPane().setComponentZOrder(
                jlblMensaje, 0);

        // ==========================================
        // MENU
        // ==========================================
        jbtnMenu = new JButton();
        jbtnMenu.setBounds(36, 38, 204, 43);
        ImageIcon iconMenu = new ImageIcon(
                getClass().getResource("/imagenes/tab6x6/Menu.jpeg"));
        Image imagenMenuEscalada =
                iconMenu.getImage().getScaledInstance(
                        200, 50, Image.SCALE_SMOOTH);
        jbtnMenu.setIcon(new ImageIcon(imagenMenuEscalada));
        jbtnMenu.setOpaque(false);
        jbtnMenu.setContentAreaFilled(false);
        jbtnMenu.setBorderPainted(false);
        jbtnMenu.setFocusPainted(false);
        getContentPane().add(jbtnMenu);
        getContentPane().setComponentZOrder(jbtnMenu, 0);
        jbtnMenu.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // =========================================================
        // EVENTO CLICK DEL BOTON VOLVER A MENU
        // =========================================================
        jbtnMenu.addActionListener(e -> {
            tmrContador.stop();
            jfrmInicio objFrm = new jfrmInicio();
            objFrm.setVisible(true);
            this.dispose();
        });

        // ==========================================
        // REINICIAR
        // ==========================================
        jbtnReiniciar = new JButton();
        jbtnReiniciar.setBounds(850, 38, 204, 43);
        ImageIcon iconReiniciar = new ImageIcon(
                getClass().getResource("/imagenes/tab6x6/Reiniciar.jpeg"));
        Image imagenReiniciarEscalada =
                iconReiniciar.getImage().getScaledInstance(
                        200, 50, Image.SCALE_SMOOTH);
        jbtnReiniciar.setIcon(
                new ImageIcon(imagenReiniciarEscalada));
        jbtnReiniciar.setOpaque(false);
        jbtnReiniciar.setContentAreaFilled(false);
        jbtnReiniciar.setBorderPainted(false);
        jbtnReiniciar.setFocusPainted(false);
        getContentPane().add(jbtnReiniciar);
        getContentPane().setComponentZOrder(
                jbtnReiniciar, 0);
        jbtnReiniciar.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        // =========================================================
        // EVENTO CLICK DEL BOTON REINICIAR
        // =========================================================
        jbtnReiniciar.addActionListener(e -> {

            // REINICIAR TABLERO PRINCIPAL
            objJuego.limpiarTab6x6();

            // GENERAR NUEVAMENTE LAS PIEZAS ALEATORIAS
            objJuego.altSelecTab6x6(36);

            // REINICIAR MOVIMIENTOS Y PUNTAJE
            objJuego.setMovimientos(0);
            objJuego.setPuntaje(0);

            // ACTUALIZAR CONTADORES GRAFICOS
            jlblMovimientos.setText("Movimientos: 0");
            // LIMPIAR IMAGENES DEL TABLERO PRINCIPAL
            for(int i = 0; i < objJuego.getTab6x6Renglones(); i++){
                for(int j = 0; j < objJuego.getTab6x6Columnas(); j++){

                    jlblTab6x6[i][j].setIcon(null);

                    jlblTab6x6[i][j].setOpaque(true);

                    jlblTab6x6[i][j].setBackground(
                            new Color(220, 220, 220));
                }
            }
            //REINICIAMOS EL TIMER
            tiempoInicio = System.currentTimeMillis();
            tmrContador.restart();
            contadorMinutos = 4;
            contadorSegundos = 0;
            jlblTimer.setText("0" +  contadorMinutos + ":00");
            // ACTUALIZAR IMAGENES DEL TABLERO DE SELECCION
            actualizarPiezas6x6();

            repaint();
        });

        // ==========================================
        // MEZCLAR
        // ==========================================
        jbtnMezclar = new JButton();
        jbtnMezclar.setBounds(1120, 38, 204, 43);
        ImageIcon iconMezclar = new ImageIcon(
                getClass().getResource("/imagenes/tab6x6/Mezclar.jpeg"));
        Image imagenMezclarEscalada =
                iconMezclar.getImage().getScaledInstance(
                        200, 50, Image.SCALE_SMOOTH);
        jbtnMezclar.setIcon(
                new ImageIcon(imagenMezclarEscalada));
        jbtnMezclar.setOpaque(false);
        jbtnMezclar.setContentAreaFilled(false);
        jbtnMezclar.setBorderPainted(false);
        jbtnMezclar.setFocusPainted(false);
        getContentPane().add(jbtnMezclar);
        getContentPane().setComponentZOrder(
                jbtnMezclar, 0);
        jbtnMezclar.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        // =========================================================
        // EVENTO CLICK DEL BOTON MEZCLAR
        // =========================================================
        jbtnMezclar.addActionListener(e -> {

            objJuego.mezclarPiezas6x6();

            actualizarPiezas6x6();
        });

        // =========================================================
        // TABLERO DE SELECCION DE PIEZAS 6X6
        // =========================================================
        objJuego.altSelecTab6x6(36);
        for(int i = 0; i < objJuego.getTab6x6Renglones(); i++){
            for(int j = 0; j < objJuego.getTab6x6Columnas(); j++){
                jlblSelecTab6x6[i][j] = new JLabel();
                jlblSelecTab6x6[i][j].setBounds(
                        870 + (j * 65),
                        110 + (i * 65),
                        60, 60);
                mostrarImagen(jlblSelecTab6x6[i][j],
                        "/imagenes/piezasTab6x6/pieza"
                        + objJuego.getSelecTab6x6(i, j)
                        + ".png");
                getContentPane().add(jlblSelecTab6x6[i][j]);
                getContentPane().setComponentZOrder(
                        jlblSelecTab6x6[i][j], 0);
                // CAMBIAR CURSOR
                jlblSelecTab6x6[i][j].setCursor(
                        new Cursor(Cursor.HAND_CURSOR));
                // ACTIVAR FUNCIONALIDAD DE ARRASTRAR
                arrastrarPieza6x6(i, j);
            }
        }

        // =========================================================
        // CONSTRUCCION DEL TABLERO PRINCIPAL 6X6
        // =========================================================
        for(int i = 0; i < objJuego.getTab6x6Renglones(); i++){
            for(int j = 0; j < objJuego.getTab6x6Columnas(); j++){
                jlblTab6x6[i][j] = new JLabel();
                jlblTab6x6[i][j].setBounds(
                        390 + (j * 61),
                        110 + (i * 61),
                        60, 60);
                jlblTab6x6[i][j].setOpaque(true);
                jlblTab6x6[i][j].setBackground(
                        new Color(220, 220, 220));
                getContentPane().add(jlblTab6x6[i][j]);
                getContentPane().setComponentZOrder(
                        jlblTab6x6[i][j], 0);
            }
        }

        // ==========================================
        // CONFIGURACION DEL FORMULARIO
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
        java.awt.EventQueue.invokeLater(() -> new jfrmTab6x6().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
