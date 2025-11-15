package org.example;

// Собственное исключение для отрицательных чисел
class NegativeNumberException extends Exception {
    public NegativeNumberException(String message) {
        super(message);
    }
}

public class Main {
    // Функция, которая проверяет число и бросает исключение
    public static void processNumber(int number) throws NegativeNumberException {
        if (number < 0) {
            throw new NegativeNumberException("Число " + number + " является отрицательным. Допустимы только положительные числа!");
        }
        System.out.println("Обработка числа: " + number);
    }

    public static void main(String[] args) {
        int[] numbers = {5, -2, 10, -8}; // Тестовые данные

        for (int number : numbers) {
            try {
                processNumber(number);
            } catch (NegativeNumberException e) {
                System.out.println("Ошибка: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Неизвестная ошибка: " + e.getMessage());
            }
        }
    }
}