public class Incr {
    public static void main(String[] args) {
        int i, j;
        i = 3;
        j = i++; // j mendapat nilai i dulu (3), baru i bertambah menjadi 4
        System.out.println("Nilai i : " + (++i) + "\nNilai j: " + j);
        // ++i artinya i bertambah dulu menjadi 5 sebelum dicetak
    }
}