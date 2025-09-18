package JavaCollectionsCodingPracticeProblems.Basic;
import java.util.*;

public class ArrayListOperations {
    public static void add_to_ArrayList(ArrayList<Integer> A, int x) {
        A.add(x);
    }

    public static void sort_ArrayList_Asc(ArrayList<Integer> A) {
        A.sort(Integer::compareTo);
    }

    public static void reverse_ArrayList(ArrayList<Integer> A){
        Collections.reverse(A);
    }

    public static int size_Of_ArrayList(ArrayList<Integer> A) {
        return A.size();
    }

    public static void sort_ArrayList_Desc(ArrayList<Integer> A) {
        A.sort(Collections.reverseOrder());
    }

    public static void print_ArrayList(ArrayList<Integer> A) {
        for (int a : A) {
            System.out.printf("%d ", a);
        }
        System.out.println();
    }


    public static void main (String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(2);
        a.add(6);
        a.add(1);
        a.add(7);
        a.add(4);

        int res = size_Of_ArrayList(a);
        System.out.println(res);

        print_ArrayList(a);

        sort_ArrayList_Asc(a);
        print_ArrayList(a);

        sort_ArrayList_Desc(a);;
        print_ArrayList(a);

        add_to_ArrayList(a, 8);

        reverse_ArrayList(a);
        print_ArrayList(a);
    }
}
