package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@RunWith(Parameterized.class)
public class BurgerGetPriceTest {

    private final Bun bun;
    private final List<Ingredient> ingredients;
    private final float expectedPrice;

    public BurgerGetPriceTest(Bun bun, List<Ingredient> ingredients, float expectedPrice) {
        this.bun = bun;
        this.ingredients = ingredients;
        this.expectedPrice = expectedPrice;
    }

    @Parameterized.Parameters(name = "Тестовые данные: ожидаемая цена {2}")
    public static Object[][] getTestData() {
        Bun bun = mock(Bun.class);
        when(bun.getPrice()).thenReturn(100f);

        Ingredient sauce = mock(Ingredient.class);
        when(sauce.getPrice()).thenReturn(50f);

        Ingredient filling = mock(Ingredient.class);
        when(filling.getPrice()).thenReturn(150f);

        return new Object[][]{
                // булочка, ингредиенты, ожидаемая цена
                {bun, Collections.emptyList(), 200f},          // только булка: 100 * 2
                {bun, Collections.singletonList(sauce), 250f}, // булка + соус
                {bun, Arrays.asList(sauce, filling), 400f},    // булка + соус + начинка
        };
    }

    @Test
    public void getPriceSumsBunTwiceAndAllIngredients() {
        Burger burger = new Burger();
        burger.setBuns(bun);
        ingredients.forEach(burger::addIngredient);

        assertEquals(expectedPrice, burger.getPrice(), 0.001f);
    }
}