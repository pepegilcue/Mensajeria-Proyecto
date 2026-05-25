
import java.util.LinkedList;

/**
 *
 * @author Javier Oliveros Lepe-Jose Gil Cue
 */
public class Cola {
    // Lista enlazada interna para guardar los mensajes de tipo Object
    //Atributos
    private LinkedList<Object> tCola;
    // El constructor que nos inicializa la lista vacia
    //Constructor
    public Cola(){
        this.tCola = new LinkedList<>();
    }
    // Añadimos el objeto al final de todo
    //Métodos
    public void meterEnCola(Object obj){
        this.tCola.addLast(obj);
    }
    // Sacamo el primer elemento que entro y si no hay nada devolvemos un nulo
    public Object sacarDeCola(){
        if (esColaVacia()) {
            return null;
        }
        return tCola.removeFirst();        
    }
    // Metodo para comprobar si la cola se ha quedado sin elementos
    public boolean esColaVacia(){
        return this.tCola.isEmpty();        
    }
    
}
