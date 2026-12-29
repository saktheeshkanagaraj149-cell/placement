public class Main {
    public static void main(String[] args) {
        
        Object numberObject = Integer.valueOf(123);
        Integer number = (Integer) numberObject;

        String numberText = number.toString();
        System.out.println("Integer to String: " + numberText);

  
        Object textObject = "456";
        String text = (String) textObject;
        Integer convertedNumber = Integer.valueOf(text);
        System.out.println("String to Integer: " + convertedNumber);
    }
}
