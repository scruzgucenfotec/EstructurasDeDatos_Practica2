import java.util.ArrayList;
import java.util.List;

public class ArbolBMas {

    // Atributos
    private final int orden;
    private NodoArbolBMas raiz;

    // Métodos
    // Constructor
    public ArbolBMas(int orden) {
        this.orden = orden;
        raiz = new NodoArbolBMas(true);
    }

    // Inserción de una llave en el árbol B+
    public void insertar(int clave) {
        // Se inserta primero de forma recursiva
        insertarRecursivo(this.raiz, clave);

        // Se verifica si la raíz se desbordó
        if (this.raiz.getListaClaves().size() == orden) {
            NodoArbolBMas nuevaRaiz = new NodoArbolBMas(false);
            nuevaRaiz.getListaHijos().add(this.raiz);
            dividirHijo(nuevaRaiz, 0);
            this.raiz = nuevaRaiz;
        }
    }

    // Inserción recursiva de una llave
    // Permite que los nodos se desborden temporalmente y los divide al regresar de la recursión
    private void insertarRecursivo(NodoArbolBMas nodo, int llave) {
        int i = nodo.getListaClaves().size() - 1;

        if (nodo.esHoja()) {
            while (i >= 0 && llave < nodo.getListaClaves().get(i)) {
                i--;
            }

            int posicion = i + 1;

            nodo.getListaClaves().add(posicion, llave);

            // El dato asociado se almacena en la misma posición que la clave.
            nodo.getDatos().add(posicion, String.valueOf(llave));

        } else {
            while (i >= 0 && llave < nodo.getListaClaves().get(i)) {
                i--;
            }

            i++;

            NodoArbolBMas hijo = nodo.getListaHijos().get(i);

            // Llamada recursiva para insertar la llave primero en el hijo correspondiente
            insertarRecursivo(hijo, llave);

            // Evaluación de desbordamiento al retornar de la recursividad
            if (hijo.getListaClaves().size() == orden) {
                dividirHijo(nodo, i);
            }
        }
    }

    // Dividir un nodo que está lleno
    private void dividirHijo(NodoArbolBMas padre, int indice) {
        NodoArbolBMas nodoLleno = padre.getListaHijos().get(indice);
        NodoArbolBMas nuevoNodo = new NodoArbolBMas(nodoLleno.esHoja());

        int mitad = orden / 2;

        if (nodoLleno.esHoja()) {

            // En nodos hoja, se mantiene la llave media en ambos lados
            List<Integer> clavesOriginales =
                    new ArrayList<>(nodoLleno.getListaClaves());

            ArrayList<String> datosOriginales =
                    new ArrayList<>(nodoLleno.getDatos());

            nodoLleno.setListaClaves(
                    new ArrayList<>(
                            clavesOriginales.subList(
                                    0,
                                    mitad
                            )
                    )
            );

            nuevoNodo.setListaClaves(
                    new ArrayList<>(
                            clavesOriginales.subList(
                                    mitad,
                                    clavesOriginales.size()
                            )
                    )
            );

            // Se dividen los datos de la hoja utilizando la misma posición
            nodoLleno.setDatos(
                    new ArrayList<>(
                            datosOriginales.subList(
                                    0,
                                    mitad
                            )
                    )
            );

            nuevoNodo.setDatos(
                    new ArrayList<>(
                            datosOriginales.subList(
                                    mitad,
                                    datosOriginales.size()
                            )
                    )
            );

            // Se enlaza la hoja nueva con la hoja que anteriormente era la siguiente
            nuevoNodo.setSiguiente(nodoLleno.getSiguiente());

            // La hoja original ahora apunta a la hoja nueva
            nodoLleno.setSiguiente(nuevoNodo);

            // El padre recibe como separador la primera llave del nuevo nodo
            int llaveMedia = nuevoNodo.getListaClaves().get(0);

            padre.getListaClaves().add(indice, llaveMedia);
            padre.getListaHijos().add(indice + 1, nuevoNodo);

        } else {

            // En nodos internos, la llave media sube y se elimina del hijo
            int claveMedia = nodoLleno.getListaClaves().get(mitad);

            List<Integer> clavesOriginales =
                    new ArrayList<>(nodoLleno.getListaClaves());

            List<NodoArbolBMas> hijosOriginales =
                    new ArrayList<>(nodoLleno.getListaHijos());

            nuevoNodo.setListaClaves(
                    new ArrayList<>(
                            clavesOriginales.subList(
                                    mitad + 1,
                                    clavesOriginales.size()
                            )
                    )
            );

            nodoLleno.setListaClaves(
                    new ArrayList<>(
                            clavesOriginales.subList(
                                    0,
                                    mitad
                            )
                    )
            );

            // Mover los hijos del nodo dividido
            nuevoNodo.setListaHijos(
                    new ArrayList<>(
                            hijosOriginales.subList(
                                    mitad + 1,
                                    hijosOriginales.size()
                            )
                    )
            );

            nodoLleno.setListaHijos(
                    new ArrayList<>(
                            hijosOriginales.subList(
                                    0,
                                    mitad + 1
                            )
                    )
            );

            padre.getListaClaves().add(indice, claveMedia);
            padre.getListaHijos().add(indice + 1, nuevoNodo);
        }
    }

