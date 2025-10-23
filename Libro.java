
class Libro {
    private String brand = "The brand";

    public String getBrand() {
        return brand;
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello");

        Libro libro = new Libro();
        System.out.println(libro.getBrand());
    }
}
