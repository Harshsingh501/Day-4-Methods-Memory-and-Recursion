public class PowerSet {

    public static void generateSubsets(String str, int index, String current) {

        // Base case
        if (index == str.length()) {
            System.out.println(current);
            return;
        }

        // Include current character
        generateSubsets(str, index + 1, current + str.charAt(index));

        // Exclude current character
        generateSubsets(str, index + 1, current);
    }

    public static void main(String[] args) {
        String str = "Harsh";
        generateSubsets(str, 0, "");
    }
}