package jvrompecabezasgui;

import java.util.Random;

public class clsJuego {

    // =========================================================
    // ATRIBUTOS
    // =========================================================
    private int movimientos;
    private int puntaje;

    // =========================================================
    // CONSTRUCCION DE TABLEROS PRINCIPALES
    // =========================================================
    private final int[][] tab4x4 = {
        {0, 0, 0, 0},
        {0, 0, 0, 0},
        {0, 0, 0, 0},
        {0, 0, 0, 0}
    };

    private final int[][] tab6x6 = {
        {0, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0}
    };

    // =========================================================
    // TABLEROS DE SELECCION DE PIEZAS
    // =========================================================
    private final int[][] selecTab4x4 = {
        {0, 0, 0, 0},
        {0, 0, 0, 0},
        {0, 0, 0, 0},
        {0, 0, 0, 0}
    };

    private final int[][] selecTab6x6 = {
        {0, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0, 0}
    };

    // =========================================================
    // METODOS GET - SET
    // =========================================================
    public int getMovimientos(){
        return movimientos;
    }

    public void setMovimientos(int mov){
        this.movimientos = mov;
    }

    public int getPuntaje(){
        return puntaje;
    }

    public void setPuntaje(int punt){
        this.puntaje = punt;
    }

    public int getTab4x4(int renglon, int columna){
        return this.tab4x4[renglon][columna];
    }

    public void setTab4x4(int renglon,
                          int columna,
                          int elemento){

        this.tab4x4[renglon][columna] = elemento;
    }

    public int getTab6x6(int renglon, int columna){
        return this.tab6x6[renglon][columna];
    }

    public void setTab6x6(int renglon,
                          int columna,
                          int elemento){

        this.tab6x6[renglon][columna] = elemento;
    }

    public int getSelecTab4x4(int renglon, int columna){
        return this.selecTab4x4[renglon][columna];
    }

    public void setSelecTab4x4(int renglon,
                               int columna,
                               int elemento){

        this.selecTab4x4[renglon][columna] = elemento;
    }

    public int getSelecTab6x6(int renglon, int columna){
        return this.selecTab6x6[renglon][columna];
    }

    public void setSelecTab6x6(int renglon,
                               int columna,
                               int elemento){

        this.selecTab6x6[renglon][columna] = elemento;
    }

    // =========================================================
    // METODOS CONSTRUCTOR
    // =========================================================

    // VACIO
    public clsJuego(){
        this.movimientos = 0;
        this.puntaje = 0;
    }

    // SOBRECARGADO
    public clsJuego(int punt, int mov){
        this.puntaje = punt;
        this.movimientos = mov;
    }

    // =========================================================
    // METODOS DE CONSULTA
    // =========================================================
    public int getTab4x4Renglones(){
        return this.tab4x4.length;
    }

    public int getTab4x4Columnas(){
        return this.tab4x4[0].length;
    }

    public int getTab6x6Renglones(){
        return this.tab6x6.length;
    }

    public int getTab6x6Columnas(){
        return this.tab6x6[0].length;
    }

    // =========================================================
    // PIEZAS ALEATORIAS EN EL TABLERO DE SELECCION 4X4
    // =========================================================
    public void altSelecTab4x4(int limite){
        if(limite < 0 || limite > 16){
            throw new IllegalArgumentException(
                    "Limite incorrecto");
        }
        limpiarPiezasSelecTab4x4();
        Random rnd = new Random();
        for(int i = 0; i < limite; i++){
            int renglon = rnd.nextInt(selecTab4x4.length);
            int columna = rnd.nextInt(selecTab4x4[0].length);
            if(selecTab4x4[renglon][columna] == 0){
                selecTab4x4[renglon][columna] = i + 1;
            }
            else{
                i--;
            }
        }
    }

    // =========================================================
    // PIEZAS ALEATORIAS EN EL TABLERO DE SELECCION 6X6
    // =========================================================
    public void altSelecTab6x6(int limite){
        if(limite < 0 || limite > 36){
            throw new IllegalArgumentException(
                    "Limite incorrecto");
        }
        limpiarPiezasSelecTab6x6();
        Random rnd = new Random();
        for(int i = 0; i < limite; i++){
            int renglon = rnd.nextInt(selecTab6x6.length);
            int columna = rnd.nextInt(selecTab6x6[0].length);
            if(selecTab6x6[renglon][columna] == 0){
                selecTab6x6[renglon][columna] = i + 1;
            }
            else{
                i--;
            }
        }
    }

    // =========================================================
    // REINICIAR TABLERO DE SELECCION 4X4
    // =========================================================
    public void limpiarPiezasSelecTab4x4(){
        for(int i = 0; i < selecTab4x4.length; i++){
            for(int j = 0; j < selecTab4x4[i].length; j++){
                selecTab4x4[i][j] = 0;
            }
        }
    }

    // =========================================================
    // REINICIAR TABLERO DE SELECCION 6X6
    // =========================================================
    public void limpiarPiezasSelecTab6x6(){
        for(int i = 0; i < selecTab6x6.length; i++){
            for(int j = 0; j < selecTab6x6[i].length; j++){
                selecTab6x6[i][j] = 0;
            }
        }
    }

