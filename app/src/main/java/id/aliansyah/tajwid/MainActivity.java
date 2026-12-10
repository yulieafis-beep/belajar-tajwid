package id.aliansyah.tajwid;

import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String[] CATEGORIES = {
        "Semua",
        "Nun Sukun & Tanwin",
        "Mim Sukun & Ghunnah",
        "Hukum Mad",
        "Qalqalah & Ra"
    };

    // Format: {Nama Hukum, Kategori, Huruf / Tanda, Cara Membaca, Contoh}
    private static final String[][] TAJWID_ITEMS = {
        {
            "Izhar Halqi",
            "Nun Sukun & Tanwin",
            "Huruf: ء  هـ  ع  ح  غ  خ",
            "Dibaca jelas dan terang tanpa dengung saat nun sukun atau tanwin bertemu salah satu dari enam huruf tenggorokan.",
            "Contoh: مَنْ آمَنَ — عَذَابٌ أَلِيمٌ"
        },
        {
            "Idgham Bighunnah",
            "Nun Sukun & Tanwin",
            "Huruf: ي  ن  م  و",
            "Suara nun sukun atau tanwin dileburkan ke dalam huruf berikutnya disertai dengung (ghunnah) sekitar 2 harakat.",
            "Contoh: مَنْ يَقُولُ — خَيْرًا يَرَى"
        },
        {
            "Idgham Bilaghunnah",
            "Nun Sukun & Tanwin",
            "Huruf: ل  ر",
            "Dibaca lebur ke huruf lam atau ra tanpa disertai dengung.",
            "Contoh: مِنْ رَبِّهِمْ — هُدًى لِلْمُتَّقِينَ"
        },
        {
            "Iqlab",
            "Nun Sukun & Tanwin",
            "Huruf: ب",
            "Bunyi nun sukun atau tanwin diubah menjadi suara mim mati (مْ) yang samar disertai dengung saat bertemu huruf ba.",
            "Contoh: مِنْ بَعْدِ — سَمِيعٌ بَصِيرٌ"
        },
        {
            "Ikhfa Haqiqi",
            "Nun Sukun & Tanwin",
            "Huruf: ت  ث  ج  د  ذ  ز  س  ش  ص  ض  ط  ظ  ف  ق  ك",
            "Dibaca samar antara jelas dan idgham dengan dengung yang ditahan sekitar 2 harakat.",
            "Contoh: كُنْتُمْ — مِنْ قَبْلُ"
        },
        {
            "Ghunnah Musyaddadah",
            "Mim Sukun & Ghunnah",
            "Huruf: نّ  مّ",
            "Wajib dibaca dengung yang jelas dan ditahan sekitar 2 harakat ketika ada nun atau mim bertasydid.",
            "Contoh: إِنَّ — ثُمَّ"
        },
        {
            "Idgham Mimi (Mutamatsilain)",
            "Mim Sukun & Ghunnah",
            "Huruf: م",
            "Mim sukun bertemu huruf mim dibaca lebur disertai dengung 2 harakat.",
            "Contoh: لَكُمْ مَا كَسَبْتُمْ"
        },
        {
            "Ikhfa Syafawi",
            "Mim Sukun & Ghunnah",
            "Huruf: ب",
            "Mim sukun bertemu huruf ba dibaca samar di bibir dengan dengung sekitar 2 harakat.",
            "Contoh: تَرْمِيهِمْ بِحِجَارَةٍ"
        },
        {
            "Izhar Syafawi",
            "Mim Sukun & Ghunnah",
            "Huruf: Selain م dan ب",
            "Mim sukun dibaca jelas tanpa dengung ketika bertemu huruf hijaiyah selain mim dan ba.",
            "Contoh: هُمْ فِيهَا — عَلَيْهِمْ وَلَا"
        },
        {
            "Mad Thobi'i (Mad Asli)",
            "Hukum Mad",
            "Tanda: fathah + ا , kasrah + يْ , dhammah + وْ",
            "Panjang bacaan standar 2 harakat apabila huruf berharakat bertemu huruf mad yang sesuai dan tidak diikuti hamzah atau sukun.",
            "Contoh: قَالَ — يَقُولُ — قِيلَ"
        },
        {
            "Mad Wajib Muttashil",
            "Hukum Mad",
            "Tanda: Mad bertemu hamzah (ء) dalam satu kata",
            "Terjadi ketika huruf mad bertemu hamzah dalam satu kata yang sama. Umumnya dibaca panjang 4–5 harakat.",
            "Contoh: جَاءَ — سُوءَ — أُولَٰئِكَ"
        },
        {
            "Mad Jaiz Munfasil",
            "Hukum Mad",
            "Tanda: Mad di akhir kata + hamzah di awal kata berikut",
            "Terjadi saat mad thobi'i berada di akhir kata dan bertemu hamzah di awal kata berikutnya. Umumnya dibaca 2, 4, atau 5 harakat.",
            "Contoh: إِنَّا أَعْطَيْنَاكَ — فِي أَنْفُسِكُمْ"
        },
        {
            "Mad 'Aridh Lissukun",
            "Hukum Mad",
            "Tanda: Mad bertemu huruf yang disukunkan karena waqaf",
            "Terjadi ketika huruf mad bertemu huruf hidup di akhir ayat/waqaf yang dibaca sukun. Dibaca 2, 4, atau 6 harakat.",
            "Contoh: الْعَالَمِينَ — نَسْتَعِينُ"
        },
        {
            "Mad Layyin",
            "Hukum Mad",
            "Tanda: Fathah bertemu وْ atau يْ lalu waqaf",
            "Dibaca lunak dan lemas dengan panjang 2, 4, atau 6 harakat ketika berhenti (waqaf) setelah huruf berharakat fathah diikuti waw sukun atau ya sukun.",
            "Contoh: قُرَيْشٍ — الْبَيْتِ — خَوْفٍ"
        },
        {
            "Qalqalah Sughra & Kubra",
            "Qalqalah & Ra",
            "Huruf: ق  ط  ب  ج  د",
            "Pantulan suara huruf qalqalah. Sughra bila sukunnya asli di tengah kata; Kubra bila terjadi akibat waqaf di akhir kata (pantulan lebih jelas).",
            "Contoh: يَقْطَعُونَ — أَحَدٌ — الْفَلَقِ"
        },
        {
            "Hukum Ra (Tafkhim & Tarqiq)",
            "Qalqalah & Ra",
            "Huruf: ر",
            "Dibaca tebal (Tafkhim) bila berharakat fathah/dhammah atau sukun setelah fathah/dhammah; tipis (Tarqiq) bila berharakat kasrah atau sukun setelah kasrah (dengan syarat tertentu).",
            "Contoh: رَبِّ — فِرْعَوْنَ — لَا تُرْجَعُونَ"
        }
    };

    private String selectedCategory = "Semua";
    private LinearLayout listContainer;
    private TextView tvCount;
    private final List<TextView> chipViews = new ArrayList<>();

    private int dp(int value) {
        float density = getResources().getDisplayMetrics().density;
        return Math.round(value * density);
    }

    private GradientDrawable makeBg(String bgHex, String borderHex, float radiusDp, int strokeDp) {
        GradientDrawable gd = new GradientDrawable();
        gd.setColor(Color.parseColor(bgHex));
        gd.setCornerRadius(dp((int) radiusDp));
        if (strokeDp > 0) {
            gd.setStroke(dp(strokeDp), Color.parseColor(borderHex));
        }
        return gd;
    }

    private String getCategoryColor(String category) {
        switch (category) {
            case "Nun Sukun & Tanwin":
                return "#34D399";
            case "Mim Sukun & Ghunnah":
                return "#38BDF8";
            case "Hukum Mad":
                return "#FBBF24";
            case "Qalqalah & Ra":
                return "#C084FC";
            default:
                return "#34D399";
        }
    }

    private void refreshChips() {
        for (int i = 0; i < CATEGORIES.length; i++) {
            String cat = CATEGORIES[i];
            TextView chip = chipViews.get(i);
            boolean active = cat.equals(selectedCategory);
            if (active) {
                chip.setBackground(makeBg("#10B981", "#34D399", 20f, 1));
                chip.setTextColor(Color.parseColor("#06281E"));
                chip.setTypeface(null, Typeface.BOLD);
            } else {
                chip.setBackground(makeBg("#181C20", "#2A3038", 20f, 1));
                chip.setTextColor(Color.parseColor("#CBD5E1"));
                chip.setTypeface(null, Typeface.NORMAL);
            }
        }
    }

    private void renderItems() {
        listContainer.removeAllViews();
        refreshChips();

        int shown = 0;
        for (final String[] item : TAJWID_ITEMS) {
            if (!"Semua".equals(selectedCategory) && !selectedCategory.equals(item[1])) {
                continue;
            }
            shown++;

            String accent = getCategoryColor(item[1]);

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setBackground(makeBg("#171A1F", "#262C34", 16f, 1));
            card.setPadding(dp(16), dp(14), dp(16), dp(14));

            LinearLayout.LayoutParams cLp = new LinearLayout.LayoutParams(-1, -2);
            if (shown > 1) {
                cLp.topMargin = dp(10);
            }
            card.setLayoutParams(cLp);

            TextView tvCat = new TextView(this);
            tvCat.setText(item[1].toUpperCase());
            tvCat.setTextColor(Color.parseColor(accent));
            tvCat.setTextSize(11f);
            tvCat.setTypeface(null, Typeface.BOLD);
            card.addView(tvCat);

            TextView tvName = new TextView(this);
            tvName.setText(item[0]);
            tvName.setTextColor(Color.parseColor("#F8FAFC"));
            tvName.setTextSize(17f);
            tvName.setTypeface(null, Typeface.BOLD);
            LinearLayout.LayoutParams nLp = new LinearLayout.LayoutParams(-1, -2);
            nLp.topMargin = dp(3);
            tvName.setLayoutParams(nLp);
            card.addView(tvName);

            TextView tvLetters = new TextView(this);
            tvLetters.setText(item[2]);
            tvLetters.setTextColor(Color.parseColor("#E2E8F0"));
            tvLetters.setTextSize(14f);
            tvLetters.setGravity(Gravity.START);
            LinearLayout.LayoutParams lLp = new LinearLayout.LayoutParams(-1, -2);
            lLp.topMargin = dp(6);
            tvLetters.setLayoutParams(lLp);
            card.addView(tvLetters);

            TextView tvHint = new TextView(this);
            tvHint.setText("Ketuk untuk detail & contoh →");
            tvHint.setTextColor(Color.parseColor("#94A3B8"));
            tvHint.setTextSize(12f);
            LinearLayout.LayoutParams hLp = new LinearLayout.LayoutParams(-1, -2);
            hLp.topMargin = dp(8);
            tvHint.setLayoutParams(hLp);
            card.addView(tvHint);

            card.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String detail = "Kategori: " + item[1] + "\n\n"
                        + item[2] + "\n\n"
                        + "Cara Membaca:\n" + item[3] + "\n\n"
                        + item[4];
                    new AlertDialog.Builder(MainActivity.this)
                        .setTitle(item[0])
                        .setMessage(detail)
                        .setPositiveButton("Tutup", null)
                        .show();
                }
            });

            listContainer.addView(card);
        }

        tvCount.setText("Menampilkan " + shown + " hukum tajwid");
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(Color.parseColor("#0F1115"));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(16), dp(20), dp(16), dp(28));
        scroll.addView(root);

        TextView tvHeader = new TextView(this);
        tvHeader.setText("Belajar Tajwid");
        tvHeader.setTextColor(Color.parseColor("#F8FAFC"));
        tvHeader.setTextSize(25f);
        tvHeader.setTypeface(null, Typeface.BOLD);
        root.addView(tvHeader);

        TextView tvSub = new TextView(this);
        tvSub.setText("Pilih kategori di bawah atau ketuk kartu untuk melihat penjelasan & contoh.");
        tvSub.setTextColor(Color.parseColor("#94A3B8"));
        tvSub.setTextSize(13f);
        LinearLayout.LayoutParams subLp = new LinearLayout.LayoutParams(-1, -2);
        subLp.topMargin = dp(4);
        subLp.bottomMargin = dp(14);
        tvSub.setLayoutParams(subLp);
        root.addView(tvSub);

        HorizontalScrollView chipScroll = new HorizontalScrollView(this);
        chipScroll.setHorizontalScrollBarEnabled(false);
        LinearLayout.LayoutParams csLp = new LinearLayout.LayoutParams(-1, -2);
        csLp.bottomMargin = dp(10);
        chipScroll.setLayoutParams(csLp);

        LinearLayout chipRow = new LinearLayout(this);
        chipRow.setOrientation(LinearLayout.HORIZONTAL);
        chipScroll.addView(chipRow);

        chipViews.clear();
        for (int i = 0; i < CATEGORIES.length; i++) {
            final String cat = CATEGORIES[i];
            TextView chip = new TextView(this);
            chip.setText(cat);
            chip.setTextSize(12.5f);
            chip.setPadding(dp(14), dp(8), dp(14), dp(8));

            LinearLayout.LayoutParams chLp = new LinearLayout.LayoutParams(-2, -2);
            if (i > 0) {
                chLp.leftMargin = dp(8);
            }
            chip.setLayoutParams(chLp);

            chip.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    selectedCategory = cat;
                    renderItems();
                }
            });

            chipViews.add(chip);
            chipRow.addView(chip);
        }
        root.addView(chipScroll);

        tvCount = new TextView(this);
        tvCount.setTextColor(Color.parseColor("#64748B"));
        tvCount.setTextSize(12f);
        LinearLayout.LayoutParams cntLp = new LinearLayout.LayoutParams(-1, -2);
        cntLp.bottomMargin = dp(10);
        tvCount.setLayoutParams(cntLp);
        root.addView(tvCount);

        listContainer = new LinearLayout(this);
        listContainer.setOrientation(LinearLayout.VERTICAL);
        root.addView(listContainer);

        renderItems();
        setContentView(scroll);
    }
}
