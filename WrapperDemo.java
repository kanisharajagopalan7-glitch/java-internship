import java.util.ArrayList;

public class WrapperDemo {

    public static void main(String[] args) {

        ArrayList<Integer> bookIds = new ArrayList<>();

        int id1 = 101;
        int id2 = 102;

        bookIds.add(id1);
        bookIds.add(id2);

        System.out.println(bookIds);

        int firstBook = bookIds.get(0);

        System.out.println("First Book ID: " + firstBook);
    }
}