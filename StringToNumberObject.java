import java.util.*;

public class StringToNumberObject {
    public static void main(String[] args) {
      
        String intString = "123";
        String doubleString = "45.67";

        
        Integer intObj = Integer.valueOf(intString);
        Long longObj = Long.valueOf(intString);
        Double doubleObj = Double.valueOf(doubleString);
        Float floatObj = Float.valueOf(doubleString);

        
        System.out.println("String object: " + intString);
        System.out.println("Integer object: " + intObj + "  (" + intObj.getClass().getSimpleName() + ")");
        System.out.println("Long object:    " + longObj + "  (" + longObj.getClass().getSimpleName() + ")");

        System.out.println();
        System.out.println("String object: " + doubleString);
        System.out.println("Double object: " + doubleObj + "  (" + doubleObj.getClass().getSimpleName() + ")");
        System.out.println("Float object:  " + floatObj + "  (" + floatObj.getClass().getSimpleName() + ")");
    }
}
