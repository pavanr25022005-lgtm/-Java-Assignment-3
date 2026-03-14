package StringsHashingandBitManupullation;

public class CountSetBits {
    public static void main(String[] args) {
        int num = 5;
        int count = 0;

        while (num > 0) {
            count += num & 1;  // check last bit
            num = num >> 1;    // right shift
        }

        System.out.println("Number of set bits: " + count);
    }
}
