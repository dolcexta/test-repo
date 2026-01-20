public class Main {
    public static void main(String[] args) {
        // Создаём точки
        Point p1 = new Point(1, 3);
        Point p2 = new Point(5, 8);
        Point p3 = new Point(10, 11);
        Point p4 = new Point(15, 19);

        // Создаём линии
        Line line1 = new Line(p1, p2);
        Line line2 = new Line(p3, p4);
        Line line3 = new Line(p2, p3);

        // Вывод  Линии 3
        System.out.println(line3.toString());

        // Изменяем координаты точек
        p2.x = 100;
        p2.y = 200;
        p3.x = 300;
        p3.y = 400;

        // Вывод Линии 3 после изменения
        System.out.println(line3.toString());

        // суммарная длина всех трёх линий
        double totalLength = line1.getLength() + line2.getLength() + line3.getLength();
        System.out.println("Суммарная длина всех линий: " + totalLength);
    }
}

