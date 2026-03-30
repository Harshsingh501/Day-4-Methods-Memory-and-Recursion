public class TowerOfHanoi {

    public static void solveHanoi(int n, char source, char auxiliary, char destination) {

        // Base case
        if (n == 1) {
            System.out.println("Move disk 1 from " + source + " to " + destination);
            return;
        }

        //  Move n-1 disks from source → auxiliary
        solveHanoi(n - 1, source, destination, auxiliary);

        // Move nth disk from source → destination
        System.out.println("Move disk " + n + " from " + source + " to " + destination);

        //  Move n-1 disks from auxiliary → destination
        solveHanoi(n - 1, auxiliary, source, destination);
    }

    public static void main(String[] args) {
        int n = 3;
        solveHanoi(n, 'S', 'A', 'D');
    }
}