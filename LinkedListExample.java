import java.util.LinkedList;
import java.util.ArrayList;

public class LinkedListExample {
    public static void main(String[] args) {

        LinkedList<String> namesLinkedList = new LinkedList<>();
        namesLinkedList.add("Hello");
        namesLinkedList.add("World");
        namesLinkedList.add("Java");

        ArrayList<String> namesArrayList = new ArrayList<>();
        namesArrayList.add("Hello");
        namesArrayList.add("World");
        namesArrayList.add("Java");

        for (String item : namesArrayList) {
            System.out.println(item);
        }
    }
}