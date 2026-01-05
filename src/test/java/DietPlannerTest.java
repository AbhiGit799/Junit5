import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DietPlannerTest {

    private DietPlanner dietPlanner;

    @BeforeEach
    void setup()
    {
        this.dietPlanner = new DietPlanner(20,30,50);
    }

    @AfterEach
    void afterEach()
    {
        System.out.println("A unit test was finished");
    }

    @RepeatedTest(value = 10,name=RepeatedTest.LONG_DISPLAY_NAME)
    void should_ReturnCorrectDietPlan_When_CorrectCoder()
    {
        Coder coder = new Coder(1.82,75.0,26,Gender.MALE);
        DietPlan actual = dietPlanner.calculateDiet(coder);
        DietPlan expected = new DietPlan(2202,110,73,275);

        assertAll(
                ()->assertEquals(expected.getCalories(),actual.getCalories()),
                ()->assertEquals(expected.getProtein(),actual.getProtein()),
                ()->assertEquals(expected.getFat(),actual.getFat()),
                ()->assertEquals(expected.getCarbohydrate(),actual.getCarbohydrate())
        );
    }

}
