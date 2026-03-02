public class CountLowercase {
    public static void main(String[] args) {
        String text = "Hello WORLD Java";
        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                count++;
            }
        }

        System.out.println("Number of lowercase letters: " + count);
    }
}
