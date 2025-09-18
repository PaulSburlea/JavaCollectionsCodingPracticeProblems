package JavaCollectionsCodingPracticeProblems.Basic;
import java.util.*;

public class AverageOfAnArray {
    public static double posAverage(ArrayList<Integer> list) {
        double sum = 0.0;
        int pos = 0;

        for (int l : list) {
            if (l >= 0) {
                sum += l;
                pos += 1;
            }
        }
        return sum/pos;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(-12);
        list.add(8);
        list.add(-7);
        list.add(6);
        list.add(12);
        list.add(-9);
        list.add(14);

        double result = posAverage(list);
        System.out.println("Average of positive numbers are: " + result);
    }
}
