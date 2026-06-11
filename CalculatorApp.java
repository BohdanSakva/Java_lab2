public class CalculatorApp {
    public static void main(String[] args) {
        // Програма очікує аргументи: <операція> <число1> <число2> ...
        // Приклад: mul 5 2 3

        if (args.length < 3) {
            System.out.println("Потрібно мінімум 3 аргументи: операція та два числа.");
            System.out.println("Приклад: add 10 5");
            return;
        }

        String operation = args[0];
        double[] numbers = new double[args.length - 1];

        // Заповнення масиву числами з аргументів командного рядка
        try {
            for (int i = 1; i < args.length; i++) {
                numbers[i - 1] = Double.parseDouble(args[i]);
            }
        } catch (NumberFormatException e) {
            System.out.println("Помилка: перевірте, чи ви ввели коректні числа.");
            return;
        }

        double result = numbers[0];

        // Виконання операції
        switch (operation) {
            case "add":
                for (int i = 1; i < numbers.length; i++) result += numbers[i];
                break;
            case "sub":
                for (int i = 1; i < numbers.length; i++) result -= numbers[i];
                break;
            case "mul":
                for (int i = 1; i < numbers.length; i++) result *= numbers[i];
                break;
            case "div":
                for (int i = 1; i < numbers.length; i++) {
                    if (numbers[i] != 0) {
                        result /= numbers[i];
                    } else {
                        System.out.println("Помилка: ділення на нуль!");
                        return;
                    }
                }
                break;
            default:
                System.out.println("Невідома операція: " + operation);
                System.out.println("Використовуйте: add, sub, mul, div");
                return;
        }

        System.out.println("Результат операції " + operation + ": " + result);
    }
}