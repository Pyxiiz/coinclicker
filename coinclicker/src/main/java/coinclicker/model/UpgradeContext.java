package coinclicker.model;

public interface UpgradeContext {
    Wallet getWallet();
    void addCoinsPerClick(long amount);
    void addCoinsPerSecond(long amount);
    void multiplyBy(double factor);
}
