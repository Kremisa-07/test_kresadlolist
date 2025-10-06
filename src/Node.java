public class Node {
    Rostlina rostlina;
    Node next;

    public Node(Rostlina rostlina) {
        this.rostlina = rostlina;
        this.next = null;
    }

    public Rostlina getRostlina() {return rostlina;}
    public void setRostlina(Rostlina rostlina) {this.rostlina = rostlina;}

    public Node getNext() {return next;}
    public void setNext(Node next) {this.next = next;}
}
