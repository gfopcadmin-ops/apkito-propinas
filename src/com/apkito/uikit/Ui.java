package com.apkito.uikit;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/**
 * APKito shared UI kit (com.apkito.uikit.Ui).
 * Plain framework views, no AndroidX. Look: cream background, white rounded cards,
 * gradient hero header, pill chips, gradient main buttons, dark "resultado" panels.
 */
public class Ui {
    public final Activity a;
    public final int bg = 0xFFF4F3FF;
    public final int card = 0xFFFFFFFF;
    public final int ink = 0xFF1B1648;
    public final int muted = 0xFF6B6890;
    public final int line = 0xFFE3DFFB;
    public final int field = 0xFFECEAFF;
    public final int ok = 0xFF0E9F6E;
    public final int bad = 0xFFDC2626;

    public Ui(Activity a) { this.a = a; }

    public int dp(float v) { return Math.round(v * a.getResources().getDisplayMetrics().density); }

    public static Typeface heavy() { return Typeface.create("sans-serif-negro", Typeface.NORMAL); }
    public static Typeface medium() { return Typeface.create("medio-sans-serif", Typeface.NORMAL); }

    public GradientDrawable rd(int fill, float radiusDp) {
        GradientDrawable g = new GradientDrawable();
        g.setShape(GradientDrawable.RECTANGLE);
        g.setColor(fill);
        g.setCornerRadius(dp(radiusDp));
        return g;
    }

    public GradientDrawable rdStroke(int fill, float radiusDp, int stroke, float sw) {
        GradientDrawable g = rd(fill, radiusDp);
        g.setStroke(dp(sw), stroke);
        return g;
    }

