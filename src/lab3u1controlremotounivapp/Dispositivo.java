package lab3u1controlremotounivapp;

/**
 * Clase abstracta que representa un dispositivo genérico.
 * Define el comportamiento básico que deben tener todos los dispositivos.
 * @author Lizbeth Rodríguez Avelar
 */
public abstract class Dispositivo 
{
    // Indica si el dispositivo está encendido o apagado
    // protected permite que las subclases accedan directamente
    protected boolean encendido;
    // Nombre del dispositivo (Television, Stereo, DVR, etc.)
    private String nombre;

     /**
     * Constructor de la clase Dispositivo.
     * Inicializa el dispositivo apagado y asigna su nombre.
     * 
     * @param nombre Nombre del dispositivo
     */
    public Dispositivo(String nombre)
    {
        this.encendido = false;
        this.nombre = nombre;
    }
    
     // Método abstracto para encender el dispositivo
    public abstract void encender();
    
     // Método abstracto para apagar el dispositivo
    public abstract void apagar();
    
    

    /**
     * Obtiene el nombre del dispositivo
     * @return nombre del dispositivo
     */
    public String getNombre() 
    {
        return nombre;
    }

    /**
     * Indica si el dispositivo está encendido
     * @return true si está encendido, false si está apagado
     */
    public boolean estaEncendido() 
    {
        return encendido;
    }
}//Final del codigo