    // Impresión del árbol como parte de la interfaz pública del árbol
    public void imprimirArbol() {
        imprimirNodo(raiz, "", true);
    }

    // Impresión recursiva privada de los nodos a partir de uno inicial
    private void imprimirNodo(
            NodoArbolBMas nodo,
            String indentacion,
            boolean esUltimo
    ) {
        System.out.println(
                indentacion
                        + "+- "
                        + (nodo.esHoja() ? "Hoja > " : "Interno > ")
                        + nodo.getListaClaves()
        );

        indentacion += esUltimo ? "   " : "|  ";

        for (int i = 0; i < nodo.getListaHijos().size(); i++) {
            imprimirNodo(
                    nodo.getListaHijos().get(i),
                    indentacion,
                    i == nodo.getListaHijos().size() - 1
            );
        }
    }

    // Búsqueda de un nodo como parte de la interfaz pública del árbol
    public boolean buscar(int llave) {
        return buscarNodo(raiz, llave);
    }

    // Búsqueda recursiva privada de un nodo a partir de uno inicial
    private boolean buscarNodo(NodoArbolBMas nodo, int llave) {

        if (nodo.esHoja()) {

            return nodo.getListaClaves().contains(llave);

        } else {

            int i = 0;

            while (
                    i < nodo.getListaClaves().size()
                            && llave >= nodo.getListaClaves().get(i)
            ) {
                i++;
            }

            return buscarNodo(nodo.getListaHijos().get(i), llave);
        }
    }

    // Recorrido por rango
    // Muestra los datos correspondientes al rango recuperado
    public List<String> recorrerPorRango(int inicio, int fin) {

        List<String> datosRango = new ArrayList<>();

        NodoArbolBMas nodo = raiz;

        // Se desciende hasta la hoja que contiene el inicio del rango
        while (!nodo.esHoja()) {

            int i = 0;

            while (
                    i < nodo.getListaClaves().size()
                            && inicio >= nodo.getListaClaves().get(i)
            ) {
                i++;
            }

            nodo = nodo.getListaHijos().get(i);
        }

        // Se recorren las hojas utilizando el enlace siguiente
        while (nodo != null) {

            for (int i = 0; i < nodo.getListaClaves().size(); i++) {

                int clave = nodo.getListaClaves().get(i);

                if (clave >= inicio && clave <= fin) {
                    datosRango.add(nodo.getDatos().get(i));
                }

                if (clave > fin) {
                    return datosRango;
                }
            }

            nodo = nodo.getSiguiente();
        }

        return datosRango;
    }

