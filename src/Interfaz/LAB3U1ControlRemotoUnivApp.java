package Interfaz;

import lab3u1controlremotounivapp.DVR;
import lab3u1controlremotounivapp.Stereo;
import lab3u1controlremotounivapp.Television;

/**
 * Clase principal para probar el funcionamiento
 * del Control Remoto Universal con distintos dispositivos.
 * @author Lizbeth Rodríguez Avelar
 */
public class LAB3U1ControlRemotoUnivApp 
{

    /**
     * Método principal.
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        // Se crea el control remoto universal
        ControlRemotoUniversal control = new ControlRemotoUniversal();

         // ===== PRUEBAS CON TELEVISION =====
        System.out.println("\n##### Utilizando la Television #####");
        Television tv = new Television();
        control.conectar(tv);
        control.estado();   
        control.encender(); 
        tv.subirCanal();
        control.encender();
        control.apagar();
        control.apagar();
        control.estado();   
        tv.subirCanal();
        control.encender();
        control.estado();   

        // ===== PRUEBAS CON STEREO =====
        System.out.println("\n##### Utilizando el Stereo #####");
        Stereo stereo = new Stereo();
        control.conectar(stereo);
        control.estado();
        control.encender();
        stereo.subirVolumen();
        control.encender();
        control.apagar();
        control.apagar();
        control.estado();
        stereo.subirVolumen();
        control.encender();
        control.estado();
        
        // ===== PRUEBAS CON DVR =====
        System.out.println("\n##### Utilizando el DVR #####");
        DVR dvr = new DVR();
        control.conectar(dvr);
        control.estado();
        control.encender();
        dvr.iniciarGrabacion();
        control.encender();
        control.apagar();
        control.apagar();
        control.estado();
        dvr.iniciarGrabacion();
        control.encender();
        control.estado();
    }   
}//Fin del main
