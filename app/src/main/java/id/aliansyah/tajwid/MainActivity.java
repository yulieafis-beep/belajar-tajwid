package id.aliansyah.tajwid;

import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final String[] CATEGORIES = {
        "Semua",
        "Nun Sukun & Tanwin",
        "Mim Sukun & Ghunnah",
        "Hukum Mad",
        "Qalqalah, Ra & Lam",
        "Idgham Lainnya"
    };

    // Format: {Nama Hukum, Kategori, Huruf / Tanda, Cara Membaca, Contoh}
    private static final String[][] TAJWID_ITEMS = {
        // 1. Nun Sukun & Tanwin
        {
            "Izhar Halqi",
            "Nun Sukun & Tanwin",
            "Huruf: ء  هـ  ع  ح  غ  خ",
            "Nun sukun atau tanwin dibaca jelas dan terang di tenggorokan tanpa dengung apabila bertemu salah satu dari enam huruf tersebut.",
            "Contoh: مَنْ آمَنَ — عَذَابٌ أَلِيمٌ — مِنْ حَيْثُ"
        },
        {
            "Idgham Bighunnah",
            "Nun Sukun & Tanwin",
            "Huruf: ي  ن  م  و",
            "Bunyi nun sukun atau tanwin dileburkan ke dalam huruf berikutnya disertai dengung (ghunnah) sekitar 2 harakat. (Jika bertemu dalam satu kata seperti دُنْيَا / بُنْيَانٌ dibaca izhar wajib).",
            "Contoh: مَنْ يَقُولُ — خَيْرًا يَرَى — مِنْ نِعْمَةٍ"
        },
        {
            "Idgham Bilaghunnah",
            "Nun Sukun & Tanwin",
            "Huruf: ل  ر",
            "Nun sukun atau tanwin dileburkan ke huruf lam atau ra tanpa disertai dengung.",
            "Contoh: مِنْ رَبِّهِمْ — هُدًى لِلْمُتَّقِينَ — غَفُورٌ رَحِيمٌ"
        },
        {
            "Iqlab",
            "Nun Sukun & Tanwin",
            "Huruf: ب",
            "Bunyi nun sukun atau tanwin diubah menjadi suara mim mati (مْ) yang samar dan disertai dengung sekitar 2 harakat saat bertemu huruf ba.",
            "Contoh: مِنْ بَعْدِ — سَمِيعٌ بَصِيرٌ — أَنْبِئْهُمْ"
        },
        {
            "Ikhfa Haqiqi",
            "Nun Sukun & Tanwin",
            "Huruf: ت  ث  ج  د  ذ  ز  س  ش  ص  ض  ط  ظ  ف  ق  ك",
            "Dibaca samar (antara jelas dan idgham) dengan dengung yang ditahan sekitar 2 harakat sebelum mengucapkan huruf ikhfa tersebut.",
            "Contoh: كُنْتُمْ — مِنْ قَبْلُ — إِنْسَانًا — وَالْفَجْرِ / مَنْ ذَا"
        },

        // 2. Mim Sukun & Ghunnah
        {
            "Ghunnah Musyaddadah",
            "Mim Sukun & Ghunnah",
            "Huruf: نّ  مّ",
            "Wajib dibaca dengung yang jelas dan ditahan sekitar 2 harakat ketika terdapat huruf nun atau mim bertasydid.",
            "Contoh: إِنَّ — ثُمَّ — فَأَمَّا — الْجِنَّةِ"
        },
        {
            "Idgham Mimi (Mutamatsilain)",
            "Mim Sukun & Ghunnah",
            "Huruf: م",
            "Mim sukun bertemu huruf mim berharakat dileburkan menjadi satu mim bertasydid dengan dengung sekitar 2 harakat.",
            "Contoh: لَكُمْ مَا كَسَبْتُمْ — عَلَيْهِمْ مُؤْصَدَةٌ"
        },
        {
            "Ikhfa Syafawi",
            "Mim Sukun & Ghunnah",
            "Huruf: ب",
            "Mim sukun bertemu huruf ba dibaca samar di bibir dengan dengung sekitar 2 harakat.",
            "Contoh: تَرْمِيهِمْ بِحِجَارَةٍ — وَمَا هُمْ بِمُؤْمِنِينَ"
        },
        {
            "Izhar Syafawi",
            "Mim Sukun & Ghunnah",
            "Huruf: Semua huruf hijaiyah selain م dan ب",
            "Mim sukun dibaca jelas di bibir tanpa dengung ketika bertemu huruf selain mim dan ba (lebih berhati-hati bila bertemu و atau ف).",
            "Contoh: هُمْ فِيهَا — عَلَيْهِمْ وَلَا — لَكُمْ دِينُكُمْ"
        },

        // 3. Hukum Mad
        {
            "Mad Thobi'i (Mad Asli)",
            "Hukum Mad",
            "Tanda: fathah + ا , kasrah + يْ , dhammah + وْ",
            "Panjang bacaan dasar 2 harakat apabila huruf berharakat bertemu huruf mad yang sesuai dan tidak diikuti hamzah atau sukun.",
            "Contoh: قَالَ — يَقُولُ — قِيلَ — نُوحِيهَا"
        },
        {
            "Mad Wajib Muttashil",
            "Hukum Mad",
            "Tanda: Mad bertemu hamzah (ء) dalam satu kata",
            "Terjadi ketika huruf mad bertemu hamzah dalam satu kata yang sama. Umumnya dibaca panjang 4–5 harakat.",
            "Contoh: جَاءَ — سُوءَ — أُولَٰئِكَ — السَّمَاءِ"
        },
        {
            "Mad Jaiz Munfasil",
            "Hukum Mad",
            "Tanda: Mad di akhir kata + hamzah di awal kata berikut",
            "Terjadi saat mad thobi'i berada di akhir kata dan bertemu hamzah di awal kata berikutnya. Umumnya dibaca 2, 4, atau 5 harakat.",
            "Contoh: إِنَّا أَعْطَيْنَاكَ — فِي أَنْفُسِكُمْ — قُوا أَنْفُسَكُمْ"
        },
        {
            "Mad 'Aridh Lissukun",
            "Hukum Mad",
            "Tanda: Mad bertemu huruf yang disukunkan karena waqaf",
            "Terjadi ketika mad thobi'i bertemu huruf hidup di akhir ayat/waqaf yang dibaca sukun. Dibaca 2, 4, atau 6 harakat.",
            "Contoh: الْعَالَمِينَ — نَسْتَعِينُ — الرَّحِيمِ"
        },
        {
            "Mad Layyin",
            "Hukum Mad",
            "Tanda: Fathah bertemu وْ atau يْ lalu waqaf",
            "Dibaca lunak dan lemas dengan panjang 2, 4, atau 6 harakat ketika berhenti (waqaf) setelah fathah diikuti waw sukun atau ya sukun.",
            "Contoh: قُرَيْشٍ — الْبَيْتِ — خَوْفٍ — الصَّيْفِ"
        },
        {
            "Mad Badal",
            "Hukum Mad",
            "Tanda: Hamzah bertemu huruf mad (ا / وْ / يْ) pengganti hamzah sukun",
            "Dibaca panjang 2 harakat sebagai pengganti hamzah yang sukun dan dilebur ke huruf mad.",
            "Contoh: آمَنُوا — أُوتُوا — إِيمَانًا"
        },
        {
            "Mad 'Iwadh",
            "Hukum Mad",
            "Tanda: Fathatain (ً) yang diwaqafkan di akhir kata (kecuali ة)",
            "Ketika berhenti (waqaf) pada fathatain di akhir kata, bacaan berubah menjadi fathah panjang 2 harakat (kecuali ta marbuthah yang menjadi ha sukun).",
            "Contoh: عَلِيمًا حَكِيمًا — رَحِيمًا — كَثِيرًا"
        },
        {
            "Mad Lazim Mutsaqqal Kalimi",
            "Hukum Mad",
            "Tanda: Mad bertemu huruf bertasydid dalam satu kata",
            "Terjadi ketika mad bertemu huruf bertasydid dalam satu kata. Dibaca panjang 6 harakat.",
            "Contoh: وَلَا الضَّالِّينَ — الْحَاقَّةُ — أَتُحَاجُّونِّي"
        },
        {
            "Mad Lazim Mukhaffaf Kalimi",
            "Hukum Mad",
            "Tanda: Mad bertemu huruf bersukun asli tanpa tasydid dalam satu kata",
            "Terjadi ketika mad bertemu huruf sukun asli (bukan karena waqaf) tanpa tasydid. Dibaca panjang 6 harakat.",
            "Contoh: آلْآنَ (dalam QS. Yunus: 51 & 91)"
        },
        {
            "Mad Lazim Harfi",
            "Hukum Mad",
            "Tanda: Huruf muqattha'ah di awal surah",
            "Terjadi pada huruf-huruf pembuka surah. Huruf yang ejaannya 3 huruf dengan tengahnya huruf mad dibaca 6 harakat (حَيُّ طَهُرَ = 2 harakat, نَقَصَ عَسَلَكُمْ = 6 harakat).",
            "Contoh: الم — يس — ق — ن — حم"
        },

        // 4. Qalqalah, Ra & Lam Jalalah
        {
            "Qalqalah Sughra",
            "Qalqalah, Ra & Lam",
            "Huruf: ق  ط  ب  ج  د (sukun asli / di tengah)",
            "Pantulan suara huruf qalqalah yang lebih ringan/kecil karena sukunnya asli berada di tengah kata atau saat lanjut (washal).",
            "Contoh: يَقْطَعُونَ — ابْرَاهِيمُ — يَدْعُونَ"
        },
        {
            "Qalqalah Kubra",
            "Qalqalah, Ra & Lam",
            "Huruf: ق  ط  ب  ج  د (sukun karena waqaf)",
            "Pantulan suara huruf qalqalah yang lebih kuat dan jelas karena huruf di akhir kata disukunkan akibat berhenti (waqaf).",
            "Contoh: أَحَدٌ — الْفَلَقِ — وَتَبَّ — مُحِيطٌ"
        },
        {
            "Ra Tafkhim (Tebal)",
            "Qalqalah, Ra & Lam",
            "Huruf: ر (fathah, dhammah, atau sukun setelahnya)",
            "Huruf ra dibaca tebal apabila berharakat fathah atau dhammah, atau sukun setelah fathah/dhammah (selama tidak bertemu huruf isti'la kasrah dengan syarat).",
            "Contoh: رَبِّ — يُرْزَقُونَ — مَرْيَمَ — ارْجِعِي"
        },
        {
            "Ra Tarqiq (Tipis)",
            "Qalqalah, Ra & Lam",
            "Huruf: ر (kasrah atau sukun setelah kasrah)",
            "Huruf ra dibaca tipis apabila berharakat kasrah atau sukun setelah kasrah (dan tidak bertemu huruf isti'la dalam satu kata).",
            "Contoh: رِزْقًا — فِرْعَوْنَ — لَا تُرْجَعُونَ"
        },
        {
            "Lam Jalalah Tafkhim",
            "Qalqalah, Ra & Lam",
            "Lafaz الله didahului fathah atau dhammah",
            "Lam pada lafaz Allah (الله) dibaca tebal apabila huruf sebelumnya berharakat fathah atau dhammah.",
            "Contoh: هُوَ اللَّهُ — قَالَ اللَّهُ — عَبْدُ اللَّهِ"
        },
        {
            "Lam Jalalah Tarqiq",
            "Qalqalah, Ra & Lam",
            "Lafaz الله didahului kasrah",
            "Lam pada lafaz Allah (الله) dibaca tipis apabila huruf sebelumnya berharakat kasrah.",
            "Contoh: بِسْمِ اللَّهِ — لِلَّهِ — فِي اللَّهِ"
        },

        // 5. Idgham Lainnya
        {
            "Idgham Mutamatsilain",
            "Idgham Lainnya",
            "Tanda: Dua huruf yang sama makhraj & sifatnya (pertama sukun)",
            "Dua huruf yang sama persis (huruf pertama sukun, huruf kedua hidup) dileburkan menjadi satu huruf bertasydid.",
            "Contoh: اضْرِبْ بِعَصَاكَ — إِذْ ذَهَبَ — وَقَدْ دَخَلُوا"
        },
        {
            "Idgham Mutajanisain",
            "Idgham Lainnya",
            "Tanda: Dua huruf sama makhraj, beda sifat (pertama sukun)",
            "Dua huruf yang makhrajnya sama tetapi sifatnya berbeda (pertama sukun, kedua hidup) dileburkan.",
            "Contoh: قَدْ تَبَيَّنَ — أَجِئْتُمْ — يَلْهَثْ ذَلِكَ"
        },
        {
            "Idgham Mutaqaribain",
            "Idgham Lainnya",
            "Tanda: Dua huruf berdekatan makhraj atau sifatnya (pertama sukun)",
            "Dua huruf yang berdekatan makhraj dan/atau sifatnya (pertama sukun, kedua hidup) dileburkan sesuai kaidah.",
            "Contoh: أَلَمْ نَخْلُقْكُمْ — قُلْ رَبِّ"
        }
    };

    private String selectedCategory = "Semua";
    private String searchQuery = "";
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
            case "Qalqalah, Ra & Lam":
                return "#C084FC";
            case "Idgham Lainnya":
                return "#FB7185";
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

    private boolean matchesFilter(String[] item) {
        if (!"Semua".equals(selectedCategory) && !selectedCategory.equals(item[1])) {
            return false;
        }
        if (searchQuery == null || searchQuery.trim().isEmpty()) {
            return true;
        }
        String q = searchQuery.trim().toLowerCase(Locale.ROOT);
        String combined = (item[0] + " " + item[1] + " " + item[2] + " " + item[3] + " " + item[4])
            .toLowerCase(Locale.ROOT);
        return combined.contains(q);
    }

    private void renderItems() {
        listContainer.removeAllViews();
        refreshChips();

        int shown = 0;
        for (final String[] item : TAJWID_ITEMS) {
            if (!matchesFilter(item)) {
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
            tvCat.setText(item[1].toUpperCase(Locale.ROOT));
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

        if (shown == 0) {
            TextView tvEmpty = new TextView(this);
            tvEmpty.setText("Tidak ada hukum tajwid yang cocok dengan filter/pencarian.");
            tvEmpty.setTextColor(Color.parseColor("#94A3B8"));
            tvEmpty.setTextSize(13.5f);
            tvEmpty.setPadding(dp(12), dp(24), dp(12), dp(24));
            listContainer.addView(tvEmpty);
        }

        tvCount.setText("Menampilkan " + shown + " dari " + TAJWID_ITEMS.length + " hukum tajwid");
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
        tvSub.setText("Cari hukum/huruf, pilih kategori, atau ketuk kartu untuk detail & contoh.");
        tvSub.setTextColor(Color.parseColor("#94A3B8"));
        tvSub.setTextSize(13f);
        LinearLayout.LayoutParams subLp = new LinearLayout.LayoutParams(-1, -2);
        subLp.topMargin = dp(4);
        subLp.bottomMargin = dp(12);
        tvSub.setLayoutParams(subLp);
        root.addView(tvSub);

        EditText etSearch = new EditText(this);
        etSearch.setHint("Cari hukum, huruf, atau contoh...");
        etSearch.setHintTextColor(Color.parseColor("#64748B"));
        etSearch.setTextColor(Color.parseColor("#F8FAFC"));
        etSearch.setTextSize(14f);
        etSearch.setSingleLine(true);
        etSearch.setBackground(makeBg("#171A1F", "#2A3038", 14f, 1));
        etSearch.setPadding(dp(14), dp(10), dp(14), dp(10));
        LinearLayout.LayoutParams srLp = new LinearLayout.LayoutParams(-1, -2);
        srLp.bottomMargin = dp(12);
        etSearch.setLayoutParams(srLp);
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                searchQuery = s != null ? s.toString() : "";
                renderItems();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
        root.addView(etSearch);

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
