import java.util.LinkedList;
import java.util.ListIterator;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        list.add("Alex");
        list.add("Carl");
        list.add("Megan");
        list.add("Susan");

        System.out.println("The original list: \n" + list);

        ListIterator<String> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            String name = listIterator.next();
            listIterator.add(name + " Jr.");
        }

        System.out.println("\n The result after using the iteration: \n" + list);
    }
}