    public GradientDrawable grad(int c1, int c2, float radiusDp) {
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{c1, c2});
        g.setShape(GradientDrawable.RECTANGLE);
        g.setCornerRadius(dp(radiusDp));
        return g;
    }

    /** Gradient with only the bottom corners rounded (hero header). */
    public GradientDrawable gradBottom(int c1, int c2, float radiusDp) {
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{c1, c2});
        float r = dp(radiusDp);
        g.setShape(GradientDrawable.RECTANGLE);
        g.setCornerRadii(new float[]{0, 0, 0, 0, r, r, r, r});
        return g;
    }

    public LinearLayout col() {
        LinearLayout l = new LinearLayout(a);
        l.setOrientation(LinearLayout.VERTICAL);
        return l;
    }

    public LinearLayout row() {
        LinearLayout l = new LinearLayout(a);
        l.setOrientation(LinearLayout.HORIZONTAL);
        l.setGravity(Gravity.CENTER_VERTICAL);
        return l;
    }

    public LinearLayout.LayoutParams match(int top) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(top);
        return lp;
    }

    public LinearLayout.LayoutParams wrap(int top) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(top);
        return lp;
    }

    public LinearLayout.LayoutParams weight(float w) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, w);
        return lp;
    }

    public TextView tv(String s, float sp, int color, boolean bold) {
        TextView t = new TextView(a);
        t.setText(s);
        t.setTextColor(color);
        t.setTextSize(sp);
        t.setTypeface(bold ? heavy() : Typeface.DEFAULT);
        t.setLineSpacing(dp(2), 1f);
        return t;
    }

    public TextView h2(String s) {
        TextView t = tv(s, 15, ink, true);
        t.setLayoutParams(match(16));
        t.setLetterSpacing(0.01f);
        return t;
    }

    public TextView heroKicker(String s) {
        TextView t = tv(s.toUpperCase(), 11, 0xE6FFFFFF, true);
        t.setLetterSpacing(0.14f);
        return t;
    }

    /** Hero gradient header. Returns the header; caller adds padding via inside() helper below. */
    public LinearLayout hero(String kicker, String title, String sub, int c1, int c2) {
        LinearLayout h = col();
        h.setBackground(gradBottom(c1, c2, 28));
        h.setPadding(dp(22), dp(26), dp(22), dp(26));
        if (kicker != null && kicker.length() > 0) h.addView(heroKicker(kicker));
        TextView tt = tv(title, 25, Color.WHITE, true);
        tt.setLineSpacing(0, 0.95f);
        LinearLayout.LayoutParams lp = match(kicker != null ? 6 : 0);
        h.addView(tt, lp);
        if (sub != null && sub.length() > 0) {
            TextView ss = tv(sub, 13.5f, 0xCCFFFFFF, false);
            h.addView(ss, match(6));
        }
        return h;
    }

    public LinearLayout card() {
        LinearLayout c = col();
        c.setBackground(rd(card, 22));
        c.setPadding(dp(16), dp(16), dp(16), dp(16));
        c.setElevation(dp(1.5f));
        c.setLayoutParams(match(14));
        return c;
    }

    public LinearLayout panel(int fill, float radius, float pad) {
        LinearLayout c = col();
        c.setBackground(rd(fill, radius));
        c.setPadding(dp(pad), dp(pad), dp(pad), dp(pad));
        return c;
    }

    public TextView input(String hint, boolean numeric) {
        EditText e = new EditText(a);
        e.setHint(hint);
        e.setTextColor(ink);
        e.setHintTextColor(0xFF9C99BE);
        e.setTextSize(16);
        e.setSingleLine(true);
        e.setBackground(rdStroke(field, 14, line, 1.2f));
        e.setPadding(dp(14), dp(12), dp(14), dp(12));
        e.setInputType(numeric ? InputType.TYPE_CLASS_NUMBER : InputType.TYPE_CLASS_TEXT);
        e.setLayoutParams(match(0));
        return e;
    }

    public TextView button(String s, int c1, int c2) {
        TextView b = tv(s, 16, Color.WHITE, true);
        b.setGravity(Gravity.CENTER);
        b.setBackground(grad(c1, c2, 16));
        b.setPadding(dp(10), dp(15), dp(10), dp(15));
        b.setElevation(dp(2));
        b.setLayoutParams(match(14));
        b.setClickable(true);
        return b;
    }

    public TextView chip(String s, boolean on, int accent) {
        TextView t = tv(s, 13.5f, on ? Color.WHITE : ink, on);
        t.setGravity(Gravity.CENTER);
        t.setPadding(dp(14), dp(9), dp(14), dp(9));
        t.setBackground(on ? rd(accent, 20) : rdStroke(card, 20, line, 1.2f));
        return t;
    }

    /** Label + value row used in result breakdowns. */
    public LinearLayout kv(String k, String v, int vColor, boolean vBold) {
        LinearLayout r = row();
        r.setPadding(0, dp(5), 0, dp(5));
        TextView a1 = tv(k, 14, muted, false);
        r.addView(a1, weight(1f));
        TextView a2 = tv(v, 14.5f, vColor, vBold);
        a2.setGravity(Gravity.END);
        r.addView(a2);
        return r;
    }

    public View space(int h) {
        View v = new View(a);
        v.setLayoutParams(new LinearLayout.LayoutParams(1, dp(h)));
        return v;
    }

    public View divider() {
        View v = new View(a);
        v.setBackgroundColor(line);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(1));
        lp.topMargin = dp(10);
        lp.bottomMargin = dp(4);
        v.setLayoutParams(lp);
        return v;
    }

    public ScrollView scroll(LinearLayout content) {
        ScrollView s = new ScrollView(a);
        s.setBackgroundColor(bg);
        s.setFillViewport(true);
        s.addView(content, new ScrollView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        return s;
    }

    public void statusBar(int color) {
        try { a.getWindow().setStatusBarColor(color); } catch (Throwable ignored) {}
        try { a.getWindow().setNavigationBarColor(bg); } catch (Throwable ignored) {}
    }

    /** Body wrapper with 16dp horizontal padding. */
    public LinearLayout body() {
        LinearLayout b = col();
        b.setPadding(dp(16), dp(4), dp(16), dp(28));
        return b;
    }

    public void toast(String s) {
        android.widget.Toast.makeText(a, s, android.widget.Toast.LENGTH_SHORT).show();
    }

    /** Format a double as Brazilian money, e.g. 1234.5 -> "R$ 1.234,50". */
        /** Formatea como moneda en español: 1234.5 -> "$ 1.234,50". */
    public static String brl(double v) {
        boolean neg = v < 0;
        return (neg ? "-$ " : "$ ") + num(Math.abs(v), 2);
    }

    public static String num(double v, int dec) {
        String s = String.format(java.util.Locale.US, "%," + "." + dec + "f", v);
        return s.replace(',', 'X').replace('.', ',').replace('X', '.');
    }

    /** Acepta "1.234,56", "1234,56", "1234.56" o "1234". */
    public static double parse(String s) {
        if (s == null) return Double.NaN;
        s = s.replace("$", "").replace(" ", "").trim();
        if (s.length() == 0) return Double.NaN;
        if (s.indexOf(',') >= 0) s = s.replace(".", "").replace(',', '.');
        try { return Double.parseDouble(s); } catch (Exception e) { return Double.NaN; }
    }
}
