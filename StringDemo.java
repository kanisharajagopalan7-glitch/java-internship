public class StringDemo {

    public static void main(String[] args) {

        String language = "Java Programming";

        System.out.println(language.length());

        System.out.println(language.toUpperCase());

        System.out.println(language.toLowerCase());

        System.out.println(language.charAt(2));

        System.out.println(language.contains("Java"));

        System.out.println(language.substring(0, 4));

        System.out.println(language.replace("Java", "Python"));
    }
}