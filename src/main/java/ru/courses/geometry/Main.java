import java.awt.Point;

public class Main {
    public static void main(String[] args) {
       Point awtPoint = new Point(10, 20);

       ru.courses.geometry.Point customPoint = new ru.courses.geometry.Point(30, 40);

        // Вывод на экран
        System.out.println("java.awt.Point: " + awtPoint);
        System.out.println("ru.courses.geometry.Point: " + customPoint);
    }
}
