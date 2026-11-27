package coinclicker.ui;

import coinclicker.model.Game;
import coinclicker.model.GameListener;
import coinclicker.model.Upgrade;

import java.util.ArrayList;
import java.util.List;

/** Test double: lets the UI be tested without a real GameState. */
class FakeGame implements Game {
    int clicks;
    boolean affordable;
    final List<Upgrade> bought = new ArrayList<>();
    final List<GameListener> listeners = new ArrayList<>();

    @Override public void click() { clicks++; }
    @Override public boolean buy(Upgrade upgrade) { bought.add(upgrade); return true; }
    @Override public boolean canAfford(Upgrade upgrade) { return affordable; }
    @Override public void addListener(GameListener listener) { listeners.add(listener); }
    @Override public void removeListener(GameListener listener) { listeners.remove(listener); }
}
