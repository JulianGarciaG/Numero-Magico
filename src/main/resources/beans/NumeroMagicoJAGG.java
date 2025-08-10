/**
 * @autor: Julian Andres Garcia Galeano
 * @fecha: 1/11/2024
 * @decripcion: Bean para la gestion de los datos del aplicativo Numero magico
 * */

package beans;

import java.io.Serializable;//Implementa la interfaz Serializable
import java.util.Random;

public  class NumeroMagicoJAGG implements Serializable {
    private  int iNumeroSecretoJAGG; //Numero generado a la azar (numero a adivinar)
    private  boolean bAdivinadoJAGG; //¿el nuumero corresponde al numero secreto?
    private int iNumeroIntentosJAGG; //Numero de intentos que ah echo el usuario
    private String sPistaJAGG; //Pista para el usuario
    private Random randomJAGG = new Random(); //Objeto que crea los numeros aleatorios
                                                //entero (Integer.MIN_VALUE, IntegerMAX_VALUE)
                                                //decimal (0.0 - 1.0)

    //constructor de la clase
    public NumeroMagicoJAGG() {
        reiniciarJAGG();
    }//fin del contructor

    //el nombre del metodo tiene una s por que esta capturando un string
    public void setsIntentoJAGG(String sIntentoJAGG){
        int iVlrIntento;
        this.iNumeroIntentosJAGG++;

        try {
            iVlrIntento = Integer.parseInt(sIntentoJAGG);

        }catch (NumberFormatException nfe){
            iVlrIntento = -1;
        }
        if (iVlrIntento == this.iNumeroSecretoJAGG){
            this.bAdivinadoJAGG = true;

        } else if (iVlrIntento == -1) {
            this.sPistaJAGG = "Debes ingresar un numero entero la proxima vez";

        } else if (iVlrIntento > this.iNumeroSecretoJAGG) {
            this.sPistaJAGG = "El numero secreto es menor";

        } else if (iVlrIntento < this.iNumeroSecretoJAGG) {
            this.sPistaJAGG="El numero secreto es mayor";

        }
    }//fin de la clase setsIntetoJAGG

    public void reiniciarJAGG(){
        this.iNumeroIntentosJAGG = 0;
        this.bAdivinadoJAGG = false;
        this.iNumeroSecretoJAGG = Math.abs(randomJAGG.nextInt() %100)+1;


    }



    //Inicio de Getters and Setters
    public boolean isbAdivinadoJAGG() {
        return bAdivinadoJAGG;
    }

    public void setbAdivinadoJAGG(boolean bAdivinadoJAGG) {
        this.bAdivinadoJAGG = bAdivinadoJAGG;
    }

    public int getiNumeroSecretoJAGG() {
        return iNumeroSecretoJAGG;
    }

    public void setiNumeroSecretoJAGG(int iNumeroSecretoJAGG) {
        this.iNumeroSecretoJAGG = iNumeroSecretoJAGG;
    }

    public int getiNumeroIntentosJAGG() {
        return iNumeroIntentosJAGG;
    }

    public void setiNumeroIntentosJAGG(int iNumeroIntentosJAGG) {
        this.iNumeroIntentosJAGG = iNumeroIntentosJAGG;
    }

    public String getsPistaJAGG() {
        return sPistaJAGG;
    }

    public void setsPistaJAGG(String sPistaJAGG) {
        this.sPistaJAGG = sPistaJAGG;
    }

    public Random getRandomJAGG() {
        return randomJAGG;
    }

    public void setRandomJAGG(Random randomJAGG) {
        this.randomJAGG = randomJAGG;
    }
}//fin de la clase