package com.example.myapplication;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class SettingsActivity extends AppCompatActivity {

    private SharedPreferences localStorage;

    private EditText edtUserName;
    private EditText edtFontSize;

    private Switch switchDarkMode;
    private Switch switchNotifications;

    private TextView txtSettingsResult;

    private Button btnSaveSettings;
    private Button btnLoadSettings;
    private Button btnClearSettings;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        localStorage = getSharedPreferences(AppConstants.STORAGE_NAME, MODE_PRIVATE);

        boolean darkMode = localStorage.getBoolean(AppConstants.DARK_MODE, false);

        if (darkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }

        setContentView(R.layout.activity_settings);

        initViews();

        loadSettings();

        btnSaveSettings.setOnClickListener(v -> saveSettings());
        btnLoadSettings.setOnClickListener(v -> loadSettings());
        btnClearSettings.setOnClickListener(v -> clearSettings());

        btnBack.setOnClickListener(v -> finish());
    }

    private void initViews() {
        edtUserName = findViewById(R.id.edtUserName);
        edtFontSize = findViewById(R.id.edtFontSize);

        switchDarkMode = findViewById(R.id.switchDarkMode);
        switchNotifications = findViewById(R.id.switchNotifications);

        txtSettingsResult = findViewById(R.id.txtSettingsResult);

        btnSaveSettings = findViewById(R.id.btnSaveSettings);
        btnLoadSettings = findViewById(R.id.btnLoadSettings);
        btnClearSettings = findViewById(R.id.btnClearSettings);
        btnBack = findViewById(R.id.btnBack);
    }

    private void saveSettings() {
        String userName = edtUserName.getText().toString();
        String fontSizeText = edtFontSize.getText().toString();

        boolean darkMode = switchDarkMode.isChecked();
        boolean notifications = switchNotifications.isChecked();

        int fontSize = AppConstants.DEFAULT_FONT_SIZE;

        if (!fontSizeText.isEmpty()) {
            fontSize = Integer.parseInt(fontSizeText);
        }

        SharedPreferences.Editor editor = localStorage.edit();

        // ФАЛЬШИВІ НАЛАШТУВАННЯ: вони тільки зберігаються, але нічого не міняють
        editor.putString(AppConstants.SETTINGS_USER_NAME, userName);
        editor.putInt(AppConstants.FONT_SIZE, fontSize);
        editor.putBoolean(AppConstants.NOTIFICATIONS, notifications);

        // РЕАЛЬНЕ НАЛАШТУВАННЯ: тема реально працює
        editor.putBoolean(AppConstants.DARK_MODE, darkMode);

        editor.apply();

        txtSettingsResult.setText(
                "Settings saved:\n" +
                        "User name: " + userName + "\n" +
                        "Dark mode: " + darkMode + "\n" +
                        "Font size: " + fontSize + "\n" +
                        "Notifications: " + notifications
        );

        if (darkMode) {
            // ============================================
            // ОСЬ ЦЕЙ РЯДОК РЕАЛЬНО ВМИКАЄ ТЕМНУ ТЕМУ
            // ============================================
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            // ============================================
            // ОСЬ ЦЕЙ РЯДОК РЕАЛЬНО ВМИКАЄ СВІТЛУ ТЕМУ
            // ============================================
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }

        recreate();
    }

    private void loadSettings() {
        String userName = localStorage.getString(AppConstants.SETTINGS_USER_NAME, "");
        boolean darkMode = localStorage.getBoolean(AppConstants.DARK_MODE, false);
        int fontSize = localStorage.getInt(
                AppConstants.FONT_SIZE,
                AppConstants.DEFAULT_FONT_SIZE
        );
        boolean notifications = localStorage.getBoolean(AppConstants.NOTIFICATIONS, false);

        edtUserName.setText(userName);
        switchDarkMode.setChecked(darkMode);
        edtFontSize.setText(String.valueOf(fontSize));
        switchNotifications.setChecked(notifications);

        txtSettingsResult.setText(
                "Loaded settings:\n" +
                        "User name: " + userName + "\n" +
                        "Dark mode: " + darkMode + "\n" +
                        "Font size: " + fontSize + "\n" +
                        "Notifications: " + notifications
        );

        // Font size і Notifications — фальшивкі
    }

    private void clearSettings() {
        SharedPreferences.Editor editor = localStorage.edit();

        editor.remove(AppConstants.SETTINGS_USER_NAME);
        editor.remove(AppConstants.FONT_SIZE);
        editor.remove(AppConstants.NOTIFICATIONS);
        editor.remove(AppConstants.DARK_MODE);

        editor.apply();

        edtUserName.setText("");
        edtFontSize.setText(String.valueOf(AppConstants.DEFAULT_FONT_SIZE));
        switchNotifications.setChecked(false);
        switchDarkMode.setChecked(false);

        txtSettingsResult.setText("Settings cleared");

        // ОСЬ ЦЕЙ РЯДОК ПОВЕРТАЄ СВІТЛУ ТЕМУ

        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);

        recreate();
    }
}