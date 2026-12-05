public class FizzBuzz {

    private static final int FIZZ_DIVISOR = 3;
    private static final int BUZZ_DIVISOR = 5;

    public String convert(int number) {
        
        boolean isFizz = number % FIZZ_DIVISOR == 0;
        boolean isBuzz = number % BUZZ_DIVISOR == 0;

        if (isFizz&&isBuzz) {
            return "FizzBuzz";
        } else if (isFizz) {
            return "Fizz";
        } else if (isBuzz) {
            return "Buzz";
        } else {
            return String.valueOf(number);
        }
    }
}