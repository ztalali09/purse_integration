package izly;

import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import izly.exceptions.*;

public class PurseIntegrationTest {

    @Test
    public void testTransactionsAndSecurity() throws Exception {
        Random random = new Random();
        CodeSecret codeSecret = CodeSecret.createCodeSecret(random);
        String validCode = codeSecret.revelerCode();
        String wrongCode = "0000";
        if (validCode.equals(wrongCode))
            wrongCode = "1111";

        Purse purse = new Purse(100, 10, codeSecret);

        purse.credit(50);
        assertEquals(50, purse.getSolde());

        purse.debit(20, validCode);
        assertEquals(30, purse.getSolde());

        final String finalWrongCode = wrongCode;
        assertThrows(RejetDebitCodeFaux.class, () -> purse.debit(5, finalWrongCode));

        assertEquals(30, purse.getSolde());
    }
}
