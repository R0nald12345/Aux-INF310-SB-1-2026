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
public class ArbolBinario<T extends Comparable<T>> implements IArbolBusquedaBinaria<T>{
    
    private NodoBinario<T> raiz;
    
    @Override
    public void insertarNodoRecursivo(T dato) {
        this.raiz = insertarNodoRecursivo(this.raiz, dato);
    }
    
    private NodoBinario<T> insertarNodoRecursivo(NodoBinario<T> raizAux, T dato){
        if( raizAux == null  ){ //Caso Base
            NodoBinario<T> nuevoNodo = new NodoBinario<>(dato);
            return nuevoNodo;
        }else{
            if(raizAux.getClave().compareTo(dato) > 0){
                //izquierdo
                raizAux.setHijoIzquierdo( insertarNodoRecursivo(raizAux.getHijoIzquierdo(),dato));
            }else{
                raizAux.setHijoDerecho(insertarNodoRecursivo(raizAux.getHijoDerecho(),dato));
            }
            return raizAux;
        }
    }

    @Override
    public void recorridoInOrden() {
        
    }

    @Override
    public int contarNodosPares() {
        return contarNodosParesRecursivo(this.raiz);
    }
    
    private int contarNodosParesRecursivo(NodoBinario<T> raizAux){
        //Caso Base 1
        if(raizAux == null){ //mi arbol es vacio
            return 0;
        }else{
            //Caso Base 2
            if(raizAux.esHoja()){
                int datoHoja = (Integer)raizAux.getClave();
                if(datoHoja%2 == 0){
                    return 1;
                }else{
                    return 0;
                }    
            }
            int i = contarNodosParesRecursivo(raizAux.getHijoIzquierdo()); // 2
            int d = contarNodosParesRecursivo(raizAux.getHijoDerecho());  //0
            //Aqui analizamos el Padre
            int datoPadre = (Integer)raizAux.getClave();
                if(datoPadre%2 == 0){
                    return i + d + 1;
                }else{
                    return i + d ;
                }   
        }
        
    }

    @Override
    public void eliminarNodo(int dato) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public int contarNodoIncompleto() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public int contarNodoHoja() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    
}
