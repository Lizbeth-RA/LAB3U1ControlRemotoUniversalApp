package Interfaz;

import lab3u1controlremotounivapp.Dispositivo;

/**
 * Clase ControlRemotoUniversal.
 * Permite controlar distintos dispositivos usando polimorfismo.
 * @author Lizbeth Rodríguez Avelar
 */
public class ControlRemotoUniversal 
{
    // Dispositivo que está actualmente conectado al control
    private Dispositivo dispositivoActual;
    
    /**
     * Conecta un dispositivo al control remoto.
     * @param d Dispositivo a conectar
     */
    public void conectar(Dispositivo d)
    {
        dispositivoActual = d;
        System.out.println("Control Remoto Universal conectado a: " + dispositivoActual.getNombre());
    }
    
    /**
     * Enciende el dispositivo conectado.
     */
    public void encender()
    {
        if(dispositivoActual == null)
        {
            System.out.println("No hay dispositivo conectado");
            return;
        }
        dispositivoActual.encender();
    }
    
    /**
     * Apaga el dispositivo conectado.
     */
    public void apagar()
    {
        if(dispositivoActual == null)
        {
            System.out.println("No hay dispositivo conectado");
            return;
        }
        dispositivoActual.apagar();
    }
    
    /**
     * Muestra el estado actual del dispositivo conectado.
     */
    public void estado()
    {
        if(dispositivoActual == null)
        {
            System.out.println("No hay dispositivo conectado");
            return;
        }
        
        String estadoTexto = dispositivoActual.estaEncendido() ? "ENCENDIDO" : "APAGADO";
        System.out.println("Estado de " + dispositivoActual.getNombre() + ": " + estadoTexto);
    }
}
