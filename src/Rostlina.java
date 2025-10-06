public class Rostlina {
    String name;
    String druh;
    int price;

    public Rostlina(String name, String druh, int price) {
        this.name = name;
        this.druh = druh;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDruh() {
        return druh;
    }

    public void setDruh(String druh) {
        this.druh = druh;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Rostlina: "+name+", druh: "+druh+", cena: "+price;
    }
}
