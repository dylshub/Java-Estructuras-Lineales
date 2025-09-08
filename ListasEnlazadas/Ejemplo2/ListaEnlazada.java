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