package com.apkito.propinas;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.apkito.uikit.Ui;

/**
 * Propinas y Descuentos — calcula propina, total por persona y precio final con descuento.
 */
public class MainActivity extends Activity {
    private static final int C1 = 0xFF5B4BE8, C2 = 0xFF9F8CF7;
    private static final int DARK = 0xFF1B1648, LIME = 0xFFC7F464, SOFT = 0xFFC9C5F5;

    private Ui ui;
    private EditText importe, pct, personas;
    private final TextView[] tipChips = new TextView[4];
    private final TextView[] modeChips = new TextView[2];
    private final int[] tips = {0, 10, 15, 20};
    private int tipIdx = 2, mode = 0; // 0 propina, 1 descuento
    private LinearLayout out;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        ui = new Ui(this);
        ui.statusBar(C1);
        LinearLayout root = ui.col();
        root.addView(ui.hero("APKito · Cuentas claras", "Propinas y Descuentos",
                "Calcula cuánto dejar de propina, divide la cuenta entre amigos y averigua el precio final con descuento.", C1, C2));
        LinearLayout body = ui.body();
        root.addView(body);

        LinearLayout form = ui.card();
        form.addView(ui.tv("Importe de la cuenta o precio", 13, ui.muted, false));
        importe = (EditText) ui.input("Ej.: 850,00", false);
        form.addView(importe, ui.match(6));

