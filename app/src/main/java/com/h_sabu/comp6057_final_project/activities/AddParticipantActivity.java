package com.h_sabu.comp6057_final_project.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.h_sabu.comp6057_final_project.R;
import com.h_sabu.comp6057_final_project.models.Participant;

//import com.h_sabu.comp6057_final_project.models.*;

import java.util.UUID;

import io.realm.Realm;

public class AddParticipantActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_participant);

        final EditText etFirst = findViewById(R.id.etFirstName);
        final EditText etLast = findViewById(R.id.etLastName);
        final EditText etPhone = findViewById(R.id.etPhone);
        final EditText etMembership = findViewById(R.id.etMembership);
        final EditText etSession = findViewById(R.id.etSessionId);
        Button btnSave = findViewById(R.id.btnSaveParticipant);

        btnSave.setOnClickListener(v -> {
            Participant p = new Participant();
            // If your Realm model uses public fields instead of setters, replace with direct assignments.
            try {
                p.getClass().getMethod("setId", String.class);
                p.setId(UUID.randomUUID().toString());
                p.setFirstName(etFirst.getText().toString());
                p.setLastName(etLast.getText().toString());
                p.setPhoneNumber(etPhone.getText().toString());
                p.setMembershipNumber(etMembership.getText().toString());
                p.setSessionId(etSession.getText().toString());
            } catch (NoSuchMethodException e) {
                // Fallback for models with public fields
                try {
                    p.getClass().getField("id").set(p, UUID.randomUUID().toString());
                    p.getClass().getField("firstName").set(p, etFirst.getText().toString());
                    p.getClass().getField("lastName").set(p, etLast.getText().toString());
                    p.getClass().getField("phoneNumber").set(p, etPhone.getText().toString());
                    p.getClass().getField("membershipNumber").set(p, etMembership.getText().toString());
                    p.getClass().getField("sessionId").set(p, etSession.getText().toString());
                } catch (Exception reflectionError) {
                    throw new RuntimeException("Participant model must have setters or public fields.", reflectionError);
                }
            }

            try (Realm realm = Realm.getDefaultInstance()) {
                realm.executeTransaction(r -> r.insertOrUpdate(p));
            }

            Toast.makeText(AddParticipantActivity.this, "Participant added", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
