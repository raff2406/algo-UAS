package com.uas.algo;

/** Kontrak sebuah program CLI: menerima satu baris input, mengembalikan teks output. */
public interface Program {
    String start();
    String handle(String input);
    boolean isDone();
}
