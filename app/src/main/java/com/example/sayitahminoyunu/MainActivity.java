package com.example.sayitahminoyunu;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private int randomNumber;
    private int remainingAttempts;
    private TextView textViewResult;
    private TextView textViewRemaining;
    private EditText editTextGuess;
    private Button buttonGuess;
    private Button buttonRestart;

    // YENİ EKLENEN DEĞİŞKENLER
    private TextView textViewHistory; // Tahmin geçmişini gösterecek TextView
    private StringBuilder historyLog; // Tahminleri birleştirmek için kullanılacak

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Mevcut findViewById'ler
        textViewResult = findViewById(R.id.textViewResult);
        textViewRemaining = findViewById(R.id.textViewRemaining);
        editTextGuess = findViewById(R.id.editTextGuess);
        buttonGuess = findViewById(R.id.buttonGuess);
        buttonRestart = findViewById(R.id.button);

        // YENİ EKLENEN findViewById
        // activity_main.xml'e eklediğimiz TextView'ı koda bağlıyoruz.
        textViewHistory = findViewById(R.id.textViewHistory);



        startGame(); // Oyunu başlat

        buttonGuess.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkGuess();
            }
        });
        buttonRestart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startGame();
            }
        });
    }

    // startGame METODU GÜNCELLENDİ
    // startGame METODU GÜNCELLENDİ
    private void startGame() {
        randomNumber = new Random().nextInt(101); // 0-100 arası yeni bir sayı üret
        remainingAttempts = 5; // Hakları sıfırla

        // Arayüzü başlangıç durumuna getir
        textViewResult.setText("Tahminin nedir?");
        textViewRemaining.setText("Kalan Hak: " + remainingAttempts);
        editTextGuess.setText("");
        editTextGuess.setEnabled(true);
        buttonGuess.setEnabled(true);

        // YENİ EKLENENLER: Tahmin geçmişini temizle
        historyLog = new StringBuilder(); // StringBuilder'ı sıfırla

        // GÜVENLİK KONTROLÜ EKLENDİ
        // textViewHistory'nin null olmadığından emin olalım.
        if (textViewHistory != null) {
            textViewHistory.setText("");      // Ekrondaki geçmişi temizle
        }
    }


    // checkGuess METODU GÜNCELLENDİ
    private void checkGuess() {
        String guessString = editTextGuess.getText().toString();
        if (guessString.isEmpty()) {
            Toast.makeText(this, "Lütfen bir sayı girin!", Toast.LENGTH_SHORT).show();
            return;
        }

        int playerGuess = Integer.parseInt(guessString);
        remainingAttempts--;

        String logEntry; // Tahmin geçmişi için yeni satırı tutacak olan değişken

        if (playerGuess == randomNumber) {
            textViewResult.setText("Tebrikler! Doğru tahmin: " + randomNumber);
            logEntry = playerGuess + " -> BİLDİN! \uD83C\uDF89"; // 🎉 emojisi
            endGame();
        } else if (remainingAttempts > 0) {
            if (playerGuess < randomNumber) {
                String hint = "Daha BÜYÜK bir sayı girmelisin.";
                textViewResult.setText(hint);
                logEntry = playerGuess + " -> Daha BÜYÜK";
            } else {
                String hint = "Daha KÜÇÜK bir sayı girmelisin.";
                textViewResult.setText(hint);
                logEntry = playerGuess + " -> Daha KÜÇÜK";
            }
            textViewRemaining.setText("Kalan Hak: " + remainingAttempts);
        } else {
            textViewResult.setText("Oyunu kaybettin! Doğru sayı: " + randomNumber);
            logEntry = playerGuess + " -> Son Hak ve Yanlış!";
            endGame();
        }

        // YENİ EKLENEN MANTIK: Tahmin geçmişini güncelle
        // Yeni yapılan tahmini, geçmişin en başına ekliyoruz. "\n" ile bir alt satıra geçiyoruz.
        historyLog.insert(0, logEntry + "\n");
        textViewHistory.setText(historyLog.toString());

        editTextGuess.setText(""); // Tahmin kutusunu temizle
    }

    private void endGame() {
        editTextGuess.setEnabled(false);
        buttonGuess.setEnabled(false);
        textViewRemaining.setText("Oyun Bitti!");
    }
}
