package coinclicker.model;

public interface Game {
    void click();
    boolean buy(Upgrade upgrade);
    boolean canAfford(Upgrade upgrade);
    void addListener(GameListener listener);
    void removeListener(GameListener listener);
}
