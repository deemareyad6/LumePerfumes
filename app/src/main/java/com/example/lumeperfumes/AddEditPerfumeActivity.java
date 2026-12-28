package com.example.lumeperfumes;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.lifecycle.ViewModelProvider;


// Allows the user to add or edit a perfume.
public class AddEditPerfumeActivity extends AppCompatActivity {
    private EditText etPerfumeName;
    private EditText etPerfumePrice;
    private EditText etPerfumeCategory;
    private EditText etPerfumeDescription;
private TextView tvAddEditTitle;
private ImageButton btnAddEditBack;
private Spinner spPerfumeImage;
private Button btnSavePerfume;
private PerfumeViewModel mPerfumeViewModle;

private String[] perfumeImageNames={
        "Vanilla Bloom",
        "Amber Night",
        "Rose Essence",
        "Whit Musk",
        "Royal Oud",
        "Citrus Glow"
};
    // Defines the available perfume images and their names.
private int[] perfumeImages={
        R.drawable.vanilla_bloom,
        R.drawable.amber_night,
        R.drawable.rose_essence,
        R.drawable.whit_musk,
        R.drawable.royal_oud,
        R.drawable.citrus_glow
};
private int perfumeId=-1;
private boolean isEditMode= false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_edit_perfume);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        etPerfumeName=findViewById(R.id.etPerfumeName);
        etPerfumePrice=findViewById(R.id.etPerfumePrice);
        etPerfumeCategory=findViewById(R.id.etPerfumeCategory);
        etPerfumeDescription=findViewById(R.id.etPerfumeDescription);
        tvAddEditTitle=findViewById(R.id.tvAddEditTitle);
        btnAddEditBack=findViewById(R.id.btnAddEditBack);
        spPerfumeImage=findViewById(R.id.spPerfumeImage);
        btnSavePerfume=findViewById(R.id.btnSavePerfume);
        mPerfumeViewModle = new ViewModelProvider(this)
                .get(PerfumeViewModel.class);
        btnAddEditBack.setOnClickListener(v -> {
            finish();
        });
        // Populates the spinner with available perfume images.
        ArrayAdapter<String> imageAdapter =new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                perfumeImageNames
        );
        imageAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );
        spPerfumeImage.setAdapter(imageAdapter);
        // Receives perfume data when editing an existing perfume.
        Intent intent= getIntent();
        // Detects edit mode and fills the input fields.
        if (intent.hasExtra("id")){
            isEditMode=true;
            perfumeId= intent.getIntExtra("id",-1);
            tvAddEditTitle.setText("Edit Perfume");
            etPerfumeName.setText(
                    intent.getStringExtra("name"));
                    etPerfumePrice.setText(
                            String.valueOf(intent.getDoubleExtra("price",0)));
                    etPerfumeCategory.setText(
                            intent.getStringExtra("category"));
                    etPerfumeDescription.setText(
                            intent.getStringExtra("description")
                    );
                    int image=intent.getIntExtra("image",0);
                    for (int i=0; i<perfumeImages.length; i++){
                        if (perfumeImages[i]==image){
                            spPerfumeImage.setSelection(i);
                            break;
                        }
                    }
        }
        // Reads and validates user input before saving.
        btnSavePerfume.setOnClickListener(v -> {
            String name = etPerfumeName.getText().toString().trim();
            String priceText= etPerfumePrice.getText().toString().trim();
            String category=etPerfumeCategory.getText().toString().trim();
            String description= etPerfumeDescription.getText().toString().trim();
            int position=spPerfumeImage.getSelectedItemPosition();
            if (position< 0|| position>= perfumeImages.length){
                Toast.makeText(this,"Please select an image",
                        Toast.LENGTH_SHORT).show();
                return;
            }
            int image =perfumeImages[position];
            // Ensures that all required fields are completed.
            if (name.isEmpty()||priceText.isEmpty()||category.isEmpty()||description.isEmpty()) {
                Toast.makeText(this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT).show();
                return;
            }
            // Validates the perfume price.
            double price;

            try {
                price= Double.parseDouble(priceText);
                if (price <=0|| Double.isNaN(price)
                || Double.isInfinite(price)){
                    Toast.makeText(this,
                           "Please enter a valid price",
                            Toast.LENGTH_SHORT).show();
                    return;
                }
            }catch (NumberFormatException e){
                Toast.makeText(this,"Invalid price",
                        Toast.LENGTH_SHORT).show();
                return;
            }
            // Creates a perfume object from the entered data.
            Perfume perfume = new Perfume(
                    name, price, category, description, image);
            // Updates an existing perfume or inserts a new one.
            if (isEditMode){
                perfume.setId(perfumeId);
                mPerfumeViewModle.update(perfume);
                Toast.makeText(this,
                        "Perfume updated successfully",
                        Toast.LENGTH_SHORT).show();
            }else {
                mPerfumeViewModle.insert(perfume);
                Toast.makeText(this,
                        "Perfume added successfully",
                        Toast.LENGTH_SHORT).show();
            }
            finish();
        });
    }
}