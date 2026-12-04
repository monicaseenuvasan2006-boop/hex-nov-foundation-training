package com.main;

import java.util.Arrays;

public class InsertionSort {

    public static void main(String[] args) {

        int[] a = new int[]{42, 17, 36, 8, 26};

        System.out.println("**********Custom Sort Impl***********");
        doSort(a);

        System.out.println("**********Inbuilt Sort Impl***********");
        doSortInbuilt(a);

        System.out.println("***********Stream Sort****************");
        doSortUsingStream(a);
    }

    private static void doSortUsingStream(int[] a) {

        a = Arrays.stream(a).sorted().toArray();

        System.out.println(Arrays.toString(a));
    }

    private static void doSortInbuilt(int[] a) {

        Arrays.sort(a);

        System.out.println(Arrays.toString(a));
    }

    private static void doSort(int[] a) {

        int n = a.length;

        for (int i = 1; i < n; i++) {

            int key = a[i];

            int j = i - 1;

            while (j >= 0 && a[j] > key) {

                a[j + 1] = a[j];

                j--;
            }

            a[j + 1] = key;
        }

        System.out.println(Arrays.toString(a));
    }
}