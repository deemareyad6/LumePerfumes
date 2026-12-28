package com.example.lumeperfumes;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import  android.content.Intent;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Button;
import android.widget.ImageButton;
import java.util.Locale;
import android.net.Uri;
import android.content.ActivityNotFoundException;
import android.widget.Toast;
import androidx.lifecycle.ViewModelProvider;

// Displays the details of the selected perfume.
public class DetailsActivity extends AppCompatActivity {
private ImageView imgeDetailsPerfume;
private TextView tvDetailsName;
private TextView tvDetailsCategory;
private TextView tvDetailsPrice;
private TextView tvDetailsDescripition;
    private PerfumeViewModel mPerfumeViewModel;
    private ImageButton btnBack;
    private Button btnExplore;
    private Button btnEdit;
    private Button btnDelete;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        imgeDetailsPerfume=findViewById(R.id.imgDetailsPerfume);
        tvDetailsName=findViewById(R.id.tvDetailsName);
        tvDetailsCategory=findViewById(R.id.tvDetailsCategory);
        tvDetailsPrice=findViewById(R.id.tvDetailsPrice);
        tvDetailsDescripition=findViewById(R.id.tvdetailsDescription);
        btnBack = findViewById(R.id.btnBack);
        btnExplore=findViewById(R.id.btnExplore);
        btnEdit=findViewById(R.id.btnEdit);
        btnDelete=findViewById(R.id.btnDelete);
        mPerfumeViewModel = new ViewModelProvider(this)
                .get(PerfumeViewModel.class);
        // Receives the selected perfume data from the main screen.
        Intent intent=getIntent();
        int id=intent.getIntExtra("id",0);
        String name=intent.getStringExtra("name");
        double price=intent.getDoubleExtra("price", 0.0);
        String category=intent.getStringExtra("category");
        String description=intent.getStringExtra("description");
        int image=intent.getIntExtra("image",0);

// Displays the received perfume data in the user interface.
        tvDetailsName.setText(name);
        tvDetailsCategory.setText(category);
        tvDetailsPrice.setText(String.format(Locale.US,"$%.2f",price));
        tvDetailsDescripition.setText(description);
        imgeDetailsPerfume.setImageResource(image);

// Returns to the previous screen.
        btnBack.setOnClickListener(v -> {
            finish();
        });
        // Uses an implicit intent to search for the perfume online.
        btnExplore.setOnClickListener(v -> {
            String url="https://www.google.com/search?q="
                    +Uri.encode(name + " perfume");
            Intent browserIntent= new Intent(
                    Intent.ACTION_VIEW, Uri.parse(url));
            try {
                startActivity(browserIntent);
            }catch (ActivityNotFoundException e){
                Toast.makeText(this,
                        "No browser available",
                        Toast.LENGTH_SHORT).show();
            }
        });
        // Uses an explicit intent to open the edit screen and pass perfume data.
        btnEdit.setOnClickListener(v -> {
            Intent editIntent =new Intent(
                    DetailsActivity.this,AddEditPerfumeActivity.class
            );
            editIntent.putExtra("id",id);
            editIntent.putExtra("name", name);
            editIntent.putExtra("price", price);
            editIntent.putExtra("category", category);
            editIntent.putExtra("description",description);
            editIntent.putExtra("image", image);
            startActivity(editIntent);
            finish();
        });
        // Deletes the selected perfume through the ViewModel.
        btnDelete.setOnClickListener(v -> {

            Perfume perfume = new Perfume(
                    name, price, category, description, image);
            perfume.setId(id);
            mPerfumeViewModel.delete(perfume);
            Toast.makeText(this,
                    "Perfume deleted",
                    Toast.LENGTH_SHORT).show();

            finish();
        });
    }
}