package ru.yrok1;
import java.util.ArrayList;
import java.util.List;

public class PairwiseSwap {
    public static void main(String[] args) {
        int N = 10; // N чётное

        // Проверка четности
        if (N % 2 != 0) {
            throw new IllegalArgumentException("N должно быть чётным числом");
        }

        // Создание списка
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= N; i++) {
            list.add(i);
        }

        System.out.println("Исходный список: " + list);

        // Попарная перестановка элементов
        for (int i = 0; i < N; i += 2) {
            int temp = list.get(i);
            list.set(i, list.get(i + 1));
            list.set(i + 1, temp);
        }

        System.out.println("После перестановки: " + list);
    }
}