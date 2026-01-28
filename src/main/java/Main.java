public class Main {
    public static void main(String[] args) {
       ClosedPolyLine triangle = new ClosedPolyLine(
                new Point(0, 0),
                new Point(1, 2),
                new Point(4, 1)

        );
        System.out.println(triangle.length());

    }
}