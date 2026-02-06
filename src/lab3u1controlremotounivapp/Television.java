package lab3u1controlremotounivapp;

/**
 * Clase Television que hereda de Dispositivo.
 * Representa una televisión con control de canal.
 * @author Lizbeth Rodríguez Avelar
 */
public class Television extends Dispositivo
{

    //Atributo Especifico
    // Guarda el canal actual
    private int canal;
    
    // Constructor vacío
    // Inicializa la televisión con nombre "Television"
    // y canal inicial en 2.
    public Television() {
        super("Television");
        canal = 2;
    }
    
     /**
     * Constructor con parámetro.
     * Permite definir el canal inicial.
     * @param canalInicial Canal con el que inicia la televisión
     */
    public Television(int canalInicial)
    {
        super("Television");
        canal = canalInicial;         
    }

     /**
     * Enciende la televisión.
     * Cambia el estado a encendido si estaba apagada.
     */
    @Override
    public void encender() 
    {
        if(!encendido)
        {
            encendido = true;
            System.out.println("TV fue encendida. Canal actual " + canal);
        }
        else
        {
            System.out.println("TV ya estaba encendida. Canal actual " + canal);
        }
    }

    /**
     * Apaga la televisión.
     * Cambia el estado a apagado si estaba encendida.
     */
    @Override
    public void apagar() 
    {
        if(encendido)
        {
            encendido = false;
            System.out.println("La TV ha sido apagada.");
        }
        else
        {
            System.out.println("La TV esta apagada.");
        }
        
    }
    
    /**
     * Aumenta el canal en una unidad.
     * Verifica primero que la televisión esté encendida.
     */
    public void subirCanal()
    {
        if(!encendido)
        {
            System.out.println("La TV esta apagada. No se puede cambiar de canal.");
        }
        else
        {
            canal++;
            System.out.println("Se cambio el canal de la TV al " + canal);
        }
    } 
}//Fin de la subclase televisión
