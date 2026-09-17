/*Contributor 16/08/21
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package convertdouble;
import java.io.*;
/**
 *
 * @author Contributor
 */
public class ConvertDouble {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String st = "d";
        try{
            double num = Double.parseDouble(st);
        System.out.println("num is " + num);
        }
        catch(NumberFormatException n) {
            System.out.println("Could not convert");
            System.out.println("Error: " +n);
        }
        }
    }
    

