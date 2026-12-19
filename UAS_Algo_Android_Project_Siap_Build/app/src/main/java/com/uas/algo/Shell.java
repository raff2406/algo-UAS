package com.uas.algo;

/** Menu utama: memilih program, mengetik "menu" kapan saja untuk batal & kembali. */
public class Shell {
    private static final String MAIN =
        "\n######## UAS ALGORITMA DASAR ########\n1. Analisis Matriks / Array (Soal 1)\n" +
        "2. Sistem Kasir (Soal 2)\n0. Keluar\n(ketik 'menu' kapan saja untuk kembali)\nPilih [0-2]: ";
    private Program current;
    private boolean quit;

    public String start() { return MAIN.substring(1); }
    public boolean isQuit() { return quit; }

    public String handle(String in) {
        in = in.trim();
        if (current == null) {
            int c = Util.parseInt(in, 0, 2);
            if (c < 0) return "[ERROR] Pilihan harus 0-2.\nPilih [0-2]: ";
            if (c == 0) { quit = true; return "Sampai jumpa.\n"; }
            current = (c == 1) ? new MatrixProgram() : new KasirProgram();
            return current.start();
        }
        if (in.equalsIgnoreCase("menu")) { current = null; return "Dibatalkan.\n" + MAIN; }
        String out = current.handle(in);
        if (current.isDone()) { current = null; return out + MAIN; }
        return out;
    }
}
