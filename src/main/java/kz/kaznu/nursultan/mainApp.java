package kz.kaznu.nursultan;

import java.sql.SQLOutput;
import java.util.Arrays;

public class mainApp {
    public static void main(String[] args) {
        compareParts(1, 2, 3, 6);
//        arrayAddition();
//        comparisonOfHalves(1, 2, 21, 7, 8, 9);
//        addNumberToArr(3, new int[5]);
//        fillArray(4, new int[3]);
//        addElements(1, 2, 3, 10, 38, 40);
//        printStrings(10, "What's up");
    }

    public static void compareParts(int... arr) {
        int allSum = 0;
        int sum1 = 0;
        int diff = 0;
        for (int i = 0; i < arr.length; i++) {
            allSum += arr[i];
        }
        boolean found = false;
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            sum1 += arr[i];
            diff = allSum - sum1;
            System.out.print(arr[i]);
            if (sum1 == diff && i < arr.length - 1) {
                System.out.print("| ");
                found = true;
            } else if (sum1 == diff && i == arr.length - 1) {
                System.out.print(" | " + arr[i -1]);
                found = true;
                break;
            }
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
            System.out.print("]");
            if (!found) {
                System.out.println("Нет равного разбиения" + Arrays.toString(arr));
            }
    }


//    public static void arrayAddition() {
//        int[] arr1 = {84, 96, 10, 11, 12};
//        int[] arr2 = {6, 18, 54, 74};
//        int[] arr3 = {10, 20, 30, 40};
//        int maxArr = 0;
//        if (arr1.length > arr2.length && arr1.length > arr3.length || arr1.length == arr2.length || arr1.length == arr3.length) {
//            maxArr = arr1.length;
//        } else if (arr2.length > arr1.length && arr2.length > arr3.length || arr2.length == arr1.length || arr2.length == arr3.length) {
//            maxArr = arr2.length;
//        } else if (arr3.length > arr1.length && arr3.length > arr1.length || arr3.length == arr1.length || arr3.length == arr2.length) {
//            maxArr = arr3.length;
//        }
//        int[] secHalfArr1 = new int[maxArr];
//        int[] secHalfArr2 = new int[maxArr];
//        int[] secHalfArr3 = new int[maxArr];
//        int[] fullArr1 = new int[maxArr];
//        int[] fullArr2 = new int[maxArr];
//        int[] fullArr3 = new int[maxArr];
//        int[] fullArr1_2 = new int[maxArr];
//        int[] fullArr2_3 = new int[maxArr];
//        for (int i = 0; i < arr1.length; i++) {
//            fullArr1[i] = arr1[i] += secHalfArr1[i];
//        }
//        for (int i = 0; i < arr2.length; i++) {
//            fullArr2[i] = arr2[i] += secHalfArr2[i];
//        }
//        for (int i = 0; i < arr3.length; i++) {
//            fullArr3[i] = arr3[i] += secHalfArr3[i];
//        }
//        for (int i = 0; i < maxArr; i++) {
//            fullArr1_2[i] = fullArr1[i] += fullArr2[i];
//        }
//        for (int i = 0; i < maxArr; i++) {
//            fullArr2_3[i] = fullArr1_2[i] += fullArr3[i];
//        }
//        System.out.println(Arrays.toString(fullArr2_3));
//    }


//        int numberOfArr = 3;
//        int maxArr = arr1.length;
//        int minArr = 1;
//        if (maxArr < arr2.length) {
//            maxArr = arr2.length;
//        } else if (maxArr < arr3.length) {
//            maxArr = arr3.length;
//        } else {
//            maxArr = arr1.length;
//        }
//        if (arr1.length < arr2.length) {
//            minArr = arr1.length;
//        } else if (arr2.length < arr1.length) {
//            minArr = arr2.length;
//        } else if (arr1.length < arr3.length) {
//            minArr = arr1.length;
//        } else if (arr3.length < arr1.length) {
//            minArr = arr3.length;
//        } else if (arr2.length < arr3.length) {
//            minArr = arr2.length;
//        } else if (arr3.length < arr2.length) {
//            minArr = arr3.length;
//        } else {
//            minArr = arr3.length;
//        }
//        int[] arr6 = new int[maxArr];
//        int[] arr5 = new int[maxArr];
//        int[] arr4 = new int[maxArr];
//        for (int i = 0; i <= minArr; i++) {
//            arr4[i] = arr1[i] += arr2[i];
//        }
//        if (arr1.length < arr2.length) {
//            arr5[i] = arr2[i] += arr4[i];
//        }
//        }
//        System.out.println(Arrays.toString(arr4));
//    }


//    public static void comparisonOfHalves(int... arr) {
//        int sum = 0;
//        for (int i = 0; i < arr.length / 2; i++) {
//            sum += arr[i];
//        }
//        int sum1 = 0;
//        for (int i = arr.length - 1; i > (arr.length / 2) - 1; i--) {
//            sum1 += arr[i];
//        }
//        if (sum > sum1) {
//            System.out.println("Левая половина больше");
//        } else if (sum1 > sum) {
//            System.out.println("Правая половина больше");
//        } else {
//            System.out.println("Они равны");
//        }
//    }


//    public static void addNumberToArr(int a, int[] arr) {
//        for (int i = 0; i < arr.length; i++) {
//            arr[i] += a;
//        }
//        System.out.println(Arrays.toString(arr));
//    }


//    public static void fillArray(int a, int[] arr) {
//        for (int i = 0; i < arr.length; i++) {
//            arr[i] = a;
//        }
//        System.out.println(Arrays.toString(arr));
//    }


//    public static void addElements(int... arr) {
//        int sum = 0;
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] > 5) {
//                sum += arr[i];
//            }
//        }
//        System.out.println("Sum: " + sum);
//    }


//    public static void printStrings(int a, String b) {
//        for (int i = 0; i < a; i++) {
//            System.out.println(b);
//        }
//    }

}
