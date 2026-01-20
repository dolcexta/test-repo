public class Main {
    public static void main(String[] args) {
        // Создание точек
        Point p1 = new Point(1, 5);
        Point p2 = new Point(2, 8);
        Point p3 = new Point(5, 3);
        Point p4 = new Point(8, 9);

        // Создание ломаной
        PolyLine polyLine = new PolyLine(p1, p2, p3, p4);

        // Вывод ломаной
        System.out.println(polyLine); // Линия [{1.0;5.0},{2.0;8.0},{5.0;3.0},{8.0;9.0}]

        // Длина ломаной
        double lengthPolyLine = polyLine.getLength();
        System.out.println("Длина ломаной: " + lengthPolyLine);

        // Получение массива линий
        Line[] lines = polyLine.getLines();
        System.out.println("Количество линий: " + lines.length);

        // Длина массива линий
        double totalLinesLength = 0;
        for (Line line : lines) {
            totalLinesLength += line.getLength();
        }
        System.out.println("Суммарная длина линий: " + totalLinesLength);

        // Сравнение
        System.out.println("Длины совпадают: " + (Math.abs(lengthPolyLine - totalLinesLength) < 1e-9));

        // Изменение координат точки p2
        p2.x = 12;

        // Повторный вывод
        System.out.println("\nПосле изменения точки p2:");
        System.out.println(polyLine); //  новое значение

        Line[] updatedLines = polyLine.getLines();
        System.out.println("Первая линия: " + updatedLines[0]);
        System.out.println("Вторая линия: " + updatedLines[1]);

        // Проверка длины после изменения
        double newLength = polyLine.getLength();
        System.out.println("Новая длина ломаной: " + newLength);
    }
}
