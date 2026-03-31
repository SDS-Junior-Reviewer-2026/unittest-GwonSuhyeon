import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CalculatorTest {

    @Mock
    Adder adder;

    @InjectMocks
    Calculator calculator;

    @BeforeEach
    void setUp() {
        // adder.add(a, b), adder.add(a, -b), adder.add(result, a)에 공통
        when(adder.add(anyInt(), anyInt())).thenAnswer(invocation -> {
            int firstArgument = invocation.getArgument(0);
            int secondArgument = invocation.getArgument(1);
            return firstArgument + secondArgument;
        });
    }

    @Test
    void add() {
        // 기댓값
        int expected = 7;

        // 동작
        int result = calculator.add(4, 3);

        // 검증
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void subtract() {
        // 기댓값
        int expected = 10;

        // 동작
        int result = calculator.subtract(20, 10);

        // 검증
        assertThat(result).isEqualTo(expected);

    }

    @Test
    void multiply() {
//        // i = adder.add(i, 1)에 대한 stub 설정 // 안 필요한 거 같은데 ...
//        when(adder.add(anyInt(), eq(1))).thenAnswer(invocation -> {
//            int firstArgument = invocation.getArgument(0);
//            return firstArgument + 1;
//        });

        // 기댓값
        int expected = 100;

        // 동작
        int result = calculator.multiply(25, 4);

        // 검증
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void divide() {
        int expected = 5;
        int result = calculator.divide(10, 2);
        assertThat(result).isEqualTo(expected);
    }
}