package ru.courses.geometry;

class MeasurableDemo {
    // Метод для вывода длин
    public static void printLengths(Measurable... objects) {
        System.out.println("=== Результаты измерений ===");
        for (Measurable obj : objects) {
            System.out.printf("%s -> длина = %.2f%n", obj, obj.getLength());
        }
        System.out.println("============================");
    }

    public static void main(String[] args) {
        // Создаём точки для тестирования
        Point p1 = new Point(0, 0);
        Point p2 = new Point(3, 0);
        Point p3 = new Point(3, 4);
        Point p4 = new Point(0, 4);

        // Создаём объекты разных типов, реализующих Measurable
        Line line = new Line(p1, p2);                          // Обычная линия
        PolyLine polyline = new PolyLine(p1, p2, p3);          // Незамкнутая ломаная
        ClosedPolyLine closedPolyline = new ClosedPolyLine(p1, p2, p3, p4); // Замкнутая ломаная

        //Вывод
        printLengths(line, polyline, closedPolyline);
    }
}