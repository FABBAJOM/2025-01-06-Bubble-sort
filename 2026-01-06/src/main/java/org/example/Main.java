package org.example;

import java.util.Arrays;

public class Main {
    /*public static int[] sortNumber(int[] array) {
        boolean swap = false;
        int temp;
        for (int i=0; i<array.length-1; i++) {
            for(int p=0; p< array.length-i-1; p++) {
                if(array[p] > array[p +1]){
                    temp = array[p];
                    array[p] = array[p+1];
                    array[p+1] = temp;
                    swap = true;
                }
            }
            if(!swap){
                break;
            }
        }
        return array;
    }*/
    public static int[] sortNumber(int[] array) {
        boolean swap = false;
        int temp;
        for (int i=0; i<array.length-1; i++) {
            for(int p=0; p< array.length-i-1; p++) {
                if(array[p] > array[p +1]){
                    temp = array[p];
                    array[p] = array[p+1];
                    array[p+1] = temp;
                    swap = true;
                }
            }
            if(!swap){
                break;
            }
        }
        return array;
    }

    public static void main(String[] args) {
        String [] students = {"Ieva", "Karolina", "Monika", "Tadas", "Jonas", "Migle"};
        int[][] grades ={
                {1, 5, 3, 5, 3, 6, 10, 9, 7, 8},
                {9, 10, 3, 5, 3, 4, 10, 9, 3, 8},
                {4, 10, 3, 5, 3, 4, 8, 9, 1, 7},
                {6, 2, 3, 9, 10, 4, 8, 9, 6, 7},
                {5, 7, 3, 1, 2, 3, 3, 5, 6, 6},
                {5, 1, 3, 4, 2, 3, 5, 6, 8, 10},
        };
        for (int i = 0; i<students.length; i++)

        System.out.println(Arrays.toString(sortNumber(new int[] {12,14,15,16,17,1,7,9,4})));
    }
}