    // Eliminación pública de una clave
    public void eliminar(int clave) {

        eliminarRecursivo(raiz, clave);

        /*
         * Si la raíz es interna y quedó sin claves,
         * su único hijo pasa a ser la nueva raíz.
         */
        if (!raiz.esHoja() && raiz.getListaClaves().isEmpty()) {
            raiz = raiz.getListaHijos().get(0);
        }
    }

    // Eliminación recursiva
    private void eliminarRecursivo(NodoArbolBMas nodo, int clave) {

        if (nodo.esHoja()) {

            int posicion = nodo.getListaClaves().indexOf(clave);

            /*
             * Si la clave no existe, no se realiza ninguna acción.
             */
            if (posicion == -1) {
                return;
            }

            /*
             * Se elimina la clave y su dato asociado.
             */
            nodo.getListaClaves().remove(posicion);
            nodo.getDatos().remove(posicion);
            return;
        }

        /*
         * Se determina el hijo que puede contener la clave.
         */
        int indiceHijo = 0;

        while (
                indiceHijo < nodo.getListaClaves().size()
                        && clave >= nodo.getListaClaves().get(indiceHijo)
        ) {
            indiceHijo++;
        }

        NodoArbolBMas hijo = nodo.getListaHijos().get(indiceHijo);
        eliminarRecursivo(hijo, clave);

        /*
         * Se verifica si el hijo quedó por debajo
         * del mínimo permitido.
         */
        int minimoClaves = minimoClaves(hijo.esHoja());

        if (hijo.getListaClaves().size() < minimoClaves) {
            rebalancearHijo(nodo, indiceHijo);
        }

        /*
         * Se actualizan las claves separadoras
         * del nodo interno.
         */
        actualizarClavesSeparadoras(nodo);
    }

    // Cantidad mínima de claves permitida según el tipo de nodo
    private int minimoClaves(boolean esHoja) {
        if (esHoja) {
            return (int) Math.ceil((orden - 1) / 2.0);
        } else {
            return (int) Math.ceil(orden / 2.0) - 1;
        }
    }

