import com.uas.algo.Shell;
public class RunTests {
    static void run(String title, String... inputs) {
        System.out.println("##### " + title);
        Shell s = new Shell();
        StringBuilder sb = new StringBuilder(s.start());
        for (String in : inputs) { sb.append(in).append("\n"); sb.append(s.handle(in)); }
        System.out.println(sb);
    }
    public static void main(String[] a) {
        run("M1 contoh soal 2x2", "1","2","2","10","20","30","40");
        run("M2 batas 1x1 dan negatif", "1","1","1","-7");
        run("M3 desimal & input salah", "1","2","2","0","6","abc","1,5","2.5");
        run("M4 batas 5x5 ditolak 6", "1","6","5","5","1 2 3 4 5","1 2 3 4 5","1 2 3 4 5","1 2 3 4 5","1 2 3 4 5");
        run("K1 alur normal", "2","1","Buku Catatan","15000","2","1","Pulpen","3500","3","2","3","50000","4");
        run("K2 error", "2","3","1","","Teh","0","-5","abc","5000","0","10000","2","3","10000","3","4");
        run("S1 menu salah & batal", "9","x","1","menu","0");
    }
}
