import java.io.PrintStream;
import java.util.Arrays;

public class HomeWorkApp {
    static void main() {
        even(-76);
        strMuch("tlkjhe", 7);

        int[] array = {1,0,0,0,1,0,1,1,0,1};
        for(int i = 0; i < array.length; i ++) {
            if(array[i] == 0) {
                array[i] = 1;
            } else {
                array[i] = 0;
            }
        }
        System.out.println(Arrays.toString(array));

        int[] arr = new int[100];
        for(int i = 0; i < arr.length;i++) {
            arr[i] = i + 1;
        }
        System.out.println(Arrays.toString(arr));

        int[][] ar = new int[6][6];
        for(int i = 0; i < ar.length; i++) {
            for(int j = 0; j < ar.length; j++) {
                if(i - j == 0 || i + j == 5){
                    System.out.print("1  ");
                } else {
                    System.out.print("   ");
                }
            }
            System.out.println();
        }

        System.out.println(Arrays.toString(array(7, 43)));


    }
    public static boolean amountLimit(int number1, int number2) {
        if (number1 + number2 >= 10 && number1 + number2 <= 20) {
            return true;
        } else {
            return false;
        }
    }

    public static void even(int number) {
        if(number >= 0) {
            System.out.println("Положительное");
        } else {
            System.out.println("Отрицательное");
        }
    }

    public static boolean odd(int number) {
        if(number >= 0) {
            return false;
        } else {
            return true;
        }
    }

    public static void strMuch(String str, int number) {
        for(int i = 0; i < number; i++) {
            System.out.println(str);
        }
    }

    public static boolean leapYear(int number){
        if (number % 4 == 0) {
            if(number % 400 == 0) {
                return true;
            } else if (number % 100 == 0) {
                return false;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public static int[] array(int len, int initialValue) {
        int[] arr2 = new int[len];
        for (int i = 0; i < len; i++) {
            arr2[i] = initialValue;
        }
        return arr2;
    }
    //не понял как решить
    /*public static void arrays(int[] mass, int n){

        for(int i = 0, memory = 0; i < mass.length; i++, memory+){
            memory = mass[i];
            if(n > 0) {
                if(n - mass.length > 0) {
                    while (n - mass.length > 0) {
                        n -= mass.length;
                    }
                    if(n == mass.length) {
                        break;
                    } else if (i + n < mass.length){
                        mass[i]
                    } else if(i + n > mass.length)
                        mass[i] = mass[i - 1]
                } else if (n == mass.length){
                    break;
                }
            } else {
                mass[i] = mass[i + n];
            }

        }
    }*/
}
