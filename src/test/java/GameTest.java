import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GameTest {
    Game game = new Game();

    Player player1 = new Player(1, "Оля", 100);
    Player player2 = new Player(2, "Игорь", 80);
    Player player3 = new Player(3, "Аня", 100);

    @Test
    public void shouldWinFirstPlayer() {
        game.register(player1);
        game.register(player2);

        int expected = 1;
        int actual = game.round("Оля", "Игорь");

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldWinSecondPlayer() {
        game.register(player1);
        game.register(player2);

        int expected = 2;
        int actual = game.round("Игорь", "Оля");

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldBeDraw() {
        game.register(player1);
        game.register(player3);

        int expected = 0;
        int actual = game.round("Оля", "Аня");

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldThrowExceptionIfFirstPlayerNotRegistered() {
        game.register(player2);

        Assertions.assertThrows(NotRegisteredException.class, () -> {
            game.round("Оля", "Игорь");
        });
    }

    @Test
    public void shouldThrowExceptionIfSecondPlayerNotRegistered() {
        game.register(player1);

        Assertions.assertThrows(NotRegisteredException.class, () -> {
            game.round("Оля", "Игорь");
        });
    }

    @Test
    public void shouldThrowExceptionIfBothPlayersNotRegistered() {
        Assertions.assertThrows(NotRegisteredException.class, () -> {
            game.round("Оля", "Игорь");
        });
    }
}
