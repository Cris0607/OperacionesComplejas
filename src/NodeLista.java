class NodeLista<E>{
    private E data;
    private NodeLista next;
    public NodeLista(E data){
        this.data=data;
        this.next = null;
    }
    public E getData(){ return data;}
    public NodeLista getNext(){ return next;}
    public void setData(E data){ this.data=data;}
    public void setNext(NodeLista next){ this.next=next;}
}