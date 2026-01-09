package com.example.gvenliifreoluturucu;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    EditText inputKelime;
    Button btnDonustur;
    TextView txtSonuc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bağlantılar
        inputKelime = findViewById(R.id.inputKelime);
        btnDonustur = findViewById(R.id.btnDonustur);
        txtSonuc = findViewById(R.id.txtSonuc);

        // Butona basınca çalışacak kısım
        btnDonustur.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sifreyeCevir();
            }
        });

        // Çıkan şifreye uzun basınca kopyalama özelliği (Ekstra Puan)
        txtSonuc.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                String sifre = txtSonuc.getText().toString();
                if (!sifre.equals("...")) {
                    ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
                    ClipData clip = ClipData.newPlainText("Sifre", sifre);
                    clipboard.setPrimaryClip(clip);
                    Toast.makeText(MainActivity.this, "Şifre Kopyalandı!", Toast.LENGTH_SHORT).show();
                }
                return true;
            }
        });
    }

    private void sifreyeCevir() {
        String kelime = inputKelime.getText().toString();

        if (kelime.isEmpty()) {
            Toast.makeText(this, "Lütfen bir kelime yazın!", Toast.LENGTH_SHORT).show();
            return;
        }

        // 1. Adım: Tüm harfleri işle
        StringBuilder yeniSifre = new StringBuilder();

        for (char harf : kelime.toCharArray()) {
            switch (Character.toLowerCase(harf)) {
                case 'a': yeniSifre.append("@"); break;
                case 'e': yeniSifre.append("3"); break;
                case 'i': yeniSifre.append("1"); break;
                case 'o': yeniSifre.append("0"); break;
                case 's': yeniSifre.append("$"); break;
                case 't': yeniSifre.append("7"); break;
                case 'b': yeniSifre.append("8"); break;
                default:
                    // Eğer özel bir harf değilse, rastgele büyük/küçük yap
                    if (Math.random() > 0.5) {
                        yeniSifre.append(Character.toUpperCase(harf));
                    } else {
                        yeniSifre.append(harf);
                    }
            }
        }

        // 2. Adım: Sonuna Güvenlik İçin Rastgele Sayı Ekle
        Random random = new Random();
        int rastgeleSayi = random.nextInt(999); // 0 ile 999 arası
        yeniSifre.append("_").append(rastgeleSayi);

        // Sonucu Ekrana Yaz
        txtSonuc.setText(yeniSifre.toString());
    }
}