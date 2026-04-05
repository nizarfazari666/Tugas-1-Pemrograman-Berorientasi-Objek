/* Casting menggunakan tipe data primitif */
public class Casting1 {
    public static void main(String[] args) {
        int a = 5, b = 6;
        float d = 2.0f, e = 3.2f;
        char g = '5';
        double k = 3.14;

        System.out.println((float)a); // int ke float
        System.out.println((double)b); // int ke double
        System.out.println((int)d);    // float ke int
        System.out.println((double)e); // float ke double
        System.out.println((int)g);    // char ke int (ASCII)
        System.out.println((float)g);  // char ke float (ASCII)
        System.out.println((double)g); // char ke double (ASCII)
        System.out.println((int)k);    // double ke int
        System.out.println((float)k);  // double ke float
    }
}