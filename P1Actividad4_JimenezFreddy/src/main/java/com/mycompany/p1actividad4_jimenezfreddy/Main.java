/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.p1actividad4_jimenezfreddy;


public class Main {
    public static void main(String[] args) {
        
        NotificacionServices servicioEmail = new NotificacionServices(new EmailServices()); 
        servicioEmail.notificarUsuario("juan@gmail.com", "Hola desde el correo!");

        NotificacionServices servicioSMS = new NotificacionServices(new SMSServices()); 
        servicioSMS.notificarUsuario("+51999888777", "Hola desde un mensaje de texto!");

        NotificacionServices servicioRedes = new NotificacionServices(new RedesSocialesServices()); 
        servicioRedes.notificarUsuario("@juanperez", "Hola desde Twitter/X!");
        
    }
}
