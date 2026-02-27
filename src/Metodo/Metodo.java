/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Metodo;

public class Metodo {
    
    public Metodo(){
    super();
    }
    
    
    
    public int Multiplicando(int NumA,int NumB){
    if(NumA == 0)return 0;
    return NumB + Multiplicando(NumA-1,NumB); 
    }
}
