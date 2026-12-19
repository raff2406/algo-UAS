package com.uas.algo;

final class Util {
    private Util() {}

    /** Parse bilangan bulat dalam rentang; -1 = tidak valid (rentang selalu positif). */
    static int parseInt(String s, int min, int max) {
        try {
            int v = Integer.parseInt(s.trim());
            return (v >= min && v <= max) ? v : -1;
        } catch (NumberFormatException e) { return -1; }
    }

    /** Parse bilangan desimal (titik atau koma), tolak NaN/Infinity. */
    static Double parseNum(String s) {
        try {
            double v = Double.parseDouble(s.trim().replace(',', '.'));
            return (Double.isNaN(v) || Double.isInfinite(v)) ? null : v;
        } catch (NumberFormatException e) { return null; }
    }

    /** Bilangan bulat tampil tanpa desimal (100.0 -> "100"), selain itu 2 desimal. */
    static String num(double v) {
        if (v == Math.rint(v) && Math.abs(v) < 1e15) return String.valueOf((long) v);
        return String.format(java.util.Locale.US, "%.2f", v);
    }

    /** 15000 -> "Rp15.000" */
    static String rp(long v) {
        String s = String.valueOf(Math.abs(v));
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (i > 0 && (s.length() - i) % 3 == 0) b.append('.');
            b.append(s.charAt(i));
        }
        return (v < 0 ? "-Rp" : "Rp") + b;
    }

    static String pad(String s, int n) {
        if (s.length() > n) return s.substring(0, n - 1) + "~";
        StringBuilder b = new StringBuilder(s);
        while (b.length() < n) b.append(' ');
        return b.toString();
    }
}
