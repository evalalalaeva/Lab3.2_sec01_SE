import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.IntStream;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FizzBuzzTest {

    private final FizzBuzz fizzBuzz = new FizzBuzz();

    private String expected(int n) {
        if (n % 15 == 0) return "FizzBuzz"; //เช็ค 15ก่อน 3 เพาะว่าถ้าหาร 3ลงตัวจะเป็น Fizz เฉยๆ
        if (n % 3 == 0) return "Fizz";
        if (n % 5 == 0) return "Buzz";
        return String.valueOf(n);
    }

    // ชุดตัวเลข 1–100 ไว้ป้อนให้ข้างบน
    @ParameterizedTest(name = "convert({0}) = {1}")
    @MethodSource("numbers1to100")
    @DisplayName("ทดสอบตัวเลข 1 ถึง 100 ทุกตัว")
    void shouldConvertEveryNumberFrom1To100(int number, String expected) {
        assertEquals(expected, fizzBuzz.convert(number));
    }

    static Stream<Object[]> numbers1to100() {
        return IntStream.rangeClosed(1, 100)
                .mapToObj(n -> new Object[]{n, new FizzBuzzTest().expected(n)});
    }

    // เทสเคสสำคัญ
    @DisplayName("เลขหารด้วย 3 ลงตัว -> Fizz")
    void multiplesOf3ReturnFizz() {
        assertEquals("Fizz", fizzBuzz.convert(3));
        assertEquals("Fizz", fizzBuzz.convert(6));
        assertEquals("Fizz", fizzBuzz.convert(99));
    }

    @Test
    @DisplayName("เลขหารด้วย 5 ลงตัว -> Buzz")
    void multiplesOf5ReturnBuzz() {
        assertEquals("Buzz", fizzBuzz.convert(5));
        assertEquals("Buzz", fizzBuzz.convert(10));
        assertEquals("Buzz", fizzBuzz.convert(100));
    }

    @Test
    @DisplayName("เลขหารด้วย 3 และ 5 ลงตัว -> FizzBuzz")
    void multiplesOf15ReturnFizzBuzz() {
        assertEquals("FizzBuzz", fizzBuzz.convert(15));
        assertEquals("FizzBuzz", fizzBuzz.convert(30));
        assertEquals("FizzBuzz", fizzBuzz.convert(90));
    }

    @Test
    @DisplayName("เลขทั่วไป -> แสดงตัวเลขเดิม")
    void nonMultiplesReturnNumber() {
        assertEquals("1", fizzBuzz.convert(1));
        assertEquals("2", fizzBuzz.convert(2));
        assertEquals("98", fizzBuzz.convert(98));
    }
}