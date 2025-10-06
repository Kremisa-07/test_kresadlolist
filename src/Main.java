import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        MyLinkedList list = new MyLinkedList();
        list.add(new Rostlina("Sedmikráska","zahradní",2));
        list.add(new Rostlina("Růže","krásná",100));
        list.add(new Rostlina("Petrklíč","krásná",250));
        list.add(new Rostlina("Pampeliška","zahradní",500));
        list.add(new Rostlina("Tulipán","tulipánovití",25));

        list.removeFirst();

        while (true) {
            System.out.println("-----------------------------");
            list.printAll();
            System.out.println("1 -- odstranit rostlinu s názvem");
            System.out.println("2 -- rostliny drazsi nez 200");
            System.out.println("3 -- prumerna cena");
            System.out.println("cokoliv jiného program ukončí");
            System.out.println("-----------------------------");
            int moznost = sc.nextInt();
            sc.nextLine();

            switch (moznost) {
                default -> System.exit(0);
                case 1 -> {
                    System.out.println("jaký název?");
                    String nazev = sc.nextLine();
                    list.removeSpecific(nazev);
                }
                case 2 -> {
                    list.printOverPrice(200);
                }
                case 3 -> {
                    list.printAvarage();
                }
            }
        }

    }
}