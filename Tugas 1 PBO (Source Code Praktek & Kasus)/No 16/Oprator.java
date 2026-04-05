public class Oprator {
    public static void main(String[] args) {
        boolean bool1, bool2, tf;
        int i, j, hsl;
        float x, y, res;

        System.out.println("Operasi Boolean:");
        bool1 = true; bool2 = false;
        tf = bool1 && bool2; System.out.println("AND: " + tf);
        tf = bool1 || bool2; System.out.println("OR: " + tf);
        tf = !bool1;         System.out.println("NOT: " + tf);
        tf = bool1 ^ bool2;  System.out.println("XOR: " + tf);

        System.out.println("\nOperasi Numerik:");
        i = 5; j = 2;
        hsl = i + j; System.out.println("Tambah: " + hsl);
        hsl = i - j; System.out.println("Kurang: " + hsl);
        hsl = i * j; System.out.println("Kali: " + hsl);
        hsl = i / j; System.out.println("Bagi Bulat: " + hsl);
        hsl = i % j; System.out.println("Modulo: " + hsl);

        System.out.println("\nOperasi Relasional:");
        tf = (i == j); System.out.println("== : " + tf);
        tf = (i != j); System.out.println("!= : " + tf);
        tf = (i < j);  System.out.println("<  : " + tf);
        tf = (i > j);  System.out.println(">  : " + tf);
    }
}