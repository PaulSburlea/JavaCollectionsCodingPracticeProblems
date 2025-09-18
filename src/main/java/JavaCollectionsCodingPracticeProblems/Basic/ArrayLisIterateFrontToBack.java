package JavaCollectionsCodingPracticeProblems.Basic;

import java.util.*;

public class ArrayLisIterateFrontToBack {
    public static void iterateArrayList(Iterator iterator) {
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }
    }

    public static void main(String[] args) {
        ArrayList<Integer> array = new ArrayList<>();
        array.add(1);
        array.add(2);
        array.add(3);
        array.add(4);
        array.add(5);

        Iterator iterator = array.iterator();
        iterateArrayList(iterator);
    }
}
