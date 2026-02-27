/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;
import javax.swing.*;
import Metodo.Metodo;


public class Main {
    public static void main(String args[]){
    Metodo m = new Metodo();
    int NumeroA = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero para multiplicar"));
    int NumeroB = Integer.parseInt(JOptionPane.showInputDialog("Digite um outro numero para ser multiplicado por " +NumeroA));
    
    int res = m.Multiplicando(NumeroA,NumeroB);
    System.out.println("O resultado da multiplicação foi: " + res);
    }
}
