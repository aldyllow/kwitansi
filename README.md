# Aplikasi Kwitansi (Android)

Aplikasi sederhana untuk membuat kwitansi pembayaran. Isi 7 kolom, tekan **Buat Kwitansi**, lalu cetak atau simpan sebagai PDF.

## Fitur
- Input: nama instansi, nomor kwitansi, tanggal, nama pemberi dana, nama penerima dana, jumlah uang, keperluan pembayaran
- Jumlah uang otomatis diberi titik ribuan dan ditulis dalam huruf (terbilang)
- Nama instansi dan nomor kwitansi diingat otomatis (nomor naik sendiri: 001, 002, ...)
- Hasil berupa kwitansi A5 landscape; tombol **Cetak / Simpan PDF** membuka layar cetak Android (pilih "Simpan sebagai PDF", lalu bisa dibagikan lewat WhatsApp dll.)
- Tidak butuh izin apa pun dan tidak butuh internet

## Cara mendapatkan APK

### Cara 1: GitHub Actions (tanpa Android Studio, bisa dari HP/browser)
1. Buat akun di github.com, lalu buat repositori baru (boleh private).
2. Unggah **seluruh isi** folder ini ke repositori (termasuk folder `.github`).
3. Buka tab **Actions** -> workflow **Build APK** -> **Run workflow**. Tunggu sekitar 3-5 menit.
4. Buka hasil run yang selesai, unduh **Kwitansi-APK** di bagian Artifacts, ekstrak ZIP-nya untuk mendapat `app-debug.apk`.
5. Pindahkan APK ke HP, buka, dan izinkan "Instal dari sumber tidak dikenal" bila diminta.

### Cara 2: Android Studio
1. Buka folder ini lewat **File > Open**, tunggu sinkronisasi Gradle selesai.
2. Menu **Build > Build APK(s)**. Hasil ada di `app/build/outputs/apk/debug/app-debug.apk`.

## Catatan
- APK yang dihasilkan adalah versi *debug* (ditandatangani kunci debug), sudah bisa diinstal langsung di HP. Untuk dipublikasikan ke Play Store, buat versi release bertanda tangan sendiri.
- Minimal Android 5.0 (API 21).
