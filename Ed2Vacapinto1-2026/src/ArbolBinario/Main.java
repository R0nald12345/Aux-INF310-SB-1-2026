/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ArbolBinario;

/**
 *
 * @author USER
 */
public class Main {
    
    public static void main(String[] args) {
        ArbolBinario a1 = new ArbolBinario();
        
        a1.insertarNodoRecursivo(100);
        a1.insertarNodoRecursivo(80);
        a1.insertarNodoRecursivo(70);
        a1.insertarNodoRecursivo(200);
        
        System.out.println("Cantidad de nodos pares son: " + a1.contarNodosPares());
        
    }
            
            
}
