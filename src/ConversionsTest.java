import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ConversionsTest {
    @Test
    public void euroToDollar(){
        Conversions conversion = new Conversions();
        double euro1 = 100.50;
        double euro2 = -250.40;

        assertEquals(118.59, conversion.euroToDollar(euro1));
        assertEquals(-295.472, conversion.euroToDollar(euro2));
    }
}
