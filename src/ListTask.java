import java.util.ArrayList;

/*
public class ListTask {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(3);
        numbers.add(7);
        numbers.add(5);
        numbers.add(10);

        for (int i = 0; i < numbers.size(); i++) {
            int current = numbers.get(i);

            if (current > 5) {
                System.out.println(current);
            }

        }
    }
}
*/

public class ListTask {
    public static void main(String[] args) {
        ArrayList<Integer> fares = new ArrayList<>();
        fares.add(23);
        fares.add(14);
        fares.add(40);
        fares.add(60);
        fares.add(12);
        int max = fares.get(0);
        for (int i = 0; i < fares.size(); i++) {
            int current = fares.get(i);
            if (max < current) {
                max = current;
            }
        }
        System.out.println(max);
    }
}
