//Artem Shnyrov 3165208

public class Conversions {
    public double euroToDollar(double euro){
        return euro * 1.18;
    }

    public double dollarToEuro(double dollar){
        return dollar * 0.85;
    }

    public int stringToInteger(String val){
        try{
            return Integer.parseInt(val);
        }catch (NumberFormatException e){
            return 0;
        }
    }

    public String integerToString(int val){
        return Integer.toString(val);
    }

    public String switchCase(){
        String input = "123abcXYZ"; // example input
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (Character.isUpperCase(ch)) {
                result.append(Character.toLowerCase(ch));
            } else if (Character.isLowerCase(ch)) {
                result.append(Character.toUpperCase(ch));
            } else {
                result.append(ch); // leave non-letter characters unchanged
            }
        }

        return result.toString();
    }
}
