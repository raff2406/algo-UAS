# UAS Algoritma Dasar - Aplikasi CLI (Android)
Satu aplikasi, dua program: Analisis Matriks (Soal 1) dan Sistem Kasir (Soal 2).

## Cara membuat APK
**A. Android Studio:** File > Open folder ini > tunggu sync > Build > Build APK(s).
APK: app/build/outputs/apk/debug/app-debug.apk

**B. GitHub Actions (tanpa instal apa pun):** upload folder ini ke repo GitHub baru,
buka tab Actions > "Build APK" > Run workflow > unduh artifact "UAS-Algo-APK".

## Uji logika tanpa Android
javac -d out app/src/main/java/com/uas/algo/{Program,Util,MatrixProgram,KasirProgram,Shell}.java tests/RunTests.java && java -cp out RunTests
