class Samochod {
    String marka;
    String model;
    int rokProdukcji;

    Samochod(String marka, String model, int rokProdukcji) {
        this.marka = marka;
        this.model = model;
        this.rokProdukcji = rokProdukcji;
    }

    void wyswietlInfo() {
        System.out.println("Marka: " + marka + ", Model: " + model + ", Rok produkcji: " + rokProdukcji);
    }
}

public class Main {
    public static void main(String[] args) {
        Samochod auto1 = new Samochod("Ford", "Focus", 2018);
        Samochod auto2 = new Samochod("Toyota", "Corolla", 2020);
        auto1.wyswietlInfo();
        auto2.wyswietlInfo();
    }
}
