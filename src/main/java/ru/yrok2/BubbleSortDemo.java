package ru.yrok2;

public class BubbleSortDemo {
    public static void main(String[] args) {
        // Тест 1: Обычный массив
        int[] arr1 = {64, 34, 25, 12, 22, 11, 90};
        bubbleSort(arr1);
        System.out.println("Тест 1: " + java.util.Arrays.toString(arr1));

        // Тест 2: Массив с дубликатами
        int[] arr2 = {5, 2, 8, 2, 9, 1, 5};
        bubbleSort(arr2);
        System.out.println("Тест 2: " + java.util.Arrays.toString(arr2));

        // Тест 3: Пустой массив
        int[] arr3 = {};
        bubbleSort(arr3);
        System.out.println("Тест 3 (пустой): " + java.util.Arrays.toString(arr3));
    }

    public static void bubbleSort(int[] intArray) {
        for (int i = 0; i < intArray.length - 1; i++) {
            for (int j = 0; j < intArray.length - i - 1; j++) {
                if (intArray[j] > intArray[j + 1]) {
                    // Обмен элементов местами
                    int temp = intArray[j];
                    intArray[j] = intArray[j + 1];
                    intArray[j + 1] = temp;
                }
            }
        }
    }
}
