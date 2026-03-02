public class FirstVowelPosition {
    public static void main(String[] args) {
        String text = "Hello World";
        int position = -1;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' || 
                ch == 'o' || ch == 'u' ||
                ch == 'A' || ch == 'E' || ch == 'I' || 
                ch == 'O' || ch == 'U') {

                position = i; 
                break;   
            }
        }

        if (position != -1) {
            System.out.println("First vowel found at position: " + position);
        } else {
            System.out.println("No vowel found in the string.");
        }
    }
}
