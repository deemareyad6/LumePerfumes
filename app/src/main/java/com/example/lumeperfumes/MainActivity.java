package com.example.lumeperfumes;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import  java.util.ArrayList;
import  java.util.List;

import  android.widget.Button;
import  android.content.Intent;
import androidx.recyclerview.widget.GridLayoutManager;
import android.content.SharedPreferences;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.Observer;

// Displays the perfume collection on the main screen.
public class MainActivity extends AppCompatActivity {
private RecyclerView rvPerfumes;
private List<Perfume> perfumeList;
private PerfumeAdapter perfumeAdapter;
private Button btnList;
private Button btnGrid;
private Button btnAddPerfume;
private SharedPreferences preferences;
private PerfumeViewModel mPerfumeViewModel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        rvPerfumes=findViewById(R.id.rvPerfumes);
        // Loads the saved display preferences.
        preferences= getSharedPreferences("LumeSettings", MODE_PRIVATE);
// Initializes the perfume list and RecyclerView adapter.
        perfumeList=new ArrayList<>();

        rvPerfumes.setLayoutManager(new LinearLayoutManager(this));
        perfumeAdapter = new PerfumeAdapter(perfumeList);
        rvPerfumes.setAdapter(perfumeAdapter);
        // Initializes the ViewModel to access perfume data.
        mPerfumeViewModel =
                new ViewModelProvider(this).get(PerfumeViewModel.class);
        // Observes database changes and updates the RecyclerView.
        mPerfumeViewModel.getAllPerfumes().observe(this,
                new Observer<List<Perfume>>(){
            @Override
                    public void onChanged(List<Perfume> perfumes){
                perfumeAdapter.setPerfumes(perfumes);
            }
                });
        // Restores the previously selected display mode.
        boolean savedGrid = preferences.getBoolean("isGrid",false);
        if (savedGrid){
            rvPerfumes.setLayoutManager(
                    new GridLayoutManager(this,2));
            perfumeAdapter.setGrid(true);
        }

        btnList=findViewById(R.id.btnList);

        btnGrid=findViewById(R.id.btnGrid);
        // Switches to grid mode and saves the preference.
        btnGrid.setOnClickListener(v -> {
            rvPerfumes.setLayoutManager(
                    new GridLayoutManager(this, 2));
            perfumeAdapter.setGrid(true);
            preferences.edit().putBoolean("isGrid",true).apply();
        });
// Switches to list mode and saves the preference.
     btnList.setOnClickListener(v -> {
         rvPerfumes.setLayoutManager(
                 new LinearLayoutManager(this));
         perfumeAdapter.setGrid(false);
         preferences.edit().putBoolean("isGrid",false).apply();
     });

     btnAddPerfume= findViewById(R.id.btnAddPerfume);
        // Opens the activity for adding a new perfume.
     btnAddPerfume.setOnClickListener(v -> {
         Intent intent=new Intent(
                 MainActivity.this,
                 AddEditPerfumeActivity.class
         );
         startActivity(intent);
     });

    }
    // Original static perfume list, no longer used after Room integration.
    private void loadPerfumes(){
        perfumeList = new ArrayList<>();
        perfumeList.add(new Perfume(
                "Vanilla Bloom", 45.00, "Floral",
                "A soft and sweet vanilla fragrance",R.drawable.vanilla_bloom));
        perfumeList.add(new Perfume(
                "Amber Night", 60.00, "Oriental",
                "A warm and elegant amber fragrance",R.drawable.amber_night));
        perfumeList.add(new Perfume(
                "Rose Essence", 50.00, "Floral",
                "A delicate and romantic rose fragrance",R.drawable.rose_essence));
        perfumeList.add(new Perfume(
                "Whit Musk", 40.00, "Musk",
                "A clean and gentle musk fragrance",R.drawable.whit_musk));
        perfumeList.add(new Perfume(
                "Royal Oud", 85.00, "Woody",
                "A rich and luxurios and fragrance",R.drawable.royal_oud));
        perfumeList.add(new Perfume(
                "Citrus Glow", 35.00, "Citrus",
                "A fresh and energetic citrus fragrance",R.drawable.citrus_glow));

    }


    }
