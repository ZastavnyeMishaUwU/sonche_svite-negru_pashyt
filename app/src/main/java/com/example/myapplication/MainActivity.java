package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class MainActivity extends AppCompatActivity {

    private SharedPreferences localStorage;

    private EditText edtName;
    private EditText edtAge;
    private EditText edtEmail;
    private EditText edtPhone;

    private TextView txtResult;

    private Button btnSave;
    private Button btnLoad;
    private Button btnClear;
    private Button btnOpenSettings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        localStorage = getSharedPreferences(AppConstants.STORAGE_NAME, MODE_PRIVATE);

        boolean darkMode = localStorage.getBoolean(AppConstants.DARK_MODE, false);

        if (darkMode) {
            // ============================================
            // ОСЬ ТУТ HOME СТОРІНКА ВМИКАЄ ТЕМНУ ТЕМУ
            // ============================================
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            // ============================================
            // ОСЬ ТУТ HOME СТОРІНКА ВМИКАЄ СВІТЛУ ТЕМУ
            // ============================================
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }

        setContentView(R.layout.activity_main);

        initViews();

        loadProfile();

        btnSave.setOnClickListener(v -> saveProfile());
        btnLoad.setOnClickListener(v -> loadProfile());
        btnClear.setOnClickListener(v -> clearProfile());

        btnOpenSettings.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
            startActivity(intent);
        });
    }

    private void initViews() {
        edtName = findViewById(R.id.edtName);
        edtAge = findViewById(R.id.edtAge);
        edtEmail = findViewById(R.id.edtEmail);
        edtPhone = findViewById(R.id.edtPhone);

        txtResult = findViewById(R.id.txtResult);

        btnSave = findViewById(R.id.btnSave);
        btnLoad = findViewById(R.id.btnLoad);
        btnClear = findViewById(R.id.btnClear);
        btnOpenSettings = findViewById(R.id.btnOpenSettings);
    }

    private void saveProfile() {
        String name = edtName.getText().toString();
        String age = edtAge.getText().toString();
        String email = edtEmail.getText().toString();
        String phone = edtPhone.getText().toString();

        SharedPreferences.Editor editor = localStorage.edit();

        editor.putString(AppConstants.PROFILE_NAME, name);
        editor.putString(AppConstants.PROFILE_AGE, age);
        editor.putString(AppConstants.PROFILE_EMAIL, email);
        editor.putString(AppConstants.PROFILE_PHONE, phone);

        editor.apply();

        txtResult.setText(
                "Saved profile:\n" +
                        "Name: " + name + "\n" +
                        "Age: " + age + "\n" +
                        "Email: " + email + "\n" +
                        "Phone: " + phone
        );
    }

    private void loadProfile() {
        String name = localStorage.getString(AppConstants.PROFILE_NAME, "");
        String age = localStorage.getString(AppConstants.PROFILE_AGE, "");
        String email = localStorage.getString(AppConstants.PROFILE_EMAIL, "");
        String phone = localStorage.getString(AppConstants.PROFILE_PHONE, "");

        edtName.setText(name);
        edtAge.setText(age);
        edtEmail.setText(email);
        edtPhone.setText(phone);

        txtResult.setText(
                "Loaded profile:\n" +
                        "Name: " + name + "\n" +
                        "Age: " + age + "\n" +
                        "Email: " + email + "\n" +
                        "Phone: " + phone
        );
    }

    private void clearProfile() {
        SharedPreferences.Editor editor = localStorage.edit();

        editor.remove(AppConstants.PROFILE_NAME);
        editor.remove(AppConstants.PROFILE_AGE);
        editor.remove(AppConstants.PROFILE_EMAIL);
        editor.remove(AppConstants.PROFILE_PHONE);

        editor.apply();

        edtName.setText("");
        edtAge.setText("");
        edtEmail.setText("");
        edtPhone.setText("");

        txtResult.setText("Profile cleared");
    }
}