/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package techstore;

import static java.lang.System.exit;
import javax.swing.JOptionPane;

/**
 *
 * @author Santiago
 */
public class TechStore {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        funcionTxT A = new funcionTxT();
        int opc;
        
        do{
          opc=Integer.parseInt(JOptionPane.showInputDialog("1.Insertar datos al Archivo\n"
                                                         + "2.Leer la Agenda\n"
                                                         + "3. Salir"));
        
        switch(opc)
        {
            case 1:
                String codigo =JOptionPane.showInputDialog("Ingrese el codigo/n");
                String nombre=JOptionPane.showInputDialog("Ingrese el nombre/n");
                String categoria=JOptionPane.showInputDialog("Ingrese el categoria /n");
                String cantidadDisponible=JOptionPane.showInputDialog("Ingrese el cantidad disponible/n");
                String precioUunitario=JOptionPane.showInputDialog("Ingrese el precio unitario/n");
             Productos p = new Productos(codigo, nombre, categoria, cantidadDisponible, precioUunitario);
                A.escribirProductos(p);
                break;
                
            case 2:
                A.Imprimir();
                break;
                
            case 3:
                exit(0);
        
        }
        
        }while(opc!= 3);
        
               
    }
    }
    
