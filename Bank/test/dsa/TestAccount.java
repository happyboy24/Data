package dsa;

import static org.junit.jupiter.api.Assertions.*;

import Bank.Exception.InvalidAmountException;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class TestAccount {
   private Account monarchs;

@BeforeEach
public void setUp(){
    monarchs = new Account();
}

    @Test
    public void testAccountIsEmpty() {
        Account monarchs = new Account();
        assertEquals(0, monarchs.getBalance());
    }
    @Test
    public void depositIs200_balanceIs200() {
        Account monarchs = new Account();
        monarchs.deposit(200);
        assertEquals(200, monarchs.getBalance());
    }
    @Test
    public void depositIs200then500_balanceis700() {
        Account monarchs = new Account();
        monarchs.deposit(200);
        monarchs.deposit(500);
        assertEquals(700, monarchs.getBalance());

    }
    @Test
    public void depositNegativeAmount_throwsException() {
        Account monarchs = new Account();
        monarchs.deposit(-1000);
        assertThrows(InvalidAmountException.class, () -> monarchs.deposit(-1000));

    }
}
