public class NestedLoopFix {
    public static void main(String[] args) {
        int i = 0;

        while (i < 8) {
            do {
                i++;
                if (i == 3) {
                  
                    break;
                }
                System.out.println(i);
                
            } while (i < 5);

          
        }
    }
}