public class MyClass {
    public static void main(String[] args) {
        ListaEnlazada<String> L = new ListaEnlazada<>();
        L.add(new NodeLista<>("Hola"));
        L.add(new NodeLista<>("Adios"));
        NodeLista<String> q = new NodeLista<>("Jeje");
        L.add(q);
        L.addAfterNode(q, new NodeLista<>("Raroooo"));
        System.out.println(L);
        NodeLista<String> buscado = L.search("Jeje");
        if (buscado != null) {
            System.out.println(buscado.getData());
        }
        System.out.println(L.getSize());
        System.out.println(L.isEmpty());
        if (L.getHeader() != null) {
            System.out.println(L.getHeader().getData());
        }
        if (L.getLast() != null) {
            System.out.println(L.getLast().getData());
        }
        L.addFirst(new NodeLista<>("Inicio"));
        System.out.println(L);
        L.removeFirst();
        System.out.println(L);
        L.removeLast();
        System.out.println(L);
        NodeLista<String> nodoJeje = L.search("Jeje");
        if (nodoJeje != null) {
            L.removeNode(nodoJeje);
        }
        System.out.println(L);
        ListaEnlazada<String> invertida = L.alReves();
        System.out.println(invertida);
        System.out.println(L);
        ListaEnlazada<String> Lbase = new ListaEnlazada<>();
        Lbase.add(new NodeLista<>("A"));
        Lbase.add(new NodeLista<>("B"));
        Lbase.add(new NodeLista<>("C"));
        Lbase.add(new NodeLista<>("B"));
        Lbase.add(new NodeLista<>("D"));
        Lbase.add(new NodeLista<>("B"));
        System.out.println(Lbase);
        ListaEnlazada<String> desdeB = Lbase.nElementosDesde("B", 3);
        System.out.println(desdeB);
        Lbase.removeAll("B");
        System.out.println(Lbase);
        ListaEnlazada<String> L2 = new ListaEnlazada<>();
        L2.add(new NodeLista<>("C"));
        L2.add(new NodeLista<>("X"));
        L2.add(new NodeLista<>("A"));
        L2.add(new NodeLista<>("Z"));
        System.out.println(L2);
        ListaEnlazada<String> union = Lbase.unionSinRepetidos(L2);
        System.out.println(union);
        NodeLista<String> ancla = Lbase.search("C");
        if (ancla != null) {
            Lbase.insertarListaDespuesDe(ancla, L2);
            System.out.println(Lbase);
        }
    }
}
