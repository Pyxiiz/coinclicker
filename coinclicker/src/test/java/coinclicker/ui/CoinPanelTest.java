package coinclicker.ui;

import org.junit.jupiter.api.Test;

import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.Component;
import static org.junit.jupiter.api.Assertions.*;

class CoinPanelTest {

    @Test void registersItselfAsAnObserverOfTheGame() {
        FakeGame game = new FakeGame();
        CoinPanel panel = new CoinPanel(game);
        assertTrue(game.listeners.contains(panel));
    }

    @Test void clickButtonCallsClickOnTheGameInterface() {
        FakeGame game = new FakeGame();
        CoinPanel panel = new CoinPanel(game);
        for (Component component : panel.getComponents()) {
            if (component instanceof JButton button) button.doClick();
        }
        assertEquals(1, game.clicks);
    }

    @Test void labelFollowsCoinChanges() {
        FakeGame game = new FakeGame();
        CoinPanel panel = new CoinPanel(game);
        panel.onCoinsChanged(42);
        JLabel label = null;
        for (Component component : panel.getComponents()) {
            if (component instanceof JLabel foundLabel) label = foundLabel;
        }
        assertEquals("Coins: 42", label.getText());
    }
}
