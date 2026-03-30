public class CallStackDemo {

    
    public static void countDown(int n) {
        if (n == 0) return;

        System.out.println(n);   
        countDown(n - 1);
    }

  
    public static void countUp(int n) {
        if (n == 0) return;

        countUp(n - 1);           
        System.out.println(n);   
    }

    public static void main(String[] args) {
        System.out.println("Count Down:");
        countDown(5);

        System.out.println("Count Up:");
        countUp(5);
    }
}