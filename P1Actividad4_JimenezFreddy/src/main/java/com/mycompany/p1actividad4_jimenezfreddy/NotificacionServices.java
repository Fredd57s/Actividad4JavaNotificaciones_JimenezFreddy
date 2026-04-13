/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p1actividad4_jimenezfreddy;

/**
 *
 * @author HP
 */
public class NotificacionServices {
    private Notificacion metodoNotificacion;

    public NotificacionServices(Notificacion metodoNotificacion) {
        this.metodoNotificacion = metodoNotificacion;
    }

    public void notificarUsuario(String usuario, String mensaje) { 
        metodoNotificacion.enviar(usuario, mensaje);
    }
    
    public void setMetodoNotificacion(Notificacion metodoNotificacion) {
        this.metodoNotificacion = metodoNotificacion;
    }
}