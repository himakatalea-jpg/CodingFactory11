package gr.aueb.cf.ch2;

/**
 * demo for int wrapper classes
 */
public class IntApp {
    public static void main(String[] args) {
        System.out.printf("type: int, Size: %d, Min: %,d, Max: %,d\n", Integer.BYTES, Integer.MIN_VALUE, Integer.MAX_VALUE);
        System.out.printf("type: byte, Size: %d, Min: %,d, Max: %,d\n", Byte.BYTES, Byte.MIN_VALUE, Byte.MAX_VALUE);
        System.out.printf("type: short, Size: %d, Min: %,d, Max: %,d\n", Short.BYTES, Short.MIN_VALUE, Short.MAX_VALUE);
        System.out.printf("type: long, Size: %d, Min: %,d, Max: %,d\n", Long.BYTES, Long.MIN_VALUE, Long.MAX_VALUE);
    }
}
