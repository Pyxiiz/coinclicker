package coinclicker.ui;

import coinclicker.model.GameListener;
import coinclicker.model.Game;
import coinclicker.model.Upgrade;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import javax.swing.ImageIcon;
import java.awt.Image;

import java.awt.Dimension;

import java.awt.Cursor;

import java.awt.BorderLayout;
import javax.swing.SwingConstants;

import java.awt.Font;

public class CoinPanel extends JPanel implements GameListener {
    private final JLabel coinLabel = new JLabel("Coins: 0");

    public CoinPanel(Game state) {
        setLayout(new BorderLayout());
        ImageIcon coinIcon = new ImageIcon(
                getClass().getResource("/assets/coin.png")
        );

        Image coinImage = coinIcon.getImage()
                .getScaledInstance(220, 220, Image.SCALE_SMOOTH);

        JButton coinButton = new JButton(new ImageIcon(coinImage));

        coinButton.setContentAreaFilled(false);
        coinButton.setBorderPainted(false);
        coinButton.setFocusPainted(false);

        Image pressedImage = coinIcon.getImage()
                .getScaledInstance(253, 253, Image.SCALE_SMOOTH);

        ImageIcon normalIcon = new ImageIcon(coinImage);
        ImageIcon largeIcon = new ImageIcon(pressedImage);

        coinButton.getModel().addChangeListener(event -> {
            if (coinButton.getModel().isPressed()) {
                coinButton.setIcon(largeIcon);
            } else {
                coinButton.setIcon(normalIcon);
            }
        });


        coinButton.setPreferredSize(new Dimension(280, 280));
        coinButton.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );



        coinButton.addActionListener(event -> state.click());
        coinLabel.setHorizontalAlignment(SwingConstants.CENTER);

        coinLabel.setFont(new Font("SansSerif", Font.BOLD, 28));

        add(coinLabel, BorderLayout.NORTH);
        add(coinButton, BorderLayout.CENTER);
        state.addListener(this);

    }

    @Override public void onCoinsChanged(long coins)    { coinLabel.setText("Coins: " + coins); }
    @Override public void onUpgradePurchased(Upgrade upgrade) { }
}