    // Rebalancea un hijo que quedó por debajo del mínimo de claves,
    // pidiendo prestado a un hermano o fusionándose con él
    private void rebalancearHijo(NodoArbolBMas padre, int indiceHijo) {

        NodoArbolBMas hijo = padre.getListaHijos().get(indiceHijo);

        NodoArbolBMas hermanoIzquierdo = indiceHijo > 0
                ? padre.getListaHijos().get(indiceHijo - 1)
                : null;

        NodoArbolBMas hermanoDerecho = indiceHijo < padre.getListaHijos().size() - 1
                ? padre.getListaHijos().get(indiceHijo + 1)
                : null;

        int minimo = minimoClaves(hijo.esHoja());

        if (hijo.esHoja()) {

            // Pedir prestada la última clave del hermano izquierdo
            if (hermanoIzquierdo != null && hermanoIzquierdo.getListaClaves().size() > minimo) {

                int ultimaPosicion = hermanoIzquierdo.getListaClaves().size() - 1;

                int claveTomada = hermanoIzquierdo.getListaClaves().remove(ultimaPosicion);
                String datoTomado = hermanoIzquierdo.getDatos().remove(ultimaPosicion);

                hijo.getListaClaves().add(0, claveTomada);
                hijo.getDatos().add(0, datoTomado);

                padre.getListaClaves().set(indiceHijo - 1, hijo.getListaClaves().get(0));
                return;
            }

            // Pedir prestada la primera clave del hermano derecho
            if (hermanoDerecho != null && hermanoDerecho.getListaClaves().size() > minimo) {

                int claveTomada = hermanoDerecho.getListaClaves().remove(0);
                String datoTomado = hermanoDerecho.getDatos().remove(0);

                hijo.getListaClaves().add(claveTomada);
                hijo.getDatos().add(datoTomado);

                padre.getListaClaves().set(indiceHijo, hermanoDerecho.getListaClaves().get(0));
                return;
            }

            // Fusionar con el hermano izquierdo
            if (hermanoIzquierdo != null) {

                hermanoIzquierdo.getListaClaves().addAll(hijo.getListaClaves());
                hermanoIzquierdo.getDatos().addAll(hijo.getDatos());
                hermanoIzquierdo.setSiguiente(hijo.getSiguiente());

                padre.getListaClaves().remove(indiceHijo - 1);
                padre.getListaHijos().remove(indiceHijo);
                return;
            }

            // Fusionar con el hermano derecho
            if (hermanoDerecho != null) {

                hijo.getListaClaves().addAll(hermanoDerecho.getListaClaves());
                hijo.getDatos().addAll(hermanoDerecho.getDatos());
                hijo.setSiguiente(hermanoDerecho.getSiguiente());

                padre.getListaClaves().remove(indiceHijo);
                padre.getListaHijos().remove(indiceHijo + 1);
            }

        } else {

            // Pedir prestada una clave (y un hijo) al hermano izquierdo
            if (hermanoIzquierdo != null && hermanoIzquierdo.getListaClaves().size() > minimo) {

                int ultimaClavePosicion = hermanoIzquierdo.getListaClaves().size() - 1;
                int ultimoHijoPosicion = hermanoIzquierdo.getListaHijos().size() - 1;

                int claveBajada = padre.getListaClaves().get(indiceHijo - 1);
                int claveSube = hermanoIzquierdo.getListaClaves().remove(ultimaClavePosicion);
                NodoArbolBMas hijoTomado = hermanoIzquierdo.getListaHijos().remove(ultimoHijoPosicion);

                hijo.getListaClaves().add(0, claveBajada);
                hijo.getListaHijos().add(0, hijoTomado);

                padre.getListaClaves().set(indiceHijo - 1, claveSube);
                return;
            }

            // Pedir prestada una clave (y un hijo) al hermano derecho
            if (hermanoDerecho != null && hermanoDerecho.getListaClaves().size() > minimo) {

                int claveBajada = padre.getListaClaves().get(indiceHijo);
                int claveSube = hermanoDerecho.getListaClaves().remove(0);
                NodoArbolBMas hijoTomado = hermanoDerecho.getListaHijos().remove(0);

                hijo.getListaClaves().add(claveBajada);
                hijo.getListaHijos().add(hijoTomado);

                padre.getListaClaves().set(indiceHijo, claveSube);
                return;
            }

            // Fusionar con el hermano izquierdo
            if (hermanoIzquierdo != null) {

                int claveBajada = padre.getListaClaves().remove(indiceHijo - 1);

                hermanoIzquierdo.getListaClaves().add(claveBajada);
                hermanoIzquierdo.getListaClaves().addAll(hijo.getListaClaves());
                hermanoIzquierdo.getListaHijos().addAll(hijo.getListaHijos());

                padre.getListaHijos().remove(indiceHijo);
                return;
            }

            // Fusionar con el hermano derecho
            if (hermanoDerecho != null) {

                int claveBajada = padre.getListaClaves().remove(indiceHijo);

                hijo.getListaClaves().add(claveBajada);
                hijo.getListaClaves().addAll(hermanoDerecho.getListaClaves());
                hijo.getListaHijos().addAll(hermanoDerecho.getListaHijos());

                padre.getListaHijos().remove(indiceHijo + 1);
            }
        }
    }

    // Actualiza las claves separadoras de un nodo interno
    // para que reflejen la menor clave real de cada subárbol derecho
    private void actualizarClavesSeparadoras(NodoArbolBMas nodo) {

        if (nodo.esHoja()) {
            return;
        }

        for (int i = 0; i < nodo.getListaClaves().size(); i++) {
            NodoArbolBMas hijoDerecho = nodo.getListaHijos().get(i + 1);
            nodo.getListaClaves().set(i, obtenerMenorClave(hijoDerecho));
        }
    }

    // Obtiene la menor clave del subárbol a partir de un nodo dado
    private int obtenerMenorClave(NodoArbolBMas nodo) {

        NodoArbolBMas actual = nodo;

        while (!actual.esHoja()) {
            actual = actual.getListaHijos().get(0);
        }

        return actual.getListaClaves().get(0);
    }

}