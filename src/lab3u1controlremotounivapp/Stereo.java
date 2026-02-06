package lab3u1controlremotounivapp;

/**
 * Clase Stereo que hereda de Dispositivo.
 * Representa un estéreo con control de volumen.
 * @author Lizbeth Rodríguez Avelar
 */
public class Stereo extends Dispositivo
{
    // Atributo específico del Stereo
    // Guarda el volumen actual
    private int volumen;
    
    /**
     * Constructor vacío.
     * Inicializa el estéreo con nombre "Stereo"
     * y volumen inicial en 6.
     */
    public Stereo() 
    {
        super("Stereo");
        volumen = 6;
    }

    /**
     * Enciende el estéreo.
     * Cambia el estado a encendido si estaba apagado.
     */
    @Override
    public void encender() 
    {
        if (!encendido) 
        {
            encendido = true;
            System.out.println("El Stereo ha sido encendido, su volumen esta en: " + volumen);
        } 
        else 
        {
            System.out.println("El Stereo ya esta encendido.");
        }
    }

    /**
     * Apaga el estéreo.
     * Cambia el estado a apagado si estaba encendido.
     */
    @Override
    public void apagar() 
    {
        if (encendido) 
        {
            encendido = false;
            System.out.println("El Stereo ha sido apagado.");
        } 
        else 
        {
            System.out.println("El Stereo ya esta apagado.");
        }
    }
    
    /**
     * Incrementa el volumen del estéreo.
     * Solo funciona si el estéreo está encendido.
     */
    public void subirVolumen()
    {
        if(!encendido)
        {
            System.out.println("El Stereo esta apagado. No se puede subir el volumen ");
            return;
        }
        
        volumen++;
        System.out.println("Se subio el volumen del Stereo a: " + volumen);
    } 
}//Fin de la subclase Stereo
