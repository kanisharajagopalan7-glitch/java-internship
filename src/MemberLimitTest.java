
public class MemberLimitTest {

    public static void main(String[] args) {

        MemberService service = new MemberService();

        try {
            service.borrowBook(4);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
