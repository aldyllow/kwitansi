package id.kwitansi.app;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class MainActivity extends Activity {

    private static final Locale ID = new Locale("id", "ID");
    private static final String WAJIB = "Wajib diisi";

    private SharedPreferences prefs;
    private EditText etInstansi, etNomor, etTanggal, etPemberi, etPenerima, etJumlah, etKeperluan;
    private final Calendar tanggal = Calendar.getInstance();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        prefs = getSharedPreferences("kwitansi", MODE_PRIVATE);

        etInstansi = findViewById(R.id.etInstansi);
        etNomor = findViewById(R.id.etNomor);
        etTanggal = findViewById(R.id.etTanggal);
        etPemberi = findViewById(R.id.etPemberi);
        etPenerima = findViewById(R.id.etPenerima);
        etJumlah = findViewById(R.id.etJumlah);
        etKeperluan = findViewById(R.id.etKeperluan);

        // Nama instansi diingat dari pemakaian terakhir.
        etInstansi.setText(prefs.getString("instansi", ""));
        etNomor.setText(nomorBerikutnya());
        tampilkanTanggal();

        etTanggal.setOnClickListener(v -> pilihTanggal());
        etJumlah.addTextChangedListener(new FormatRibuan());
        findViewById(R.id.btnBuat).setOnClickListener(v -> buat());
        findViewById(R.id.btnBersih).setOnClickListener(v -> bersihkan());
    }

    private String nomorBerikutnya() {
        return String.format(Locale.US, "%03d", prefs.getInt("counter", 0) + 1);
    }

    private void tampilkanTanggal() {
        etTanggal.setText(new SimpleDateFormat("d MMMM yyyy", ID).format(tanggal.getTime()));
    }

    private void pilihTanggal() {
        new DatePickerDialog(this,
                (view, y, m, d) -> {
                    tanggal.set(y, m, d);
                    tampilkanTanggal();
                },
                tanggal.get(Calendar.YEAR),
                tanggal.get(Calendar.MONTH),
                tanggal.get(Calendar.DAY_OF_MONTH)).show();
    }

    private long jumlah() {
        String digit = etJumlah.getText().toString().replaceAll("[^0-9]", "");
        return digit.isEmpty() ? 0 : Long.parseLong(digit);
    }

    private void buat() {
        String instansi = etInstansi.getText().toString().trim();
        String nomor = etNomor.getText().toString().trim();
        String pemberi = etPemberi.getText().toString().trim();
        String penerima = etPenerima.getText().toString().trim();
        String keperluan = etKeperluan.getText().toString().trim();
        long uang = jumlah();

        boolean ok = true;
        if (instansi.isEmpty()) { etInstansi.setError(WAJIB); ok = false; }
        if (pemberi.isEmpty()) { etPemberi.setError(WAJIB); ok = false; }
        if (penerima.isEmpty()) { etPenerima.setError(WAJIB); ok = false; }
        if (uang <= 0) { etJumlah.setError(WAJIB); ok = false; }
        if (keperluan.isEmpty()) { etKeperluan.setError(WAJIB); ok = false; }
        if (!ok) {
            return;
        }

        SharedPreferences.Editor ed = prefs.edit().putString("instansi", instansi);
        // Nomor otomatis hanya bertambah bila tidak diubah manual oleh pengguna.
        if (nomor.equals(nomorBerikutnya())) {
            ed.putInt("counter", prefs.getInt("counter", 0) + 1);
        }
        ed.apply();

        Intent i = new Intent(this, PreviewActivity.class);
        i.putExtra("instansi", instansi);
        i.putExtra("nomor", nomor);
        i.putExtra("tanggal", etTanggal.getText().toString());
        i.putExtra("pemberi", pemberi);
        i.putExtra("penerima", penerima);
        i.putExtra("jumlah", uang);
        i.putExtra("keperluan", keperluan);
        startActivity(i);

        etNomor.setText(nomorBerikutnya());
    }

    private void bersihkan() {
        etPemberi.setText("");
        etPenerima.setText("");
        etJumlah.setText("");
        etKeperluan.setText("");
        etPemberi.setError(null);
        etPenerima.setError(null);
        etJumlah.setError(null);
        etKeperluan.setError(null);
        tanggal.setTimeInMillis(System.currentTimeMillis());
        tampilkanTanggal();
        etPemberi.requestFocus();
    }

    /** Menambahkan titik pemisah ribuan saat mengetik jumlah uang. */
    private static class FormatRibuan implements TextWatcher {
        private boolean sibuk;

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        @Override
        public void afterTextChanged(Editable e) {
            if (sibuk) {
                return;
            }
            sibuk = true;
            String digit = e.toString().replaceAll("[^0-9]", "");
            if (digit.length() > 15) {
                digit = digit.substring(0, 15);
            }
            String hasil = digit.isEmpty() ? "" : NumberFormat.getInstance(ID).format(Long.parseLong(digit));
            if (!hasil.equals(e.toString())) {
                e.replace(0, e.length(), hasil);
            }
            sibuk = false;
        }
    }
}
