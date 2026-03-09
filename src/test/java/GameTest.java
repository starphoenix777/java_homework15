import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GameTest {

    private Game game;
    private Player player1;
    private Player player2;
    private Player player3;

    @BeforeEach
    void setUp() {
        game = new Game();

        player1 = new Player(1, "Vasya", 10);
        player2 = new Player(2, "Petya", 20);
        player3 = new Player(3, "Kolya", 10);

        game.register(player1);
        game.register(player2);
        game.register(player3);
    }

    @Test
    void shouldReturn1WhenFirstPlayerStronger() {
        int actual = game.round("Petya", "Vasya");
        int expected = 1;

        assertEquals(expected, actual);
    }

    @Test
    void shouldReturn2WhenSecondPlayerStronger() {
        int actual = game.round("Vasya", "Petya");
        int expected = 2;

        assertEquals(expected, actual);
    }

    @Test
    void shouldReturn0WhenStrengthEquals() {
        int actual = game.round("Vasya", "Kolya");
        int expected = 0;

        assertEquals(expected, actual);
    }

    @Test
    void shouldThrowWhenFirstPlayerNotRegistered() {
        assertThrows(NotRegisteredException.class, () -> {
            game.round("Unknown", "Vasya");
        });
    }

    @Test
    void shouldThrowWhenSecondPlayerNotRegistered() {
        assertThrows(NotRegisteredException.class, () -> {
            game.round("Vasya", "Unknown");
        });
    }

    @Test
    void shouldThrowWhenBothPlayersNotRegistered() {
        assertThrows(NotRegisteredException.class, () -> {
            game.round("Unknown1", "Unknown2");
        });
    }
}

