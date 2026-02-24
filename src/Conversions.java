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
        return "";
    }
}
