import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

public class PowerCalculator {

    public static double power(String xStr, String yStr) {
        int x = parseInt(xStr);
        int y = parseInt(yStr);
        return pow(x, y);
    }

    public static void main(String[] args) {
        // Проверка количества аргументов
        if (args.length < 2) {
            System.err.println("Ошибка: требуется два аргумента");
            System.err.println("Нужно: java PowerCalculator <X> <Y>");
            System.exit(1);
        }

        try {
            // Вызов метода с аргументами командной строки
            double result = power(args[0], args[1]);
            System.out.println(result);
        } catch (NumberFormatException e) {
            System.err.println("Ошибка: аргументы должны быть целыми числами");
            System.exit(1);
        }
    }
}
