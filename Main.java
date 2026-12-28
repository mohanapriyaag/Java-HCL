public class Main {
    public static void main(String args[]) {

        House h1 = new House();

        h1.AvailableCar();
        h1.BrandName();
        h1.AvailableColor();

        System.out.println(h1.isCarAvailable);
        System.out.println(h1.Brand);
        System.out.println(h1.Color);
    }
}