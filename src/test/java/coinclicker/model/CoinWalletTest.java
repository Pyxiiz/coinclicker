package coinclicker.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CoinWalletTest {

    @Test void addIncreasesBalance() {
        Wallet wallet = new CoinWallet();
        wallet.add(5);
        assertEquals(5, wallet.getBalance());
    }

    @Test void addRejectsNegativeAmounts() {
        Wallet wallet = new CoinWallet();
        assertThrows(IllegalArgumentException.class, () -> wallet.add(-1));
    }

    @Test void spendFailsWhenBroke() {
        Wallet wallet = new CoinWallet();
        assertFalse(wallet.trySpend(5));
        assertEquals(0, wallet.getBalance());
    }

    @Test void spendSucceedsAndDeducts() {
        Wallet wallet = new CoinWallet();
        wallet.add(10);
        assertTrue(wallet.trySpend(4));
        assertEquals(6, wallet.getBalance());
    }
}
