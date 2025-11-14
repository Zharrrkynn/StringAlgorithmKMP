
public class Main {
    public static void main(String[] args) {

        String text1 = "abcabca";
        String pattern1 = "abca";
        System.out.println("Short test result: " + KMP.search(text1, pattern1));


        String text2 = "ababababacababababa";
        String pattern2 = "ababa";
        System.out.println("Medium test result: " + KMP.search(text2, pattern2));


        StringBuilder longText = new StringBuilder();
        for (int i = 0; i < 5000; i++) longText.append("abc");
        String pattern3 = "cabca";
        System.out.println("Long test result: " + KMP.search(longText.toString(), pattern3));
    }
}
