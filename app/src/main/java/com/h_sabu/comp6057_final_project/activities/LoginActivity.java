package com.h_sabu.comp6057_final_project.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.h_sabu.comp6057_final_project.R;
import com.h_sabu.comp6057_final_project.models.Employee;
//import com.h_sabu.comp6057_final_project.models.*;

import io.realm.Realm;
import io.realm.RealmConfiguration;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_login);
        Realm.init(this);
        RealmConfiguration configuration = new RealmConfiguration.Builder()
                .name("Myrealm.realm")
                .allowWritesOnUiThread(true)
                .allowQueriesOnUiThread(true)
                .schemaVersion(2)
                .deleteRealmIfMigrationNeeded()
                .build();
        Realm.setDefaultConfiguration(configuration);

        // Preload a default employee if none exists
        try (Realm realm = Realm.getDefaultInstance()) {
            long count = realm.where(Employee.class).count();
            if (count == 0L) {
                realm.executeTransaction(r -> {
                    Employee e = r.createObject(Employee.class, "emp_admin");
                    // Prefer setters; fall back to public fields if needed
                    try {
                        e.getClass().getMethod("setUsername", String.class).invoke(e, "admin");
                        e.getClass().getMethod("setPassword", String.class).invoke(e, "1234");
                    } catch (Exception ex) {
                        try {
                            e.getClass().getField("username").set(e, "admin");
                            e.getClass().getField("password").set(e, "1234");
                        } catch (Exception reflectionError) {
                            throw new RuntimeException("Employee model must have setters or public fields.", reflectionError);
                        }
                    }
                });
            }
        }

        final EditText etUser = findViewById(R.id.etUsername);
        final EditText etPass = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {
            String u = etUser.getText().toString();
            String p = etPass.getText().toString();
            try (Realm realm = Realm.getDefaultInstance()) {
                Employee employee = realm.where(Employee.class)
                        .equalTo("username", u)
                        .equalTo("password", p)
                        .findFirst();
                if (employee != null) {
                    startActivity(new Intent(LoginActivity.this, HomeActivity.class));
                    finish();
                } else {
                    Toast.makeText(LoginActivity.this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
