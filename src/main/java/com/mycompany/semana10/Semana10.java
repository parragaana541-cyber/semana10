/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.semana10;

/**
 *
 * @author Leonela
 */
public class Semana10 {

    public static void main(String[] args) {
        double [][] matriz = {
             {2, 4, 6} ,
             {8, 12, 10} ,
             {3,6,9}
         };
       double suma= 0.0 ;
             for (int i=0; i<matriz.length; i++){
              for (int j = 0; j<matriz[i].length ;j++ )
              {
               suma += matriz [i] [j];
              }
             }
          System.out.println("la suma total es "+ suma );
          
    }
}
       
    
       
    


