// SPDX-License-Identifier: GPL-3.0-or-later
package com.blasllavero.lectav.personal;

import android.app.*;
import android.content.*;
import android.graphics.*;
import android.net.Uri;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.*;
import android.widget.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public final class Notebook extends Activity {
    private SharedPreferences db;
    private LinearLayout page;
    private String current;
    private EditText title, notes;
    private TextToSpeech speech;
    private boolean ready;
    private int dp(int n) { return Math.round(n * getResources().getDisplayMetrics().density); }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        db = getSharedPreferences("personal_v1", MODE_PRIVATE);
        ScrollView scroll = new ScrollView(this);
        page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(20),dp(24),dp(20),dp(30));
        scroll.setBackgroundColor(0xfff4f7fb);
        scroll.addView(page);
        scroll.setOnApplyWindowInsetsListener((v,i) -> {
            v.setPadding(i.getSystemWindowInsetLeft(),i.getSystemWindowInsetTop(),
                i.getSystemWindowInsetRight(),i.getSystemWindowInsetBottom());
            return i;
        });
        setContentView(scroll);
        String id = state == null ? null : state.getString("id");
        if (id == null) home(); else edit(id);
    }
    private void label(String s, int size) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(0xff163453);
        if (size > 18) t.setTypeface(Typeface.DEFAULT_BOLD);
        t.setPadding(0,dp(9),0,dp(10));
        page.addView(t);
    }
    private void action(String name, Runnable fn) {
        Button b = new Button(this);
        b.setAllCaps(false);
        b.setText(name);
        b.setTextColor(Color.WHITE);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(0xff10645f));
        b.setOnClickListener(v -> fn.run());
        page.addView(b);
    }
    private void home() {
        current = null;
        page.removeAllViews();
        label("LECTAV   /   Personal",16);
        label("Els meus cursos",29);
        label("Treballa amb materials propis. Els cursos es desen en aquest dispositiu. Exporta’ls abans de desinstal·lar.",16);
        action("+  Nou curs", () -> edit(UUID.randomUUID().toString()));
        List<String> keys = new ArrayList<>(db.getAll().keySet());
        keys.removeIf(k -> !k.startsWith("title."));
        keys.sort(Comparator.comparing(k -> db.getString(k,""),String.CASE_INSENSITIVE_ORDER));
        for (String k : keys) action(db.getString(k,""), () -> edit(k.substring(6)));
    }
    private EditText field(String hint, String key, int lines) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setText(db.getString(key+current,""));
        e.setMinLines(lines);
        e.setSingleLine(lines == 1);
        e.setGravity(Gravity.TOP | Gravity.START);
        page.addView(e);
        return e;
    }
    private void edit(String id) {
        current = id;
        page.removeAllViews();
        action("‹  Desa i torna als cursos",this::leave);
        label("Curs i matèria",22);
        title = field("Nom del curs i de la matèria","title.",1);
        label("Material del curs",18);
        notes = field("Escriu o enganxa teoria, exercicis i solucions…","notes.",8);
        action("Desa els canvis",() -> {save(); message("Desat al dispositiu");});
        action("Afegeix text des d’un fitxer",() -> pick(1,"text/plain"));
        action("Vincula un PDF propi",() -> pick(2,"application/pdf"));
        action("Obre el PDF vinculat",this::viewPdf);
        action("Llegeix en veu alta",this::read);
        action("Atura la lectura",this::stopSpeech);
        action("Exporta els apunts (.txt)",() -> {
            save();
            startActivityForResult(new Intent(Intent.ACTION_CREATE_DOCUMENT)
                .addCategory(Intent.CATEGORY_OPENABLE).setType("text/plain")
                .putExtra(Intent.EXTRA_TITLE,"Lectav.txt"),3);
        });
    }
    private void save() {
        if (current == null) return;
        String t = title.getText().toString().trim();
        String n = notes.getText().toString();
        if (t.isEmpty() && n.isEmpty() && !db.contains("pdf."+current) && !db.contains("title."+current)) return;
        db.edit().putString("title."+current,t.isEmpty() ? "Sense títol" : t)
            .putString("notes."+current,n).apply();
    }
    private void message(String s) { Toast.makeText(this,s,Toast.LENGTH_LONG).show(); }
    private void pick(int code,String type) {
        startActivityForResult(new Intent(Intent.ACTION_OPEN_DOCUMENT)
            .addCategory(Intent.CATEGORY_OPENABLE).setType(type),code);
    }
    @Override protected void onActivityResult(int request,int result,Intent data) {
        super.onActivityResult(request,result,data);
        if (result != RESULT_OK || data == null || data.getData() == null || current == null) return;
        Uri uri = data.getData();
        ContentResolver resolver = getContentResolver();
        try {
            if (request == 1) {
                try (Reader in = new InputStreamReader(resolver.openInputStream(uri),StandardCharsets.UTF_8)) {
                    StringBuilder text = new StringBuilder();
                    char[] buf = new char[4096];
                    for (int count; (count=in.read(buf)) != -1;) {
                        if (text.length()+count > 500000) {message("El fitxer supera els 500.000 caràcters"); return;}
                        text.append(buf,0,count);
                    }
                    notes.append("\n"+text);
                    save();
                }
            } else if (request == 2) {
                resolver.takePersistableUriPermission(uri,Intent.FLAG_GRANT_READ_URI_PERMISSION);
                db.edit().putString("pdf."+current,uri.toString()).apply();
                save();
                message("PDF vinculat");
            } else if (request == 3) {
                try (OutputStream out = resolver.openOutputStream(uri,"wt")) {
                    out.write((title.getText()+"\n\n"+notes.getText()).getBytes(StandardCharsets.UTF_8));
                }
                message("Apunts exportats");
            }
        } catch (Exception e) { message("No s’ha pogut llegir o desar el fitxer"); }
    }
    private void viewPdf() {
        String pdf = db.getString("pdf."+current,null);
        if (pdf == null) {message("Vincula primer un PDF"); return;}
        try {
            startActivity(new Intent(Intent.ACTION_VIEW).setDataAndType(Uri.parse(pdf),"application/pdf")
                .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION));
        } catch (RuntimeException e) { message("Comprova el visor de PDF i l’accés al document"); }
    }
    private void read() {
        if (speech == null) {
            speech = new TextToSpeech(this,status -> runOnUiThread(() -> {
                ready = status == TextToSpeech.SUCCESS;
                if (!ready) message("Síntesi de veu no disponible");
                else if (current != null && hasWindowFocus()) read();
            }));
            return;
        }
        if (!ready) return;
        String s = notes.getText().toString();
        stopSpeech();
        int limit = TextToSpeech.getMaxSpeechInputLength();
        for (int i=0; i<s.length(); i+=limit)
            speech.speak(s.substring(i,Math.min(i+limit,s.length())),TextToSpeech.QUEUE_ADD,null,"part"+i);
    }
    private void stopSpeech() { if (speech != null) speech.stop(); }
    private void leave() { save(); stopSpeech(); home(); }
    @Override public void onBackPressed() { if (current != null) leave(); else super.onBackPressed(); }
    @Override protected void onSaveInstanceState(Bundle b) { save(); b.putString("id",current); super.onSaveInstanceState(b); }
    @Override protected void onPause() { save(); stopSpeech(); super.onPause(); }
    @Override protected void onDestroy() { if (speech != null) speech.shutdown(); super.onDestroy(); }
}
