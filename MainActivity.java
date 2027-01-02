Java

package id.aivideostudio.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

private final int bg = Color.rgb(12, 14, 28);  
private final int panel = Color.rgb(25, 28, 48);  
private final int white = Color.WHITE;  
private final int muted = Color.rgb(164, 170, 192);  
private final int purple = Color.rgb(137, 93, 255);  
private LinearLayout root;  

@Override  
public void onCreate(Bundle state) {  
    super.onCreate(state);  
    getWindow().setStatusBarColor(bg);  
    getWindow().setNavigationBarColor(bg);  
    showDashboard();  
}  

private int dp(float value) {  
    return (int) (value * getResources().getDisplayMetrics().density);  
}  

private GradientDrawable shape(int color, int radius) {  
    GradientDrawable d = new GradientDrawable();  
    d.setColor(color);  
    d.setCornerRadius(dp(radius));  
    return d;  
}  

private TextView label(String value, int size, int color, boolean bold) {  
    TextView t = new TextView(this);  
    t.setText(value);  
    t.setTextSize(size);  
    t.setTextColor(color);  
    if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);  
    return t;  
}  

private LinearLayout vertical() {  
    LinearLayout l = new LinearLayout(this);  
    l.setOrientation(LinearLayout.VERTICAL);  
    return l;  
}  

private LinearLayout horizontal() {  
    LinearLayout l = new LinearLayout(this);  
    l.setOrientation(LinearLayout.HORIZONTAL);  
    l.setGravity(Gravity.CENTER_VERTICAL);  
    return l;  
}  

private void space(LinearLayout parent, int height) {  
    View v = new View(this);  
    parent.addView(v, new LinearLayout.LayoutParams(  
            1, dp(height)));  
}  

private void showDashboard() {  
    ScrollView scroll = new ScrollView(this);  
    scroll.setFillViewport(true);  

    root = vertical();  
    root.setPadding(dp(20), dp(20), dp(20), dp(30));  
    root.setBackgroundColor(bg);  

    LinearLayout header = horizontal();  

    TextView logo = label("◆", 28, purple, true);  
    header.addView(logo);  

    LinearLayout brand = vertical();  
    TextView name = label("AI VIDEO STUDIO", 17, white, true);  
    TextView version = label("CREATIVE WORKSPACE  •  V0.2", 9, muted, true);  
    brand.addView(name);  
    brand.addView(version);  

    LinearLayout.LayoutParams brandParams =  
            new LinearLayout.LayoutParams(0, -2, 1);  
    brandParams.leftMargin = dp(10);  
    header.addView(brand, brandParams);  

    TextView profile = label("ADMIN", 11, white, true);  
    profile.setPadding(dp(13), dp(9), dp(13), dp(9));  
    profile.setBackground(shape(panel, 20));  
    header.addView(profile);  

    root.addView(header);  
    space(root, 25);  

    LinearLayout hero = vertical();  
    hero.setPadding(dp(20), dp(23), dp(20), dp(23));  
    hero.setBackground(shape(Color.rgb(48, 35, 91), 22));  

    TextView tag = label("YOUR AI CREATIVE STUDIO", 10,  
            Color.rgb(207, 190, 255), true);  

    TextView title = label("Create Videos.\nPowered by AI.", 29,  
            white, true);  

    TextView description = label(  
            "Satu ruang kerja untuk membuat, mengelola, dan mengembangkan konten video.",  
            13, Color.rgb(222, 215, 244), false);  

    description.setPadding(0, dp(10), 0, 0);  

    hero.addView(tag);  
    space(hero, 12);  
    hero.addView(title);  
    hero.addView(description);  

    root.addView(hero);  
    space(root, 25);  

    section("AI CREATION TOOLS", "CREATE");  

    addFeature("✦", "Text to Video",  
            "Ubah ide dan teks menjadi video",  
            "text");  

    addFeature("▧", "Photo to Video",  
            "Hidupkan foto menggunakan AI",  
            "photo");  

    addFeature("◈", "Video to Video",  
            "Transformasi video dengan AI",  
            "video");  

    addFeature("◉", "AI Avatar",  
            "Buat presenter dan avatar virtual",  
            "avatar");  

    addFeature("♫", "AI Voice",  
            "Buat narasi dan suara AI",  
            "voice");  

    addFeature("✂", "Video Editor",  
            "Edit klip, audio, dan subtitle",  
            "editor");  

    space(root, 20);  
    section("TEAM WORKSPACE", "MANAGE");  

    addFeature("▤", "My Projects",  
            "Kelola seluruh proyek video",  
            "projects");  

    addFeature("♙", "Team Management",  
            "Kelola admin dan karyawan",  
            "team");  

    addFeature("⚙", "Settings",  
            "Pengaturan aplikasi dan akun",  
            "settings");  

    space(root, 22);  

    LinearLayout status = vertical();  
    status.setPadding(dp(16), dp(16), dp(16), dp(16));  
    status.setBackground(shape(panel, 16));  

    status.addView(label("SYSTEM STATUS", 11,  
            Color.rgb(184, 166, 255), true));  

    space(status, 8);  

    status.addView(label("Dashboard: Ready", 13, white, true));  
    status.addView(label(  
            "AI Backend: Not Connected\nFirebase: Configuration Added\nAI Generation: Not Active",  
            12, muted, false));  

    root.addView(status);  

    space(root, 20);  

    TextView footer = label(  
            "AI VIDEO STUDIO  •  DEVELOPMENT BUILD 0.2",  
            10, muted, false);  
    footer.setGravity(Gravity.CENTER);  
    root.addView(footer);  

    scroll.addView(root);  
    setContentView(scroll);  
}  

