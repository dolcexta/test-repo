public class Main {
    public static void main(String[] args) {
        // Треугольник (3 вершины без дублирования первой точки)
        ClosedPolyLine triangle = new ClosedPolyLine(
                new Point(0, 0),
                new Point(1, 2),
                new Point(4, 1),
                new Point(5, -1)

        );
        System.out.println(triangle.length());

    }
}