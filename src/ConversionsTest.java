//Artem Shnyrov 3165208

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ConversionsTest {
    @Test
    public void euroToDollar(){
        Conversions conversion = new Conversions();
        double euro1 = 100.50;
        double euro2 = -250.40;
        double euro3 = 0.0;

        assertEquals(118.59, conversion.euroToDollar(euro1), 0.05);
        assertEquals(-295.472, conversion.euroToDollar(euro2), 0.05);
        assertEquals(0.0, conversion.euroToDollar(euro3), 0);
    }

    @Test
    public void dollarToEuro(){
        Conversions conversion = new Conversions();
        double dollar1 = 56.34;
        double dollar2 = -71.8;
        double dollar3 = 0.0;

        assertEquals(47.889, conversion.dollarToEuro(dollar1), 0.05);
        assertEquals(-61.03, conversion.dollarToEuro(dollar2), 0.05);
        assertEquals(0.0, conversion.dollarToEuro(dollar3), 0);
    }

    @Test
    public void stringToInteger(){
        Conversions conversion = new Conversions();
        String val1 = "123";
        String val2 = "-72";
        String val3 = "abc";

        assertEquals(123, conversion.stringToInteger(val1));
        assertEquals(-72, conversion.stringToInteger(val2));
        assertEquals(0, conversion.stringToInteger(val3));
    }

    @Test
    public void integerToString(){
        Conversions conversion = new Conversions();
        int val1 = 123;
        int val2 = -213;
        int val3 = 0;

        assertEquals("123", conversion.integerToString(val1));
        assertEquals("-213", conversion.integerToString(val2));
        assertEquals("0", conversion.integerToString(val3));
    }

    @Test
    public void switchCase(){
        Conversions conversion = new Conversions();

        assertEquals("123ABCxyz", conversion.switchCase());
    }
}
