package JavaCollectionsCodingPracticeProblems.Basic;

import java.util.*;

public class ArrayListInsertion {
    public static ArrayList<Integer> fillArrayList(int[] arr) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int a : arr) {
            list.add(a);
        }
        return list;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        ArrayList<Integer> result = fillArrayList(arr);
        for (int el : result) {
            System.out.printf("%d ", el);
        }
    }
}
