package com.uas.algo;

/** Soal 2: sistem kasir sederhana di terminal (array paralel, percabangan, perulangan). */
public class KasirProgram implements Program {
    private static final int CAP = 50;
    private static final long MAX_HARGA = 1_000_000_000L;
    private enum S { MENU, NAME, PRICE, QTY, PAY, DONE }

    private S state = S.MENU;
    private final String[] name = new String[CAP];
    private final long[] price = new long[CAP];
    private final int[] qty = new int[CAP];
    private int n = 0;
    private String tmpName; private long tmpPrice;

    private static final String MENU =
        "\n=== SISTEM KASIR SEDERHANA (TERMINAL) ===\n" +
        "1. Tambah Item (Nama, Harga, Qty)\n2. Tampilkan Daftar Belanja & Total\n" +
        "3. Proses Pembayaran & Cetak Struk\n4. Keluar\nPilih menu [1-4]: ";

    public String start() { return MENU.substring(1); }
    public boolean isDone() { return state == S.DONE; }

    public String handle(String in) {
        in = in.trim();
        switch (state) {
            case MENU: {
                int c = Util.parseInt(in, 1, 4);
                if (c < 0) return "[ERROR] Pilihan harus 1-4.\nPilih menu [1-4]: ";
                if (c == 1) {
                    if (n >= CAP) return "[ERROR] Keranjang penuh (maks " + CAP + " item).\n" + MENU;
                    state = S.NAME; return "Nama item: ";
                }
                if (c == 2) return list() + MENU;
                if (c == 3) {
                    if (n == 0) return "[ERROR] Keranjang kosong, tambah item dulu.\n" + MENU;
                    state = S.PAY; return list() + "Uang dibayar (Rp): ";
                }
                state = S.DONE; return "Terima kasih. Program selesai.\n";
            }
            case NAME:
                if (in.isEmpty()) return "[ERROR] Nama tidak boleh kosong.\nNama item: ";
                tmpName = in; state = S.PRICE; return "Harga satuan (Rp): ";
            case PRICE: {
                long v = parseLong(in);
                if (v <= 0 || v > MAX_HARGA) return "[ERROR] Harga harus bilangan bulat 1 - 1.000.000.000.\nHarga satuan (Rp): ";
                tmpPrice = v; state = S.QTY; return "Qty: ";
            }
            case QTY: {
                int q = Util.parseInt(in, 1, 9999);
                if (q < 0) return "[ERROR] Qty harus bilangan bulat 1-9999.\nQty: ";
                name[n] = tmpName; price[n] = tmpPrice; qty[n] = q; n++;
                state = S.MENU;
                return "Item ditambahkan: " + tmpName + " x" + q + "\n" + MENU;
            }
            case PAY: {
                long total = total();
                long pay = parseLong(in);
                if (pay < total) return "[ERROR] Uang kurang / tidak valid. Total " + Util.rp(total) + ".\nUang dibayar (Rp): ";
                String s = "\n===== STRUK =====\n" + list() + "Dibayar    : " + Util.rp(pay) +
                           "\nKembalian  : " + Util.rp(pay - total) + "\n=================\n";
                n = 0; state = S.MENU;               // reset transaksi
                return s + MENU;
            }
            default: return "";
        }
    }

    private static long parseLong(String s) {
        try { return Long.parseLong(s.replace(".", "").trim()); } catch (NumberFormatException e) { return -1; }
    }

    private long total() {
        long t = 0;
        for (int i = 0; i < n; i++) t += price[i] * qty[i];
        return t;
    }

    private String list() {
        if (n == 0) return "(Keranjang masih kosong)\n";
        StringBuilder b = new StringBuilder("No | Item         | Qty | Harga      | Subtotal\n");
        for (int i = 0; i < n; i++)
            b.append(Util.pad(String.valueOf(i + 1), 2)).append(" | ").append(Util.pad(name[i], 12)).append(" | ")
             .append(Util.pad(String.valueOf(qty[i]), 3)).append(" | ").append(Util.pad(Util.rp(price[i]), 10))
             .append(" | ").append(Util.rp(price[i] * qty[i])).append('\n');
        return b.append("Total Bayar: ").append(Util.rp(total())).append('\n').toString();
    }
}
