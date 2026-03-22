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
public interface IArbolBusquedaBinaria<T extends Comparable<T>> {
    
    void insertarNodoRecursivo(T dato);
    public void recorridoInOrden();
    public int contarNodosPares();
    public void eliminarNodo(int dato);
    public int contarNodoIncompleto();
    public int contarNodoHoja();
}
