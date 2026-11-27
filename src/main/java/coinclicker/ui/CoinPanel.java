package coinclicker.ui;

import coinclicker.model.GameListener;
import coinclicker.model.Game;
import coinclicker.model.Upgrade;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class CoinPanel extends JPanel implements GameListener {
    private final JLabel coinLabel = new JLabel("Coins: 0");

    public CoinPanel(Game state) {
        JButton coinButton = new JButton("CLICK");
        coinButton.addActionListener(event -> state.click());
        add(coinLabel);
        add(coinButton);
        state.addListener(this);
    }

    @Override public void onCoinsChanged(long coins)    { coinLabel.setText("Coins: " + coins); }
    @Override public void onUpgradePurchased(Upgrade upgrade) { }
}
