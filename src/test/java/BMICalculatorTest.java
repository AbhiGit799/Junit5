import org.junit.jupiter.api.*;
import org.junit.jupiter.api.condition.DisabledOnOs;
import org.junit.jupiter.api.condition.OS;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.api.function.Executable;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;


public class BMICalculatorTest {
    private String environment = "prod";

    @BeforeAll
    static void beforeAll()
    {
        System.out.println("Before All Unit Tests");
    }

    @AfterAll
    static void afterall()
    {
        System.out.println("After all unit tests");
    }

    @Nested
    class IsDietRecommendedTest{
        @ParameterizedTest(name="weight={0},height={1}")
        @CsvFileSource(resources="/diet-recommended-input-data.csv",numLinesToSkip=1)
        void should_ReturnTrue_When_DietRecommended(Double coderWeight,Double coderHeight)
        {
            double weight = coderWeight;
            double height = coderHeight;

            boolean recommended = BMICalculator.isDietRecommended(weight,height);

            assertTrue(recommended);
        }

        @Test
        void should_ReturnFalse_When_DietNotRecommended()
        {
            double weight = 50.0;
            double height = 1.92;
            boolean recommended = BMICalculator.isDietRecommended(weight,height);
            assertFalse(recommended);
        }

        @Test
        void should_ThrowArthimeticException_When_HeightZero()
        {
            double weight = 50.0;
            double height = 0.00;

            Executable executable = ()->BMICalculator.isDietRecommended(weight,height);

            assertThrows(ArithmeticException.class,executable);

        }

    }


    @Nested
    class GetBMIScoresTests{
        @Test
        void shoudl_ReturnCorrectBMIScoreArray_When_CoderListNotEmpty()
        {
            List<Coder> coders = new ArrayList<>();
            coders.add(new Coder(1.80,60.0));
            coders.add(new Coder(1.82,98.0));
            coders.add(new Coder(1.82,64.7));

            double [] expected = {18.52,29.59,19.53};
            double[] bmiScores = BMICalculator.getBMIScores(coders);

            assertArrayEquals(expected,bmiScores);


        }
    }

    @Nested
    @DisplayName("{} {{}} sample inner class display name")
    class FindCoderWithWorstBMITests{
        @Test
        @DisplayName(">>> sample method display name")
        @DisabledOnOs(OS.LINUX)
        void should_ReturnCoderWithWorstBMI_When_CoderListNotEmpty()
        {
            List<Coder> coders = new ArrayList<>();
            coders.add(new Coder(1.80,60.0));
            coders.add(new Coder(1.82,98.0));
            coders.add(new Coder(1.82,64.7));

            Coder coderWorstsBMI = BMICalculator.findCoderWithWorstBMI(coders);

            assertAll(
                    ()->assertEquals(1.82,coderWorstsBMI.getHeight()),
                    ()->assertEquals(98.0,coderWorstsBMI.getWeight())
            );
        }


        @Test
        void should_ReturnCoderWithWorstBMIIn1Ms_When_CoderList_Has10000Elements()
        {
            assertTrue(BMICalculatorTest.this.environment.equals("prod"));
            List<Coder> coders = new ArrayList<>();

            for(int i=0;i<10000;i++)
            {
                coders.add(new Coder(1.0+i,10.0+i));
            }

            Executable executable = ()->BMICalculator.findCoderWithWorstBMI(coders);

            assertTimeout(Duration.ofMillis(500),executable);
        }


        @Test
        void should_ReturnNullWithWorstsBMICoder_When_CoderListEmpty()
        {
            List<Coder> coders = new ArrayList<>();

            Coder codeWorstBMI = BMICalculator.findCoderWithWorstBMI(coders);

            assertNull(codeWorstBMI);

        }
    }


}
