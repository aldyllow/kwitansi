package id.kwitansi.app;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintManager;
import android.webkit.WebView;

import java.text.NumberFormat;
import java.util.Locale;

public class PreviewActivity extends Activity {

    private static final Locale ID = new Locale("id", "ID");

    private WebView web;
    private String nomor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_preview);

        String instansi = getIntent().getStringExtra("instansi");
        nomor = getIntent().getStringExtra("nomor");
        String tanggal = getIntent().getStringExtra("tanggal");
        String pemberi = getIntent().getStringExtra("pemberi");
        String penerima = getIntent().getStringExtra("penerima");
        long jumlah = getIntent().getLongExtra("jumlah", 0);
        String keperluan = getIntent().getStringExtra("keperluan");

        web = findViewById(R.id.web);
        web.getSettings().setUseWideViewPort(true);
        web.getSettings().setLoadWithOverviewMode(true);
        web.loadDataWithBaseURL(null,
                buatHtml(instansi, nomor, tanggal, pemberi, penerima, jumlah, keperluan),
                "text/html", "UTF-8", null);

        findViewById(R.id.btnCetak).setOnClickListener(v -> cetak());
    }

    private void cetak() {
        PrintManager pm = (PrintManager) getSystemService(Context.PRINT_SERVICE);
        String job = "Kwitansi_" + nomor.replaceAll("[^A-Za-z0-9-]", "_");
        PrintDocumentAdapter adapter = web.createPrintDocumentAdapter(job);
        PrintAttributes attrs = new PrintAttributes.Builder()
                .setMediaSize(PrintAttributes.MediaSize.ISO_A5.asLandscape())
                .setMinMargins(new PrintAttributes.Margins(300, 300, 300, 300))
                .build();
        pm.print(job, adapter, attrs);
    }

    private static String esc(String s) {
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("\n", "<br>");
    }

    private static String buatHtml(String instansi, String nomor, String tanggal,
                                   String pemberi, String penerima, long jumlah, String keperluan) {
        String angka = "Rp " + NumberFormat.getInstance(ID).format(jumlah) + ",-";
        String terbilang = Terbilang.rupiah(jumlah);

        return "<!DOCTYPE html><html><head><meta charset=\"utf-8\">"
                + "<meta name=\"viewport\" content=\"width=720\">"
                + "<style>"
                + "*{box-sizing:border-box}"
                + "body{margin:0;padding:8px;font-family:Georgia,'Times New Roman',serif;color:#111;background:#fff}"
                + ".kw{border:4px double #333;padding:18px 24px;width:100%}"
                + ".head{text-align:center;border-bottom:2px solid #333;padding-bottom:8px;margin-bottom:10px}"
                + ".inst{font-size:20px;font-weight:bold;text-transform:uppercase;letter-spacing:1px}"
                + ".judul{font-size:28px;font-weight:bold;letter-spacing:8px;margin-top:4px}"
                + ".no{font-size:13px;margin-top:2px}"
                + "table.f{width:100%;border-collapse:collapse;margin:6px 0}"
                + "table.f td{padding:6px 0;vertical-align:top;font-size:15px}"
                + "td.l{width:150px;white-space:nowrap}"
                + "td.c{width:14px}"
                + "td.v{border-bottom:1px dotted #777}"
                + ".terb{font-style:italic;font-weight:bold}"
                + ".bawah{display:flex;justify-content:space-between;align-items:flex-end;margin-top:14px}"
                + ".jml{border:2px solid #333;padding:8px 20px;font-size:22px;font-weight:bold;background:#f2f2f2}"
                + ".ttd{text-align:center;font-size:14px;min-width:180px}"
                + ".ttd .sp{height:62px}"
                + ".ttd .nm{border-top:1px solid #333;padding-top:3px;font-weight:bold}"
                + "</style></head><body><div class=\"kw\">"
                + "<div class=\"head\">"
                + "<div class=\"inst\">" + esc(instansi) + "</div>"
                + "<div class=\"judul\">KWITANSI</div>"
                + "<div class=\"no\">No. " + esc(nomor) + "</div>"
                + "</div>"
                + "<table class=\"f\">"
                + "<tr><td class=\"l\">Telah terima dari</td><td class=\"c\">:</td><td class=\"v\">" + esc(pemberi) + "</td></tr>"
                + "<tr><td class=\"l\">Uang sejumlah</td><td class=\"c\">:</td><td class=\"v terb\">" + esc(terbilang) + "</td></tr>"
                + "<tr><td class=\"l\">Untuk pembayaran</td><td class=\"c\">:</td><td class=\"v\">" + esc(keperluan) + "</td></tr>"
                + "</table>"
                + "<div class=\"bawah\">"
                + "<div class=\"jml\">" + esc(angka) + "</div>"
                + "<div class=\"ttd\">"
                + "<div>" + esc(tanggal) + "</div>"
                + "<div>Penerima,</div>"
                + "<div class=\"sp\"></div>"
                + "<div class=\"nm\">" + esc(penerima) + "</div>"
                + "</div></div>"
                + "</div></body></html>";
    }
}
