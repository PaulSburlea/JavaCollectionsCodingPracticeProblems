package JavaCollectionsCodingPracticeProblems.Basic;
import java.util.*;
public class CheckSortedArrayList {
    public static boolean isSorted(ArrayList<Integer> list) {

        boolean asc = true;
        boolean desc = true;

        for (int i=0; i<list.size()-1; i++) {
            if (list.get(i) > list.get(i+1)) {
                asc = false;
                break;
            } else if (Objects.equals(list.get(i), list.get(i+1))) {
                asc = true;
            }
        }

        for (int i=0; i<list.size()-1; i++) {
            if (list.get(i) < list.get(i+1)) {
                desc = false;
                break;
            } else if (Objects.equals(list.get(i), list.get(i + 1))) {
                desc = true;
            }
        }
        return asc || desc;
    }

    public static void main(String[] args) {
        ArrayList<Integer> asc = new ArrayList<>();
        asc.add(1);
        asc.add(3);
        asc.add(3);
        asc.add(56);
        asc.add(99);

        ArrayList<Integer> desc = new ArrayList<>();
        desc.add(13);
        desc.add(12);
        desc.add(11);
        desc.add(11);

        if (isSorted(asc))
            System.out.println("Asc Sorted");

        if (isSorted(desc))
            System.out.println("Desc Sorted");
    }
}
