package coinclicker;

import coinclicker.cost.DiscountedCost;
import coinclicker.cost.ExponentialCost;
import coinclicker.cost.LinearCost;
import coinclicker.factory.RegistryUpgradeFactory;
import coinclicker.model.AutoClickerUpgrade;
import coinclicker.model.ClickPowerUpgrade;
import coinclicker.model.CoinWallet;
import coinclicker.model.GameState;
import coinclicker.model.MultiplierUpgrade;
import coinclicker.model.UpgradeSpec;
import coinclicker.ui.CoinPanel;
import coinclicker.ui.GameLoop;
import coinclicker.ui.GameWindow;
import coinclicker.ui.ShopPanel;
import coinclicker.ui.SwingGameLoop;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::start);
    }

    private static void start() {
        RegistryUpgradeFactory factory = new RegistryUpgradeFactory();
        factory.register("click-power", () -> new ClickPowerUpgrade(
                new UpgradeSpec("Stronger Fingers", 10, new LinearCost()), 1));
        factory.register("auto-miner", () -> new AutoClickerUpgrade(
                new UpgradeSpec("Auto Miner", 50, new DiscountedCost(new ExponentialCost(1.15), 0.8)), 1));
        factory.register("golden-touch", () -> new MultiplierUpgrade(
                new UpgradeSpec("Golden Touch", 500, new ExponentialCost(2.0)), 1.5));

        GameState state = new GameState(new CoinWallet());
        GameLoop loop = new SwingGameLoop(1000, state::tick);

        GameWindow window = new GameWindow(
                new CoinPanel(state),
                new ShopPanel(state, factory.createAll()));

        loop.start();
        window.setVisible(true);
    }
}
