public class MyLinkedList {
    Node head;
    int size = 0;

    public void add(Rostlina data) {
        Node newNode = new Node(data);
        size++;

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;
        while (current.getNext() != null) {
            current = current.getNext();
        }
        current.setNext(newNode);
    }

    public void printAll() {
        Node current = head;
        while (current != null) {
            System.out.println(current.getRostlina());
            current = current.getNext();
        }
    }

    public void removeFirst() {
        head = head.getNext();
        size--;
    }

    public void removeSpecific(String nazev) {
        Node current = head;
        size--;
        while (current.getNext() != null) {
            // jestli dalsi je hledana
            if (current.getNext().getRostlina().getName().equalsIgnoreCase(nazev)) {
                current.setNext(current.getNext().getNext());
                return;
            }
            current = current.getNext();
        }
    }

    public void printOverPrice(int price) {
        Node current = head;
        while (current != null) {
            if (current.rostlina.getPrice() > price) {
                System.out.println(current.getRostlina());
            }
            current = current.getNext();
        }
    }

    public void printAvarage() {
        Node current = head;
        int avarage = 0;

        while (current != null) {
            avarage += current.rostlina.getPrice();
            current = current.getNext();
        }

        System.out.println("prumerna cena rostlin: "+(avarage / size));
    }

}
