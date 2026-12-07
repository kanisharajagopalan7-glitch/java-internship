public class StringBuilderPractice {

    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder("Hello");

        sb.append(" World");
        System.out.println(sb);

        sb.insert(6, "Java ");
        System.out.println(sb);

        sb.replace(11, 16, "Backend");
        System.out.println(sb);

        sb.reverse();
        System.out.println(sb);
    }
}