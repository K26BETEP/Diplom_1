package praktikum;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class BurgerTest {

    @Test
    public void setBunsSavesBun() {
        Burger burger = new Burger();
        Bun bun = mock(Bun.class);

        burger.setBuns(bun);

        assertEquals("Метод setBuns должен сохранять переданную булочку",
                bun, burger.bun);
    }

    @Test
    public void addIngredientIncreasesListSize() {
        Burger burger = new Burger();
        Ingredient ingredient = mock(Ingredient.class);

        burger.addIngredient(ingredient);

        assertEquals(1, burger.ingredients.size());
    }

    @Test
    public void addIngredientAddsExactIngredient() {
        Burger burger = new Burger();
        Ingredient ingredient = mock(Ingredient.class);

        burger.addIngredient(ingredient);

        assertEquals(ingredient, burger.ingredients.get(0));
    }

    @Test
    public void removeIngredientDecreasesListSize() {
        Burger burger = new Burger();
        Ingredient ingredient = mock(Ingredient.class);
        burger.addIngredient(ingredient);

        burger.removeIngredient(0);

        assertEquals(0, burger.ingredients.size(0));
    }

    @Test
    public void removeIngredientDeletesCorrectIngredient() {
        Burger burger = new Burger();
        Ingredient first = mock(Ingredient.class);
        Ingredient second = mock(Ingredient.class);
        burger.addIngredient(first);
        burger.addIngredient(second);

        burger.removeIngredient(0);

        assertEquals(second, burger.ingredients.get(0));
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void removeIngredientWithWrongIndexThrowsException() {
        Burger burger = new Burger();

        burger.removeIngredient(0);
    }

    @Test
    public void moveIngredientPutsTargetToNewPosition() {
        Burger burger = new Burger();
        Ingredient sauce = mock(Ingredient.class);
        Ingredient filling = mock(Ingredient.class);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        burger.moveIngredient(0, 1);

        assertEquals(filling, burger.ingredients.get(0));
    }

    @Test
    public void moveIngredientShiftsOtherIngredient() {
        Burger burger = new Burger();
        Ingredient sauce = mock(Ingredient.class);
        Ingredient filling = mock(Ingredient.class);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        burger.moveIngredient(0, 1);

        assertEquals(sauce, burger.ingredients.get(1));
    }
    @Test
    public void getReceiptReturnsCorrectReceipt() {
        Burger burger = new Burger();

        Bun bun = mock(Bun.class);
        when(bun.getName()).thenReturn("black bun");
        when(bun.getPrice()).thenReturn(100f);
        burger.setBuns(bun);

        Ingredient sauce = mock(Ingredient.class);
        when(sauce.getName()).thenReturn("hot sauce");
        when(sauce.getType()).thenReturn(IngredientType.SAUCE);
        when(sauce.getPrice()).thenReturn(200f);
        burger.addIngredient(sauce);

        String expected = String.format(
                "(==== black bun ====)%n" +
                        "= sauce hot sauce =%n" +
                        "(==== black bun ====)%n" +
                        "%nPrice: %f%n", 400f);

        assertEquals(expected, burger.getReceipt());
    }
}