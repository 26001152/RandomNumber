/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package randomnumber;

/**
 *
 * @author 26001152
 */
import javax.swing.JOptionPane;
public class RandomNumber {

    
    public static void main(String[] args) {
        
        //First dialog box
        JOptionPane.showMessageDialog(null, "Think of a number from 1 to 10. " );
        
        //Generate a random number between 1 and 10
        int randomNumber = 1 + (int)(Math.random() *10);
        
        //Second dialog box
        JOptionPane.showMessageDialog(null, "The number is " + randomNumber );
     
    }
    
}