        form.addView(ui.tv("Porcentaje", 13, ui.muted, false), ui.match(14));
        LinearLayout tr = ui.row();
        for (int i = 0; i < 4; i++) {
            final int idx = i;
            TextView c = ui.chip(tips[i] + "%", i == tipIdx, C1);
            c.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { tipIdx = idx; pct.setText(String.valueOf(tips[idx])); mode = 0; paint(); } });
            tipChips[i] = c;
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            lp.rightMargin = ui.dp(8); lp.topMargin = ui.dp(8);
            tr.addView(c, lp);
        }
        form.addView(tr);
        pct = (EditText) ui.input("Otro porcentaje: ej. 12,5", false);
        pct.setText("15");
        form.addView(pct, ui.match(8));

        form.addView(ui.tv("¿Qué quieres calcular?", 13, ui.muted, false), ui.match(14));
        LinearLayout mr = ui.row();
        String[] ms = {"Propina + dividir", "Descuento"};
        for (int i = 0; i < 2; i++) {
            final int idx = i;
            TextView c = ui.chip(ms[i], i == 0, C2);
            c.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { mode = idx; paint(); } });
            modeChips[i] = c;
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            lp.rightMargin = ui.dp(8); lp.topMargin = ui.dp(8);
            mr.addView(c, lp);
        }
        form.addView(mr);

        form.addView(ui.tv("Entre cuántas personas (solo propina)", 13, ui.muted, false), ui.match(14));
        personas = (EditText) ui.input("Ej.: 4", true);
        personas.setText("1");
        form.addView(personas, ui.match(6));
        body.addView(form);

        TextView calc = ui.button("Calcular", C1, C2);
        calc.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { calc(); } });
        body.addView(calc);

        out = ui.col();
        body.addView(out);

        LinearLayout tipsCard = ui.card();
        tipsCard.addView(ui.tv("¿Cuánto se acostumbra de propina?", 16, ui.ink, true));
        tipsCard.addView(ui.kv("México", "10–15 % en restaurantes", ui.ink, true));
        tipsCard.addView(ui.kv("España", "5–10 % si la atención fue buena", ui.ink, true));
        tipsCard.addView(ui.kv("Colombia", "10 % sugerido (en algunos locales se incluye)", ui.ink, true));
        tipsCard.addView(ui.kv("Argentina y Chile", "10 % habitual", ui.ink, true));
        tipsCard.addView(ui.kv("Perú", "5–10 %", ui.ink, true));
        tipsCard.addView(ui.tv("En varios países la propina ya viene incluida en la cuenta: revisa el ticket antes de dejar más.", 12, ui.muted, false), ui.match(8));
        body.addView(tipsCard);

        TextView foot = ui.tv("Hecho por APKito · cálculos rápidos para el día a día.", 12, ui.muted, false);
        foot.setPadding(0, ui.dp(14), 0, 0);
        body.addView(foot);

        setContentView(ui.scroll(root));
        paint();
    }

    private void paint() {
        for (int i = 0; i < 4; i++) {
            boolean on = i == tipIdx && mode == 0;
            tipChips[i].setTextColor(on ? 0xFFFFFFFF : ui.ink);
            tipChips[i].setBackground(on ? ui.rd(C1, 20) : ui.rdStroke(ui.card, 20, ui.line, 1.2f));
            tipChips[i].setTypeface(on ? Ui.heavy() : Typeface.DEFAULT);
        }
        for (int i = 0; i < 2; i++) {
            boolean on = i == mode;
            modeChips[i].setTextColor(on ? 0xFFFFFFFF : ui.ink);
            modeChips[i].setBackground(on ? ui.rd(C2, 20) : ui.rdStroke(ui.card, 20, ui.line, 1.2f));
            modeChips[i].setTypeface(on ? Ui.heavy() : Typeface.DEFAULT);
        }
    }

    private void kv(LinearLayout box, String k, String v, int col, boolean bold) {
        LinearLayout r = ui.row();
        r.setPadding(0, ui.dp(6), 0, ui.dp(6));
        r.addView(ui.tv(k, 13.5f, SOFT, false), ui.weight(1f));
        TextView c = ui.tv(v, 14.5f, col, bold);
        c.setGravity(Gravity.END);
        r.addView(c);
        box.addView(r);
    }

    private void calc() {
        out.removeAllViews();
        double amt = Ui.parse(importe.getText().toString());
        if (!(amt > 0) || amt > 1e12) { ui.toast("Introduce un importe válido (ej.: 850,00)"); return; }
        double p = Ui.parse(pct.getText().toString());
        if (Double.isNaN(p)) p = 0;
        if (p < 0 || p > 100) { ui.toast("El porcentaje debe estar entre 0 y 100"); return; }
        String ps = Ui.num(p, p == Math.rint(p) ? 0 : 2) + " %";

        if (mode == 0) {
            double tip = amt * p / 100.0;
            double total = amt + tip;
            double nPer = Ui.parse(personas.getText().toString());
            if (Double.isNaN(nPer) || nPer < 1) nPer = 1;
            if (nPer > 100) nPer = 100;
            int n = (int) Math.round(nPer);
            double per = total / n;
            LinearLayout panel = ui.panel(DARK, 26, 18);
            panel.setLayoutParams(ui.match(16));
            panel.addView(ui.tv(n > 1 ? "CADA PERSONA PAGA" : "TOTAL A PAGAR", 11.5f, SOFT, true));
            panel.addView(ui.tv(Ui.brl(per), 36, LIME, true), ui.match(2));
            panel.addView(ui.divider());
            kv(panel, "Consumo", Ui.brl(amt), 0xFFFFFFFF, false);
            kv(panel, "Propina (" + ps + ")", Ui.brl(tip), 0xFFFFFFFF, true);
            kv(panel, "Total con propina", Ui.brl(total), LIME, true);
            if (n > 1) kv(panel, "Entre " + n + " personas", Ui.brl(per) + " c/u", 0xFFFFFFFF, true);
            panel.addView(ui.tv("Si quieres redondear: sube la propina hasta que el total sea una cifra cerrada.", 12, SOFT, false), ui.match(10));
            out.addView(panel);
        } else {
            double save = amt * p / 100.0;
            double fin = amt - save;
            LinearLayout panel = ui.panel(DARK, 26, 18);
            panel.setLayoutParams(ui.match(16));
            panel.addView(ui.tv("PRECIO FINAL CON DESCUENTO", 11.5f, SOFT, true));
            panel.addView(ui.tv(Ui.brl(fin), 36, LIME, true), ui.match(2));
            panel.addView(ui.divider());
            kv(panel, "Precio original", Ui.brl(amt), 0xFFFFFFFF, false);
            kv(panel, "Descuento (" + ps + ")", "−" + Ui.brl(save), 0xFFFFFFFF, true);
            kv(panel, "Precio final", Ui.brl(fin), LIME, true);
            double equiv = fin > 0 ? (1 - fin / amt) * 100 : 0;
            panel.addView(ui.tv("Ahorras " + Ui.brl(save) + " (" + Ui.num(equiv, 1) + " % menos).", 12.5f, SOFT, false), ui.match(10));
            out.addView(panel);

            LinearLayout tc = ui.card();
            tc.addView(ui.tv("Comparativa con otros descuentos sobre el mismo precio", 15.5f, ui.ink, true));
            int[] ds = {10, 15, 20, 25, 30, 50};
            for (int d : ds) {
                tc.addView(ui.kv(d + " % de descuento", Ui.brl(amt * (1 - d / 100.0)) + "  (ahorras " + Ui.brl(amt * d / 100.0) + ")", ui.ink, false));
            }
            out.addView(tc);
        }
        out.requestFocus();
    }
}
