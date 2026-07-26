import java.util.ArrayList;
import java.util.List;
public class NodoArbolBMas {

    // Atributos
    private boolean esHoja; //¿El nodo es una hoja?
    private List<Integer> listaClaves; //Claves del nodo
    private List<NodoArbolBMas> listaHijos; //Nodos hijos
    private ArrayList<String> datos;//Datos de las claves
    private NodoArbolBMas siguiente;

    // Constructor
    public NodoArbolBMas(boolean esHoja) {

        this.esHoja = esHoja;
        this.listaClaves = new ArrayList<>();
        this.listaHijos = new ArrayList<>();

        /*
         * Los datos únicamente existen en las hojas.
         * Los nodos internos no almacenan datos.
         */
        if (esHoja) {
            this.datos = new ArrayList<>();
        } else {
            this.datos = null;
        }

        /*
         * Las hojas pueden apuntar a otra hoja.
         * Los nodos internos siempre mantienen esta referencia en null.
         */
        this.siguiente = null;
    }

    // Getters
    public boolean esHoja() {
        return esHoja;
    }

    public List<Integer> getListaClaves() {
        return listaClaves;
    }

    public List<NodoArbolBMas> getListaHijos() {
        return listaHijos;
    }

    public ArrayList<String> getDatos() {
        return datos;
    }

    public NodoArbolBMas getSiguiente() {
        return siguiente;
    }

    // Setters
    public void setListaClaves(List<Integer> claves) {
        this.listaClaves = claves;
    }

    public void setListaHijos(List<NodoArbolBMas> hijos) {
        this.listaHijos = hijos;
    }

    public void setDatos(ArrayList<String> datos) {
        this.datos = datos;
    }

    public void setSiguiente(NodoArbolBMas siguiente) {
        this.siguiente = siguiente;
    }
}