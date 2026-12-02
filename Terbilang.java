package id.kwitansi.app;

/** Mengubah angka menjadi tulisan rupiah dalam bahasa Indonesia. */
public final class Terbilang {

    private static final String[] SATUAN = {
            "", "satu", "dua", "tiga", "empat", "lima", "enam",
            "tujuh", "delapan", "sembilan", "sepuluh", "sebelas"
    };

    private Terbilang() {
    }

    /** Contoh: 125000 -> "Seratus Dua Puluh Lima Ribu Rupiah". */
    public static String rupiah(long n) {
        if (n <= 0) {
            return "Nol Rupiah";
        }
        String[] kata = convert(n).trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String k : kata) {
            if (k.isEmpty()) {
                continue;
            }
            sb.append(Character.toUpperCase(k.charAt(0))).append(k.substring(1)).append(' ');
        }
        return sb.append("Rupiah").toString();
    }

    private static String convert(long n) {
        if (n < 12) return SATUAN[(int) n];
        if (n < 20) return SATUAN[(int) (n - 10)] + " belas";
        if (n < 100) return SATUAN[(int) (n / 10)] + " puluh " + convert(n % 10);
        if (n < 200) return "seratus " + convert(n - 100);
        if (n < 1000) return SATUAN[(int) (n / 100)] + " ratus " + convert(n % 100);
        if (n < 2000) return "seribu " + convert(n - 1000);
        if (n < 1_000_000L) return convert(n / 1000) + " ribu " + convert(n % 1000);
        if (n < 1_000_000_000L) return convert(n / 1_000_000L) + " juta " + convert(n % 1_000_000L);
        if (n < 1_000_000_000_000L) return convert(n / 1_000_000_000L) + " miliar " + convert(n % 1_000_000_000L);
        return convert(n / 1_000_000_000_000L) + " triliun " + convert(n % 1_000_000_000_000L);
    }
}
