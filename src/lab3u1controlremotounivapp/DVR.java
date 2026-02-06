package lab3u1controlremotounivapp;

/**
 * Clase DVR que hereda de Dispositivo.
 * Representa un DVR con capacidad de grabación.
 * @author Lizbeth Rodríguez Avelar
 */
public class DVR extends Dispositivo
{
     // Indica si el DVR está listo o no para grabar
    private boolean listoParaGrabar;
    
    /**
     * Constructor vacío.
     * Inicializa el DVR apagado y no listo para grabar.
     */
    public DVR() 
    {
        super("DVR");
        listoParaGrabar = false;
    }

     /**
     * Enciende el DVR.
     * Al encender, NO inicia grabación automáticamente.
     */
    @Override
    public void encender() 
    {
        if(!encendido)
        {
            encendido = true;
            listoParaGrabar = false;//Al encender NO graba
            System.out.println("DVR ha sido encendido");
        }
        else
        {
            System.out.println("DVR ya esta encendido.");
        }
    }

     /**
     * Apaga el DVR.
     * Detiene cualquier grabación y apaga el dispositivo.
     */
    @Override
    public void apagar() 
    {
        if(encendido)
        {
            encendido = false;
            listoParaGrabar = false;
            System.out.println("DVR ha sido apagado.");
        }
        else
        {
            System.out.println("El DVR esta apagado.");
        }
    }
    
    /**
     * Inicia la grabación del DVR.
     * Solo es posible si el DVR está encendido.
     */
    public void iniciarGrabacion()
    {
        if(!encendido)
        {
            System.out.println("El DVR esta apagado. No se puede iniciar grabacion.");
            return;
        }
        
        listoParaGrabar = true;
        System.out.println("El DVR ha iniciado la grabacion.");
    }   
}//Fin de la subclase DVR
