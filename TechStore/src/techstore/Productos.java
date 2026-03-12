/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package techstore;

import javax.swing.JOptionPane;

/**
 *
 * @author Santiago
 */
public class Productos {
    
   //atributos 
    String  codigo, nombre, categoria, cantidadDisponible, precioUunitario;

   public Productos(String codigo, String nombre, String categoria, String cantidadDisponible, String precioUunitario) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.cantidadDisponible = cantidadDisponible;
        this.precioUunitario = precioUunitario;
    }
    public void Mostrar(){
    JOptionPane.showMessageDialog(null,"codigo:\n "+ codigo);
   JOptionPane.showMessageDialog(null,"Nombre:\n "+ nombre);
   JOptionPane.showMessageDialog(null,"categoria:\n "+ categoria);
    JOptionPane.showMessageDialog(null,"cantidad Disponible:\n "+ cantidadDisponible);
     JOptionPane.showMessageDialog(null,"precio Uunitario:\n "+ precioUunitario);
    }
}
