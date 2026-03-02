public class LargestDigit {
    public static void main(String[] args) {
        int number = 53827;
        int largest = 0;

        number = Math.abs(number); 

        while (number > 0) {
            int digit = number % 10:
            
            if (digit > largest) {
                largest = digit;    
            }

            number = number / 10;     
        }

        System.out.println("Largest digit: " + largest);
    }
}
