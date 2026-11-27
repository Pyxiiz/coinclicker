package coinclicker.model;

import java.util.ArrayList;
import java.util.List;

public class GameState implements Game, UpgradeContext {
    private final Wallet wallet;                       // injected
    private final List<GameListener> listeners = new ArrayList<>();
    private long coinsPerClick = 1;
    private long coinsPerSecond = 0;
    private double multiplier = 1.0;

    public GameState(Wallet wallet) {
        this.wallet = wallet;
    }

    @Override public void addListener(GameListener listener)    { listeners.add(listener); }
    @Override public void removeListener(GameListener listener) { listeners.remove(listener); }

    @Override
    public void click() {
        wallet.add(Math.round(coinsPerClick * multiplier));
        notifyCoinsChanged();
    }

    public void tick() {
        wallet.add(Math.round(coinsPerSecond * multiplier));
        notifyCoinsChanged();
    }

    @Override
    public boolean canAfford(Upgrade upgrade) {
        return wallet.getBalance() >= upgrade.currentCost();
    }

    @Override
    public boolean buy(Upgrade upgrade) {
        if (!upgrade.purchase(this)) return false;
        notifyCoinsChanged();
        listeners.forEach(listener -> listener.onUpgradePurchased(upgrade));
        return true;
    }

    private void notifyCoinsChanged() {
        long balance = wallet.getBalance();
        listeners.forEach(listener -> listener.onCoinsChanged(balance));
    }

    @Override public Wallet getWallet()             { return wallet; }
    @Override public void addCoinsPerClick(long amount)  { coinsPerClick += amount; }
    @Override public void addCoinsPerSecond(long amount) { coinsPerSecond += amount; }
    @Override public void multiplyBy(double factor)      { multiplier *= factor; }
    public long getCoinsPerClick()        { return coinsPerClick; }
    public long getCoinsPerSecond()       { return coinsPerSecond; }
    public double getMultiplier()         { return multiplier; }
}
