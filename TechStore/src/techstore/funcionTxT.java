/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package techstore;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.File;
import javax.swing.JOptionPane;

/**
 *
 * @author Santiago
 */
public class funcionTxT {
    
    public void escribirProductos(Productos nueva){
        
        try {
            
File f = new File("Datos.txt");//crear el txt
     FileWriter fw;//escribir en el archivo
        BufferedWriter bw;//optimizacion
             
        if(f.exists())
         {
         fw =new FileWriter(f,true);
         bw=new BufferedWriter(fw);
         bw.newLine();
         
         bw.write(nueva.codigo+"-"+nueva.nombre+"-"+nueva.categoria+"-"+nueva.cantidadDisponible+"-"+nueva.precioUunitario);
         }
        else
         {
          fw =new FileWriter(f);
          bw=new BufferedWriter(fw);
          bw.write(nueva.codigo+"-"+nueva.nombre+"-"+nueva.categoria+"-"+nueva.cantidadDisponible+"-"+nueva.precioUunitario);
        
         }
        bw.close();
        fw.close();
        } catch (Exception e) {
            
             JOptionPane.showMessageDialog(null,"Hay error en escritura de archivo");
        }
        
        
        
    }
    
    public void Imprimir (){
          try
       {
        File f = new File("Datos.txt");
        
         if(f.exists())
         {
          FileReader fr= new FileReader(f);
          BufferedReader br= new BufferedReader(fr);
          
          String linea;
          while((linea=br.readLine())!=null)
           {
            String []contacto=linea.split("-");
            Productos p =new Productos(contacto[0],contacto[1],contacto[2],contacto[3], contacto[4]);
            p.Mostrar();
           }
         }
         else
         {
         JOptionPane.showMessageDialog(null, "Agenda no existe");
         }
       } 
       catch(Exception e){
          JOptionPane.showMessageDialog(null,"Error en lectura del Archivo"+e);
          }
    }
}
