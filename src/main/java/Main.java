public class Main {
    public static void main(String[] args) {


        System.out.println("Hello world!");

        // 0 Арифметические операции над int
        int a = 15;
        int b = 4;

        // Базовые арифметические операции
        int sum = a + b;        // 15 + 4 = 19
        int difference = a - b;  // 15 - 4 = 11
        int product = a * b;     // 15 * 4 = 60
        int quotient = a / b;    // 15 / 4 = 3 (целочисленное деление)
        int remainder = a % b;   // 15 % 4 = 3 (остаток от деления)

        System.out.println("a + b = " + sum);
        System.out.println("a - b = " + difference);
        System.out.println("a * b = " + product);
        System.out.println("a / b = " + quotient);
        System.out.println("a % b = " + remainder);




        // 1 Арифметические операции с int и double
        int intValue = 10;
        double doubleValue = 3.5;

        // Смешанные операции (int автоматически преобразуется в double)
        double result1 = intValue + doubleValue;  // 10 + 3.5 = 13.5
        double result2 = intValue - doubleValue;  // 10 - 3.5 = 6.5
        double result3 = intValue * doubleValue;  // 10 * 3.5 = 35.0
        double result4 = intValue / doubleValue;  // 10 / 3.5 ≈ 2.857
        double result5 = (intValue * 2.5) + (doubleValue - 1) / 2;

        System.out.println("int + double = " + result1);
        System.out.println("int - double = " + result2);
        System.out.println("int * double = " + result3);
        System.out.println("int / double = " + result4);
        System.out.println("Сложное выражение = " + result5);




        //2 Логические операции
        int x = 10;
        int y = 5;
        int z = 10;

        // Операции сравнения
        boolean lessThan = x < y;        // 10 < 5 = false
        boolean greaterThan = x > y;     // 10 > 5 = true
        boolean lessOrEqual = x <= z;    // 10 <= 10 = true
        boolean greaterOrEqual = x >= y; // 10 >= 5 = true
        boolean equal = x == z;          // 10 == 10 = true
        boolean notEqual = x != y;       // 10 != 5 = true

        System.out.println("x < y: " + lessThan);
        System.out.println("x > y: " + greaterThan);
        System.out.println("x <= z: " + lessOrEqual);
        System.out.println("x >= y: " + greaterOrEqual);
        System.out.println("x == z: " + equal);
        System.out.println("x != y: " + notEqual);

        // Комбинированные логические выражения
        boolean complex1 = (x > y) && (x == z);  // true && true = true
        boolean complex2 = (x < y) || (x != z);  // false || false = false

        System.out.println("(x > y) && (x == z): " + complex1);
        System.out.println("(x < y) || (x != z): " + complex2);




        //3 Диапазоны типов данных и переполнение
        // Целочисленные типы
        System.out.println("=== Целочисленные типы ===");
        System.out.println("byte: от " + Byte.MIN_VALUE + " до " + Byte.MAX_VALUE);
        System.out.println("short: от " + Short.MIN_VALUE + " до " + Short.MAX_VALUE);
        System.out.println("int: от " + Integer.MIN_VALUE + " до " + Integer.MAX_VALUE);
        System.out.println("long: от " + Long.MIN_VALUE + " до " + Long.MAX_VALUE);

        // Вещественные типы
        System.out.println("\n=== Вещественные типы ===");
        System.out.println("float: от " + Float.MIN_VALUE + " до " + Float.MAX_VALUE);
        System.out.println("double: от " + Double.MIN_VALUE + " до " + Double.MAX_VALUE);

        // Особые значения для вещественных чисел
        System.out.println("\n=== Особые значения ===");
        System.out.println("Положительная бесконечность: " + Double.POSITIVE_INFINITY);
        System.out.println("Отрицательная бесконечность: " + Double.NEGATIVE_INFINITY);
        System.out.println("NaN (Not a Number): " + Double.NaN);

        // Получение минимальных/максимальных нормализованных значений
        System.out.println("Float MIN_NORMAL: " + Float.MIN_NORMAL);
        System.out.println("Double MIN_NORMAL: " + Double.MIN_NORMAL);



        //4 Переполнение при арифметических операциях
        System.out.println("=== Переполнение целочисленных типов ===");

        // Переполнение int
        int maxInt = Integer.MAX_VALUE;
        int minInt = Integer.MIN_VALUE;

        System.out.println("Максимальный int: " + maxInt);
        System.out.println("Максимальный int + 1: " + (maxInt + 1)); // Переполнение!
        System.out.println("Минимальный int: " + minInt);
        System.out.println("Минимальный int - 1: " + (minInt - 1)); // Переполнение!

        // Переполнение byte
        byte maxByte = Byte.MAX_VALUE;
        byte minByte = Byte.MIN_VALUE;

        System.out.println("\nМаксимальный byte: " + maxByte);
        System.out.println("Максимальный byte + 1: " + (byte)(maxByte + 1)); // Переполнение!
        System.out.println("Минимальный byte: " + minByte);
        System.out.println("Минимальный byte - 1: " + (byte)(minByte - 1)); // Переполнение!

        // Переполнение при умножении
        int largeNumber = 1_000_000;
        System.out.println("\n1000000 * 1000000 = " + (largeNumber * largeNumber)); // Переполнение!

        // Контроль переполнения с помощью Math.*Exact методов
        try {
            int safeResult = Math.addExact(maxInt, 1);
        } catch (ArithmeticException e) {
            System.out.println("\nПерехвачено переполнение: " + e.getMessage());
        }

        System.out.println("\n=== Особенности вещественных чисел ===");
        // Для вещественных чисел вместо переполнения получаем бесконечность
        double maxDouble = Double.MAX_VALUE;
        System.out.println("Максимальный double: " + maxDouble);
        System.out.println("Максимальный double * 2: " + (maxDouble * 2)); // Бесконечность

        // Потеря точности
        double d1 = 0.1;
        double d2 = 0.2;
        System.out.println("0.1 + 0.2 = " + (d1 + d2)); // 0.30000000000000004
        System.out.println("0.1 + 0.2 == 0.3: " + (d1 + d2 == 0.3)); // false!
    }
}
