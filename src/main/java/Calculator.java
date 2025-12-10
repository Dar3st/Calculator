import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Calculator implements Calculable {
    private final List<String> history = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public double calculate(String operator, double[] numbers) {
        if (numbers.length == 0) {
            return 0;
        }

        double result = numbers[0];

        switch (operator) {
            case "+":
                for (int i = 1; i < numbers.length; i++) {
                    result += numbers[i];
                }
                break;
            case "-":
                for (int i = 1; i < numbers.length; i++) {
                    result -= numbers[i];
                }
                break;
            case "*":
                for (int i = 1; i < numbers.length; i++) {
                    result *= numbers[i];
                }
                break;
            case "/":
                for (int i = 1; i < numbers.length; i++) {
                    if (numbers[i] == 0) {
                        throw new ArithmeticException("Деление на ноль!");
                    }
                    result /= numbers[i];
                }
                break;
            default:
                throw new IllegalArgumentException("Неизвестная операция: " + operator);
        }

        return result;
    }

    public double[] inputNumbers() {
        List<Double> numbers = new ArrayList<>();
        System.out.println("Введите числа (для завершения введите '='): ");

        while (true) {
            System.out.print("Число " + (numbers.size() + 1) + ": ");
            String input = scanner.nextLine().trim();

            if (input.startsWith("=")) {
                break;
            }else{
                if (numbers.size() < 2) {
                    System.out.println("Нужно минимум 2 числа! Продолжайте ввод.");
                    continue;
                }
            }

            try {
                numbers.add(Double.parseDouble(input));
            } catch (NumberFormatException e) {
                System.out.println("Ошибка! Введите число или '=' для завершения.");
            }
        }

        return numbers.stream().mapToDouble(Double::doubleValue).toArray();
    }

    public void printResult(double result) {
        System.out.println("=".repeat(21));
        System.out.printf("Результат: %.2f%n", result);
        System.out.println("=".repeat(21));
    }

    public void saveToHistory(String expression, double result) {
        history.add(expression + " = " + String.format("%.2f", result));
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("История пуста.");
            return;
        }

        System.out.println("\n=== История вычислений ===");
        for (int i = 0; i < history.size(); i++) {
            System.out.println((i + 1) + ". " + history.get(i));
        }
        System.out.println("=".repeat(30));
    }

    public void run() {
        System.out.println("=== Мой калькулятор ===");

        while (true) {
            double[] numbers = inputNumbers();

            System.out.print("Выберите операцию (+ - * /) или 'q' для выхода: ");
            String operator = scanner.nextLine().trim();

            if (operator.equalsIgnoreCase("q")) {
                break;
            }

            try {
                double result = calculate(operator, numbers);
                printResult(result);

                // Формируем выражение для истории
                StringBuilder expression = new StringBuilder();
                for (int i = 0; i < numbers.length; i++) {
                    expression.append(String.format("%.2f", numbers[i]));
                    if (i < numbers.length - 1) {
                        expression.append(" ").append(operator).append(" ");
                    }
                }

                System.out.print("Сохранить в историю? (да/нет): ");
                if (scanner.nextLine().trim().equalsIgnoreCase("да")) {
                    saveToHistory(expression.toString(), result);
                }

                System.out.print("Показать историю? (да/нет): ");
                if (scanner.nextLine().trim().equalsIgnoreCase("да")) {
                    showHistory();
                }

            } catch (ArithmeticException | IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }

            System.out.println();
        }

        scanner.close();
        System.out.println("До свидания!");
    }
}