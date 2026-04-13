/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p1actividad4_jimenezfreddy;

/**
 *
 * @author HP
 */
public class RedesSocialesServices implements Notificacion {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("Enviando mensaje de REDES SOCIALES a " + destinatario + " : " + mensaje);
    }
}