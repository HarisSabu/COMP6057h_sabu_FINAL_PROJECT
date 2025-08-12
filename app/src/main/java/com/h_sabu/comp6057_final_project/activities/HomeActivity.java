package com.h_sabu.comp6057_final_project.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.h_sabu.comp6057_final_project.adapters.SessionAdapter;
import com.h_sabu.comp6057_final_project.R;

//import com.h_sabu.comp6057_final_project.adapters.*;

public class HomeActivity extends AppCompatActivity {

    private RecyclerView rv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        rv = findViewById(R.id.rvSessions);
        rv.setLayoutManager(new LinearLayoutManager(this));

        Button btnAdd = findViewById(R.id.btnAddParticipant);
        btnAdd.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, AddParticipantActivity.class))
        );

        // Load sessions into RecyclerView (adapter will query Realm)
        SessionAdapter adapter = new SessionAdapter(this);
        rv.setAdapter(adapter);
    }
}