private void section(String title, String action) {  
    LinearLayout row = horizontal();  

    TextView heading = label(title, 12, muted, true);  
    row.addView(heading);  

    View spacer = new View(this);  
    row.addView(spacer, new LinearLayout.LayoutParams(  
            0, 1, 1));  

    TextView badge = label(action, 9,  
            Color.rgb(190, 171, 255), true);  
    row.addView(badge);  

    root.addView(row);  
    space(root, 12);  
}  

private void addFeature(String icon, String title,  
                        String detail, String key) {  

    LinearLayout card = horizontal();  
    card.setPadding(dp(14), dp(15), dp(14), dp(15));  
    card.setBackground(shape(panel, 16));  
    card.setElevation(dp(2));  

    LinearLayout iconBox = vertical();  
    iconBox.setGravity(Gravity.CENTER);  
    iconBox.setBackground(shape(  
            Color.rgb(55, 43, 91), 13));  

    TextView symbol = label(icon, 22,  
            Color.rgb(194, 170, 255), true);  

    iconBox.addView(symbol);  

    card.addView(iconBox, new LinearLayout.LayoutParams(  
            dp(48), dp(48)));  

    LinearLayout info = vertical();  
    info.setPadding(dp(13), 0, 0, 0);  

    info.addView(label(title, 15, white, true));  

    TextView desc = label(detail, 11, muted, false);  
    desc.setPadding(0, dp(4), 0, 0);  
    info.addView(desc);  

    card.addView(info, new LinearLayout.LayoutParams(  
            0, -2, 1));  

    TextView arrow = label("›", 25, muted, true);  
    card.addView(arrow);  

    LinearLayout.LayoutParams params =  
            new LinearLayout.LayoutParams(  
                    -1, -2);  
    params.bottomMargin = dp(10);  

    card.setOnClickListener(v -> openFeature(title, key));  

    root.addView(card, params);  
}  

private void openFeature(String title, String key) {  

    if ("settings".equals(key)) {  
        showInfo(title,  
                "Pengaturan aplikasi akan mencakup profil, preferensi, dan konfigurasi layanan.");  
        return;  
    }  

    if ("projects".equals(key)) {  
        showInfo(title,  
                "Area proyek akan menampilkan daftar proyek, pemilik, status, dan hasil video. Penyimpanan proyek belum terhubung.");  
        return;  
    }  

    if ("team".equals(key)) {  
        showInfo(title,  
                "Manajemen tim memerlukan Firebase Authentication dan database. Undangan karyawan hanya dapat dilakukan oleh admin.");  
        return;  
    }  

    showFeaturePage(title, key);  
}  

private void showFeaturePage(String title, String key) {  

    LinearLayout page = vertical();  
    page.setPadding(dp(22), dp(25), dp(22), dp(25));  
    page.setBackgroundColor(bg);  

    TextView back = label("‹  BACK TO DASHBOARD",  
            13, Color.rgb(190, 171, 255), true);  

    back.setOnClickListener(v -> showDashboard());  
    page.addView(back);  

    space(page, 35);  

    page.addView(label("AI CREATION STUDIO",  
            11, purple, true));  

    space(page, 12);  

    page.addView(label(title, 29, white, true));  

    space(page, 12);  

    String description;  

    switch (key) {  
        case "text":  
            description = "Buat konsep video dari deskripsi teks dan prompt kreatif.";  
            break;  
        case "photo":  
            description = "Pilih gambar dan siapkan instruksi animasi untuk mengubahnya menjadi video.";  
            break;  
        case "video":  
            description = "Siapkan video sumber dan instruksi transformasi visual.";  
            break;  
        case "avatar":  
            description = "Siapkan presenter virtual dan naskah yang akan dibawakan.";  
            break;  
        case "voice":  
            description = "Siapkan teks narasi dan pengaturan suara.";  
            break;  
        default:  
            description = "Area pengeditan video dan pengelolaan konten.";  
            break;  
    }  

    TextView desc = label(description, 14, muted, false);  
    page.addView(desc);  

    space(page, 30);  

    LinearLayout box = vertical();  
    box.setPadding(dp(18), dp(20), dp(18), dp(20));  
    box.setBackground(shape(panel, 18));  

    box.addView(label("WORKSPACE", 12,  
            Color.rgb(190, 171, 255), true));  

    space(box, 20);  

    TextView status = label(  
            "Belum terhubung ke AI Provider",  
            15, white, true);  
    box.addView(status);  

    space(box, 10);  

    box.addView(label(  
            "Layar fitur sudah tersedia. Untuk menghasilkan konten, aplikasi masih membutuhkan backend, API AI, penyimpanan, dan pengaturan keamanan.",  
            13, muted, false));  

    space(box, 22);  

    Button setup = new Button(this);  
    setup.setText("Lihat Status Integrasi");  
    setup.setTextColor(white);  
    setup.setBackground(shape(purple, 12));  

    setup.setOnClickListener(v -> showInfo(  
            "Status Integrasi",  
            "Dashboard: Aktif\nFirebase: Konfigurasi ditambahkan\nBackend: Belum tersedia\nAI Provider: Belum tersedia\nAI Generation: Belum aktif"  
    ));  

    box.addView(setup, new LinearLayout.LayoutParams(  
            -1, dp(52)));  

    page.addView(box);  

    ScrollView scroll = new ScrollView(this);  
    scroll.addView(page);  
    setContentView(scroll);  
}  

private void showInfo(String title, String message) {  
    new AlertDialog.Builder(this)  
            .setTitle(title)  
            .setMessage(message)  
            .setPositiveButton("Mengerti", null)  
            .show();  
}  

@Override  
public void onBackPressed() {  
    showDashboard();  
}

}
