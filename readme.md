Strategy Pattern
Our project uses the Strategy pattern to calculate upgrade prices in different ways. 
The CostStrategy interface defines pricing, and LinearCost and ExponentialCost implement 
different calculations. Each upgrade receives a pricing strategy when it’s created. This 
lets us change how its price grows without changing the upgrade’s purchase logic.

Observer Pattern
We used the Observer pattern to keep the interface updated when the game changes. GameState
manages a list of listeners through the GameListener interface, and CoinPanel and ShopPanel
register as listeners. When coins change or an upgrade is purchased, the game notifies these 
panels so they can update the displayed balance, prices, and buttons.

Template Method Pattern
We used the Template Method pattern in the Upgrade class. Its purchase() method defines the 
shared steps for buying an upgrade: attempt to spend coins, then increase the upgrade level 
and apply its effect only if spending succeeds. The subclasses supply different effects: 
ClickPowerUpgrade improves clicking, AutoClickerUpgrade adds passive income, and MultiplierUpgrade
multiplies earnings. This avoids repeating the purchase process in every upgrade class.

Factory Pattern
We used a Factory to create upgrades. UpgradeFactory defines create(id) and createAll(), and
RegistryUpgradeFactory implements it with a map of ids to suppliers. Main registers each upgrade
there, so the shop only asks the factory for upgrades and never uses "new" on a concrete upgrade
class. Adding an upgrade means registering one more entry, with no changes to the shop or the game.

Decorator Pattern
We used the Decorator pattern to change prices without touching the pricing algorithms.
DiscountedCost implements CostStrategy and also wraps another CostStrategy. It asks the wrapped
strategy for the price and scales it by a factor. Because it has the same interface as what it wraps,
it can be stacked, and Upgrade does not know it is there. In Main the Auto Miner uses
new DiscountedCost(new ExponentialCost(1.15), 0.8), a 20% discount. This is different from
Strategy: Strategy picks the pricing algorithm, while Decorator wraps one to change its result.

Dependency Injection and Coding to Abstractions
Main is the composition root: it is the only place that creates concrete classes and wires them
together. Everything else receives what it needs through its constructor and only knows an interface.
The panels depend on the Game interface, not GameState, so they only see the actions and events the UI
needs (click, buy, canAfford, add/remove listener). Upgrades depend on the UpgradeContext interface,
so they can only touch the wallet and the three game stats. GameState implements both. An upgrade's
name and base cost come from an UpgradeSpec, and its effect size (+1 per click, x1.5, and so on) is a
constructor argument, so nothing about a specific upgrade is hardcoded in its class. Behavior differs
through polymorphism (Upgrade subclasses, CostStrategy, GameListener), so there are no if/else or
switch chains that pick behavior by type.