    // =========================================================
    // REINICIAR TABLERO PRINCIPAL 4X4
    // =========================================================
    public void limpiarTab4x4(){
        for(int i = 0; i < tab4x4.length; i++){
            for(int j = 0; j < tab4x4[i].length; j++){
                tab4x4[i][j] = 0;
            }
        }
    }

    // =========================================================
    // REINICIAR TABLERO PRINCIPAL 6X6
    // =========================================================
    public void limpiarTab6x6(){
        for(int i = 0; i < tab6x6.length; i++){
            for(int j = 0; j < tab6x6[i].length; j++){
                tab6x6[i][j] = 0;
            }
        }
    }

    // =========================================================
    // VALIDAR MOVIMIENTO DEL TABLERO 4X4
    // =========================================================
    public int validarMovimiento4x4(int renglonOrigen,
                                    int columnaOrigen,
                                    int renglonDestino,
                                    int columnaDestino){
        movimientos++;
        if(selecTab4x4[renglonOrigen][columnaOrigen] != 0
                && selecTab4x4[renglonOrigen][columnaOrigen]
                == (renglonDestino * getTab4x4Columnas())
                + columnaDestino + 1
                && tab4x4[renglonDestino][columnaDestino] == 0){
            // ACTUALIZAR TABLERO PRINCIPAL
            tab4x4[renglonDestino][columnaDestino] = 1;
            // ELIMINAR PIEZA DEL TABLERO DE SELECCION
            selecTab4x4[renglonOrigen][columnaOrigen] = 0;
            return 1;
        }
        else{
            return 0;
        }
    }

    // =========================================================
    // VALIDAR MOVIMIENTO DEL TABLERO 6X6
    // =========================================================
    public int validarMovimiento6x6(int renglonOrigen,
                                    int columnaOrigen,
                                    int renglonDestino,
                                    int columnaDestino){
        movimientos++;
        if(selecTab6x6[renglonOrigen][columnaOrigen] != 0
                && selecTab6x6[renglonOrigen][columnaOrigen]
                == (renglonDestino * getTab6x6Columnas())
                + columnaDestino + 1
                && tab6x6[renglonDestino][columnaDestino] == 0){
            // ACTUALIZAR TABLERO PRINCIPAL
            tab6x6[renglonDestino][columnaDestino] = 1;
            // ELIMINAR PIEZA DEL TABLERO DE SELECCION
            selecTab6x6[renglonOrigen][columnaOrigen] = 0;
            return 1;
        }
        else{
            return 0;
        }
    }

    // =========================================================
    // VALIDAR VICTORIA DEL TABLERO 4X4
    // =========================================================
    public int validarVictoria4x4(){
        for(int i = 0; i < tab4x4.length; i++){
            for(int j = 0; j < tab4x4[i].length; j++){
                if(tab4x4[i][j] == 0){
                    return 0;
                }
            }
        }
        return 1;
    }

    // =========================================================
    // VALIDAR VICTORIA DEL TABLERO 6X6
    // =========================================================
    public int validarVictoria6x6(){

        for(int i = 0; i < tab6x6.length; i++){
            for(int j = 0; j < tab6x6[i].length; j++){

                if(tab6x6[i][j] == 0){
                    return 0;
                }
            }
        }
        return 1;
    }

    // =========================================================
    // MEZCLAR PIEZAS DISPONIBLES DEL TABLERO 4X4
    // =========================================================
    public void mezclarPiezas4x4(){
        Random rnd = new Random();
        for(int i = 0; i < selecTab4x4.length; i++){
            for(int j = 0; j < selecTab4x4[i].length; j++){
                int renglon = rnd.nextInt(selecTab4x4.length);
                int columna = rnd.nextInt(selecTab4x4[0].length);
                if(selecTab4x4[i][j] != 0
                        && selecTab4x4[renglon][columna] != 0){
                    int aux = selecTab4x4[i][j];
                    selecTab4x4[i][j] =
                            selecTab4x4[renglon][columna];
                    selecTab4x4[renglon][columna] = aux;
                }
            }
        }
    }

    // =========================================================
    // MEZCLAR PIEZAS DISPONIBLES DEL TABLERO 6X6
    // =========================================================
    public void mezclarPiezas6x6(){
        Random rnd = new Random();
        for(int i = 0; i < selecTab6x6.length; i++){
            for(int j = 0; j < selecTab6x6[i].length; j++){
                int renglon = rnd.nextInt(selecTab6x6.length);
                int columna = rnd.nextInt(selecTab6x6[0].length);
                if(selecTab6x6[i][j] != 0
                        && selecTab6x6[renglon][columna] != 0){
                    int aux = selecTab6x6[i][j];
                    selecTab6x6[i][j] =
                            selecTab6x6[renglon][columna];
                    selecTab6x6[renglon][columna] = aux;
                }
            }
        }
    }
}