public class Oper1 {
    public static void main(String[] args) {
        int n = 10; /* 1010 dalam biner */
        int x = 1;  /* 0001 */
        int y = 2;  /* 0010 */

        System.out.println("n = " + n);
        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("n & 8 = " + (n & 8));   /* 1010 AND 1000 = 1000 (8) */
        System.out.println("x & ~8 = " + (x & ~8)); /* bitwise NOT dan AND */
        System.out.println("y << 2 = " + (y << 2)); /* geser kiri: 2*2^2 = 8 */
        System.out.println("y >> 3 = " + (y >> 3)); /* geser kanan: 2/2^3 = 0 */
    }
}