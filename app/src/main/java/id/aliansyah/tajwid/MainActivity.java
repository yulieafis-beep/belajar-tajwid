package id.aliansyah.tajwid;

import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String[][] TAJWID_ITEMS = {
        {
            "Izhar Halqi",
            "Nun Sukun / Tanwin",
            "Huruf: ء  هـ  ع  ح  غ  خ",
            "Dibaca jelas dan terang tanpa dengung ketika bertemu salah satu dari enam huruf tenggorokan.",
            "Contoh: مَنْ آمَنَ — عَذَابٌ أَلِيمٌ"
        },
        {
            "Idgham Bighunnah",
            "Nun Sukun / Tanwin",
            "Huruf: ي  ن  م  و",
            "Suara nun sukun atau tanwin dileburkan ke dalam huruf berikutnya disertai dengung (ghunnah) sekitar 2 harakat.",
            "Contoh: مَنْ يَقُولُ — خَيْرًا يَرَى"
        },
        {
            "Idgham Bilaghunnah",
            "Nun Sukun / Tanwin",
            "Huruf: ل  ر",
            "Dibaca lebur ke huruf lam atau ra tanpa disertai dengung.",
            "Contoh: مِنْ رَبِّهِمْ — هُدًى لِلْمُتَّقِينَ"
        },
        {
            "Iqlab",
            "Nun Sukun / Tanwin",
            "Huruf: ب",
            "Bunyi nun sukun atau tanwin diubah menjadi suara mim mati (مْ) yang samar disertai dengung saat bertemu huruf ba.",
            "Contoh: مِنْ بَعْدِ — سَمِيعٌ بَصِيرٌ"
        },
        {
            "Ikhfa Haqiqi",
            "Nun Sukun / Tanwin",
            "Huruf: ت  ث  ج  د  ذ  ز  س  ش  ص  ض  ط  ظ  ف  ق  ك",
            "Dibaca samar antara jelas dan idgham dengan dengung yang ditahan sekitar 2 harakat.",
            "Contoh: كُنْتُمْ — مِنْ قَبْلُ"
        },
        {
            "Ghunnah Musyaddadah",
            "Mim & Nun Bertasydid",
            "Huruf: مّ  نّ",
            "Wajib dibaca dengung yang jelas dan ditahan sekitar 2 harakat ketika ada nun atau mim bertasydid.",
            "Contoh: إِنَّ — ثُمَّ"
        },
        {
            "Idgham Mimi (Mutamatsilain)",
            "Mim Sukun",
            "Huruf: م",
            "Mim sukun bertemu huruf mim dibaca lebur disertai dengung 2 harakat.",
            "Contoh: لَكُمْ مَا كَسَبْتُمْ"
        },
        {
            "Ikhfa Syafawi",
            "Mim Sukun",
            "Huruf: ب",
            "Mim sukun bertemu huruf ba dibaca samar di bibir dengan dengung sekitar 2 harakat.",
            "Contoh: تَرْمِيهِمْ بِحِجَارَةٍ"
        },
        {
            "Izhar Syafawi",
            "Mim Sukun",
            "Huruf: Semua huruf selain م dan ب",
            "Mim sukun dibaca jelas tanpa dengung ketika bertemu huruf selain mim dan ba.",
            "Contoh: هُمْ فِيهَا — عَلَيْهِمْ وَلَا"
        }
    };

    private int dp(int value) {
        float density = getResources().getDisplayMetrics().density;
        return Math.round(value * density);
    }

    private GradientDrawable makeCardBg(String bgHex, String borderHex, float radiusDp) {
        GradientDrawable gd = new GradientDrawable();
        gd.setColor(Color.parseColor(bgHex));
        gd.setCornerRadius(dp((int) radiusDp));
        gd.setStroke(dp(1), Color.parseColor(borderHex));
        return gd;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(Color.parseColor("#111315"));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(16), dp(20), dp(16), dp(28));
        scroll.addView(root);

        TextView tvHeader = new TextView(this);
        tvHeader.setText("Belajar Tajwid");
        tvHeader.setTextColor(Color.parseColor("#F8FAFC"));
        tvHeader.setTextSize(24f);
        tvHeader.setTypeface(null, Typeface.BOLD);
        root.addView(tvHeader);

        TextView tvSub = new TextView(this);
        tvSub.setText("Ketuk salah satu hukum tajwid untuk melihat huruf, cara baca, dan contoh.");
        tvSub.setTextColor(Color.parseColor("#94A3B8"));
        tvSub.setTextSize(13f);
        LinearLayout.LayoutParams subLp = new LinearLayout.LayoutParams(-1, -2);
        subLp.topMargin = dp(4);
        subLp.bottomMargin = dp(16);
        tvSub.setLayoutParams(subLp);
        root.addView(tvSub);

        for (int i = 0; i < TAJWID_ITEMS.length; i++) {
            final String[] item = TAJWID_ITEMS[i];
            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setBackground(makeCardBg("#1A1E23", "#2A313A", 16f));
            card.setPadding(dp(16), dp(14), dp(16), dp(14));

            LinearLayout.LayoutParams cLp = new LinearLayout.LayoutParams(-1, -2);
            if (i > 0) cLp.topMargin = dp(10);
            card.setLayoutParams(cLp);

            TextView tvCat = new TextView(this);
            tvCat.setText(item[1].toUpperCase());
            tvCat.setTextColor(Color.parseColor("#34D399"));
            tvCat.setTextSize(11f);
            tvCat.setTypeface(null, Typeface.BOLD);
            card.addView(tvCat);

            TextView tvName = new TextView(this);
            tvName.setText(item[0]);
            tvName.setTextColor(Color.parseColor("#F8FAFC"));
            tvName.setTextSize(17f);
            tvName.setTypeface(null, Typeface.BOLD);
            LinearLayout.LayoutParams nLp = new LinearLayout.LayoutParams(-1, -2);
            nLp.topMargin = dp(2);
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

            root.addView(card);
        }

        setContentView(scroll);
    }
}
