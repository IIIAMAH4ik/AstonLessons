public class HomeWorkApp {
    static void main() {
        var printWords = new HomeWorkApp();
        printWords.printThreeWords(); //пробуем без static
        checkSumSign();
        printColor();
        compareNumbers();

    }

    public void printThreeWords() {
        System.out.println("Orange\nBanana\nApple");
    }

    public static void checkSumSign() {
        int a = 3, b = 5;
        String sumSign = (a + b >= 0) ? "Сумма положительная" : "Сумма отрицательная";
        System.out.println(sumSign);
    }

    public static void printColor() {
        int value = 1_457_645;
        if (value <= 0) {
            System.out.println("Красный");
        } else if (value > 0 && value <= 100){
            System.out.println("Желтый");
        } else {
            System.out.println("Зеленый");
        }
    }

    public static void compareNumbers() {
        int a = 1, b = 20;
        String compare = a >= b ? "a >= b" : "a < b";
        System.out.println(compare);
    }
}
