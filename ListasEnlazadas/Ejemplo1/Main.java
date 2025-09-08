class Nodo{
    int dato;
    Nodo siguiente;

    public Nodo(int dato){
        this.dato = dato;
        this.siguiente = siguiente;
    }
}

class ListaEnlazada{
    Nodo cabeza;

    public void insertarFinal (int dato){
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null){
            cabeza = nuevo;
            return;
        }
        Nodo temp = cabeza;
        while(temp.siguiente != null){
            temp = temp.siguiente;
        }
        temp.siguiente = nuevo;
    }

    public void mostrar(){
        Nodo temp = cabeza; 
        while(temp != null){
            System.out.print(temp.dato + "->" );
            temp = temp.siguiente;
        }
        System.out.println("NULL");
    }
}


public class Main{
    public static void main(String[] args) {
        ListaEnlazada lista  = new ListaEnlazada();
        lista.insertarFinal(10);
        lista.insertarFinal(20);
        lista.mostrar();


    }
}
