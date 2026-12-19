package com.uas.algo;

import java.util.Locale;

/** Soal 1: analisis nilai matriks/array 2D (total, rata-rata, maks, min, jumlah baris/kolom). */
public class MatrixProgram implements Program {
    private static final int MAX = 5;
    private enum S { ROWS, COLS, ELEM, DONE }

    private S state = S.ROWS;
    private int rows, cols, idx;
    private double[][] m;

    public String start() {
        return "=== APLIKASI ANALISIS NILAI MATRIK / ARRAY (CLI) ===\nMasukkan jumlah baris (1-" + MAX + "): ";
    }

    public boolean isDone() { return state == S.DONE; }

    public String handle(String in) {
        switch (state) {
            case ROWS: {
                int v = Util.parseInt(in, 1, MAX);
                if (v < 0) return "[ERROR] Harus bilangan bulat 1-" + MAX + ".\nMasukkan jumlah baris (1-" + MAX + "): ";
                rows = v; state = S.COLS;
                return "Masukkan jumlah kolom (1-" + MAX + "): ";
            }
            case COLS: {
                int v = Util.parseInt(in, 1, MAX);
                if (v < 0) return "[ERROR] Harus bilangan bulat 1-" + MAX + ".\nMasukkan jumlah kolom (1-" + MAX + "): ";
                cols = v; m = new double[rows][cols]; idx = 0; state = S.ELEM;
                return prompt();
            }
            case ELEM: {
                StringBuilder out = new StringBuilder();
                String[] tok = in.trim().split("\\s+");   // boleh beberapa nilai sekaligus
                for (String t : tok) {
                    if (t.isEmpty()) continue;
                    Double v = Util.parseNum(t);
                    if (v == null) { out.append("[ERROR] '").append(t).append("' bukan angka.\n"); break; }
                    m[idx / cols][idx % cols] = v;
                    idx++;
                    if (idx == rows * cols) { state = S.DONE; out.append(report()); return out.toString(); }
                }
                return out.append(prompt()).toString();
            }
            default: return "";
        }
    }

    private String prompt() {
        return "Input elemen [" + (idx / cols) + "][" + (idx % cols) + "]: ";
    }

    private String report() {
        double total = 0, max = m[0][0], min = m[0][0];
        double[] rs = new double[rows], cs = new double[cols];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++) {
                double v = m[i][j];
                total += v; rs[i] += v; cs[j] += v;
                if (v > max) max = v;
                if (v < min) min = v;
            }
        double avg = total / (rows * cols);
        StringBuilder b = new StringBuilder("\nMatriks " + rows + "x" + cols + ":\n");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) b.append(Util.pad(Util.num(m[i][j]), 8));
            b.append("| jml = ").append(Util.num(rs[i])).append('\n');
        }
        b.append("jml kolom: ");
        for (int j = 0; j < cols; j++) b.append(Util.num(cs[j])).append(j < cols - 1 ? ", " : "\n");
        b.append("Total = ").append(Util.num(total))
         .append(" | Rata-rata = ").append(String.format(Locale.US, "%.2f", avg))
         .append(" | Nilai Maksimum = ").append(Util.num(max))
         .append(" | Nilai Minimum = ").append(Util.num(min)).append('\n');
        return b.toString();
    }
}
