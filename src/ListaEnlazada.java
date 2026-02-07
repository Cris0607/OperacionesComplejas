class ListaEnlazada<E> {
    private NodeLista <E> header, tail;
    private int size;
    public ListaEnlazada(){
        header=tail=null;
        size = 0;
    }
    public NodeLista<E> getHeader(){return header;}
    public NodeLista<E> getLast(){return tail;}
    public int getSize(){return size;}
    public void setHeader(NodeLista<E> header){this.header=header;}
    public void setLast(NodeLista<E> tail){this.tail=tail;}
    public boolean isEmpty(){ return (header==null);}
    public void add(NodeLista<E> nuevo){
        if (header==null){
            header=nuevo;
            tail=nuevo;
        } else{
            this.tail.setNext(nuevo);
            this.tail=nuevo;
        }
        nuevo.setNext(null);
        this.size++;
    }
    public NodeLista<E> getPrevious(NodeLista<E> q){
        for(NodeLista<E> i = this.header; i!=null; i = i.getNext())
        {
            if(i.getNext()==q) return i;
        }
        return null;
    }
    public void addAfterNode(NodeLista<E> q, NodeLista<E> nuevo){
        if (header==null) return;
        else if (header==tail && q == header) add(nuevo);
        else{
            nuevo.setNext(q.getNext());
            q.setNext(nuevo);
        }
        this.size++;
    }
    public NodeLista<E> search(E valor){
        for (NodeLista<E> i = this.header; i!=null; i = i.getNext())
        {
            if(i.getData().equals(valor)) return i;
        }
        return null;
    }
    public void removeFirst(){
        if (header == null) return;
        NodeLista <E> q;
        q = header;
        header = q.getNext();
        q.setNext(null);
    }
    public void removeLast(){
        if (header == null) return;
        removeNode(this.tail);
    }
    public void removeNode(NodeLista<E> q){
        if (header==null) return;
        if(q==header) {
            removeFirst();
        }else {
            NodeLista<E> p = this.getPrevious(q);
            p.setNext(q.getNext());
            q.setNext(null);
        }
        this.size--;
    }
    public void addFirst(NodeLista<E> nuevo){
        nuevo.setNext(this.header);
        this.header=nuevo;
        this.size++;
    }
    public ListaEnlazada<E> alReves(){
        ListaEnlazada<E> nuevalista = new ListaEnlazada<>();
        for(NodeLista<E> i = this.header; i != null; i = i.getNext()){
            nuevalista.addFirst(new NodeLista<>(i.getData()));
        }
        this.header = this.tail = null;
        this.size = 0;
        return nuevalista;
    }
    public ListaEnlazada<E> nElementosDesde(E ancla, int n){
        ListaEnlazada<E> nueva = new ListaEnlazada<>();
        if(n <= 0) return nueva;
        NodeLista<E> actual = this.search(ancla); //busca el nodo ancla
        int count = 0;
        while(actual != null && count < n){
            nueva.add(new NodeLista<>(actual.getData()));
            actual = actual.getNext();
            count++;
        }
        return nueva;
    }
    public void removeAll(E valor){
        if(this.isEmpty()) return;
        //Eliminar coincidencias al inicio
        while(this.header != null && this.header.getData().equals(valor)){
            this.header = this.header.getNext();
            this.size--;
        }
        //Si quedó vacía
        if(this.header == null){
            this.tail = null;
            return;
        }
        NodeLista<E> prev = this.header;
        NodeLista<E> actual = this.header.getNext();
        while(actual != null){
            if(actual.getData().equals(valor)){
                prev.setNext(actual.getNext());
                this.size--;
                actual = prev.getNext();
            }else{
                prev = actual;
                actual = actual.getNext();
            }
        }
        //Recalcular tail
        this.tail = prev;
    }
    public ListaEnlazada<E> unionSinRepetidos(ListaEnlazada<E> otra){
        ListaEnlazada<E> nueva = new ListaEnlazada<>();
        for(NodeLista<E> i = this.header; i != null; i = i.getNext()){
            if(nueva.search(i.getData()) == null){
                nueva.add(new NodeLista<>(i.getData()));
            }
        }
        for(NodeLista<E> j = otra.getHeader(); j != null; j = j.getNext()){
            if(nueva.search(j.getData()) == null){
                nueva.add(new NodeLista<>(j.getData()));
            }
        }
        return nueva;
    }
    public void insertarListaDespuesDe(NodeLista<E> q, ListaEnlazada<E> otra){
        if(q == null || otra == null || otra.isEmpty()) return;
        //Guardar el "siguiente" del nodo q
        NodeLista<E> siguiente = q.getNext();
        //Copiar la lista "otra" y encadenarla
        NodeLista<E> primeroInsertado = null;
        NodeLista<E> ultimoInsertado = null;
        for(NodeLista<E> i = otra.getHeader(); i != null; i = i.getNext()){
            NodeLista<E> nuevo = new NodeLista<>(i.getData());
            if(primeroInsertado == null){
                primeroInsertado = ultimoInsertado = nuevo;
            }else{
                ultimoInsertado.setNext(nuevo);
                ultimoInsertado = nuevo;
            }
            this.size++;
        }
        //Enlazar: q -> primeroInsertado -> ... -> ultimoInsertado -> siguiente
        q.setNext(primeroInsertado);
        ultimoInsertado.setNext(siguiente);
        //Si q era tail, ahora tail pasa a ser ultimoInsertado
        if(this.tail == q){
            this.tail = ultimoInsertado;
        }
    }
    public String toString(){
        String c ="";
        for(NodeLista i=this.getHeader(); i!=null; i=i.getNext())
            c = c + " " +  i.getData();
        return c;
    }
}
