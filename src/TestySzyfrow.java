import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestySzyfrow {
    @Test
    void testSzyfrujGADEROPOLUKI(){
        Assertions.assertEquals("BADC", szyfryGwaderopoluki.szyfruj("ABCD", "ABCD"));
    }
    @Test
    void testJezeliSzyfrJestPusty(){
        Assertions.assertEquals("", szyfryGwaderopoluki.szyfruj("", ""));
    }
    @Test
    void testSzyfrujGADEROPOLUKIBezNiektorych(){
        Assertions.assertEquals("BADCE", szyfryGwaderopoluki.szyfruj("ABCD", "ABCDE"));
    }

}
