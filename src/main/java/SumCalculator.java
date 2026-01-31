public class SumCalculator {

    public static double sumAll(double... numbers) {
    double sum = 0.0;
    for (double num : numbers) {
        sum += num;
    }
    return sum;
}

    public static void main(String[] args) {
        // Пример 1: 2 + 3/5 + 2.3 (результат 4.9)
        double result1 = sumAll(2, 3.0 / 5, 2.3);
        System.out.println("2 + 3/5 + 2.3 = " + result1);

        // Пример 2: 3.6 + 49/12 + 3 + 3/2 (результат 12.18333...)
        double result2 = sumAll(3.6, 49.0 / 12, 3, 3.0 / 2);
        System.out.println("3.6 + 49/12 + 3 + 3/2 = " + result2);

        // Пример 3: 1/3 + 1 (результат 1.33333...)
        double result3 = sumAll(1.0 / 3, 1);
        System.out.println("1/3 + 1 = " + result3);

    }
}
