public class Main {
    public static void main(String[] args) {

        Shape[] shapes = {
                new Rectangle(5, 3),
                new Circle(4)
        };

        for (Shape s : shapes) {

            s.displayInfo();

            System.out.printf("Diện tích: %.2f%n",
                    s.getArea());

            System.out.printf("Chu vi: %.2f%n",
                    s.getPerimeter());

            ((Drawable) s).draw();

            System.out.println("----------------");
        }
    }
}