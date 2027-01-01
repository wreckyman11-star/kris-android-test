package com.kris.helloworld;
import android.app.Activity;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private final String[] labels = {"Home", "Orders", "Support", "Live Chat"};
    private final String[] icons = {"⌂", "▦", "🎧", "💬"};
    private TextView title;
    private LinearLayout[] items = new LinearLayout[4];
    private TextView[] iconViews = new TextView[4];
    private TextView[] labelViews = new TextView[4];
    private View pill;
    private int selected = 0;

    private GradientDrawable rounded(int color, float radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }
    private int dp(int v) { return (int)(v * getResources().getDisplayMetrics().density); }

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(Color.rgb(247,248,252));

        title = new TextView(this);
        title.setText("Home");
        title.setTextSize(34);
        title.setTextColor(Color.rgb(24,24,32));
        title.setGravity(Gravity.CENTER);
        root.addView(title, new FrameLayout.LayoutParams(-1, -1));

        FrameLayout barWrap = new FrameLayout(this);
        barWrap.setBackground(rounded(Color.rgb(22,22,30), dp(36)));
        barWrap.setElevation(dp(18));
        FrameLayout.LayoutParams barLp = new FrameLayout.LayoutParams(-1, dp(84));
        barLp.gravity = Gravity.BOTTOM;
        barLp.setMargins(dp(18), 0, dp(18), dp(24));
        root.addView(barWrap, barLp);

        pill = new View(this);
        pill.setBackground(rounded(Color.rgb(124,92,255), dp(28)));
        FrameLayout.LayoutParams pillLp = new FrameLayout.LayoutParams(dp(76), dp(64));
        pillLp.gravity = Gravity.CENTER_VERTICAL;
        pillLp.leftMargin = dp(10);
        barWrap.addView(pill, pillLp);

        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        barWrap.addView(row, new FrameLayout.LayoutParams(-1, -1));

        for (int i = 0; i < 4; i++) {
            final int idx = i;
            LinearLayout item = new LinearLayout(this);
            item.setOrientation(LinearLayout.VERTICAL);
            item.setGravity(Gravity.CENTER);
            item.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1f));
            TextView icon = new TextView(this);
            icon.setText(icons[i]);
            icon.setTextSize(24);
            icon.setGravity(Gravity.CENTER);
            TextView label = new TextView(this);
            label.setText(labels[i]);
            label.setTextSize(12);
            label.setGravity(Gravity.CENTER);
            item.addView(icon);
            item.addView(label);
            icon.setClickable(false); label.setClickable(false);
            item.setClickable(true);
            item.setOnClickListener(v -> select(idx, true));
            items[i] = item; iconViews[i] = icon; labelViews[i] = label;
            row.addView(item);
        }
        setContentView(root);
        root.post(() -> select(0, false));
        if (getIntent() != null && getIntent().getBooleanExtra("demo", false)) {
            android.os.Handler h = new android.os.Handler(getMainLooper());
            for (int i = 1; i <= 4; i++) {
                final int idx = i % 4;
                h.postDelayed(() -> select(idx, true), 6000L + 2500L * i);
            }
        }
    }

    private void select(int idx, boolean animate) {
        selected = idx;
        title.setText(labels[idx]);
        title.setAlpha(0f); title.setTranslationY(dp(14));
        title.animate().alpha(1f).translationY(0).setDuration(320).start();
        int barWidth = ((View) pill.getParent()).getWidth();
        float itemWidth = barWidth / 4f;
        float targetX = itemWidth * idx + (itemWidth - pill.getWidth()) / 2f;
        if (animate) {
            ObjectAnimator.ofFloat(pill, "x", pill.getX(), targetX)
                .setDuration(420).start();
            pill.animate().scaleX(1.18f).setDuration(160)
                .withEndAction(() -> pill.animate().scaleX(1f).setDuration(220)
                    .setInterpolator(new OvershootInterpolator(2.2f)).start()).start();
        } else {
            pill.setX(targetX);
        }
        for (int i = 0; i < 4; i++) {
            boolean on = i == idx;
            iconViews[i].setTextColor(on ? Color.WHITE : Color.rgb(150,150,165));
            labelViews[i].setTextColor(on ? Color.WHITE : Color.rgb(150,150,165));
            float s = on ? 1.28f : 1f;
            iconViews[i].animate().scaleX(s).scaleY(s)
                .translationY(on ? -dp(3) : 0)
                .setDuration(380)
                .setInterpolator(new OvershootInterpolator(2.6f)).start();
            labelViews[i].animate().alpha(on ? 1f : 0.75f).setDuration(250).start();
        }
    }
}
