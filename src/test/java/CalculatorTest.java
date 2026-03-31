import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class CalculatorTest {
    @Mock
    Adder adder;

    @InjectMocks
    Calculator calculator;

    @BeforeEach
    void setUp() {
        Mockito.doAnswer(invocation -> (int) invocation.getArgument(0) + (int) invocation.getArgument(1))
                .when(adder)
                .add(Mockito.anyInt(), Mockito.anyInt());
    }

    @Test
    void add() {
        Assertions.assertThat(calculator.add(1, 2))
                .isEqualTo(3);
        Mockito.verify(adder, Mockito.times(1))
                .add(Mockito.anyInt(), Mockito.anyInt());
    }

    @Test
    void subtract() {
        Assertions.assertThat(calculator.subtract(1, 2))
                .isEqualTo(-1);
        Mockito.verify(adder, Mockito.times(1))
                .add(Mockito.anyInt(), Mockito.anyInt());
    }

    @Test
    void multiply() {
        Assertions.assertThat(calculator.multiply(2, -3))
                .isEqualTo(-6);
        Mockito.verify(adder, Mockito.times(6))
                .add(Mockito.anyInt(), Mockito.anyInt());
        Mockito.verify(adder, Mockito.times(3))
                .add(Mockito.anyInt(), Mockito.eq(1));
    }
}