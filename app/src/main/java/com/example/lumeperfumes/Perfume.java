package com.example.lumeperfumes;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

// Represents a perfume entity in the Room database.
@Entity(tableName = "perfume_table")
public class Perfume {

    // Automatically generates a unique ID for each perfume.
     @PrimaryKey(autoGenerate = true)
    private int id;
    @ColumnInfo(name = "name")
  private String name;
    @ColumnInfo(name = "price")
    private double price;
   @ColumnInfo(name ="category")
    private String category;
   @ColumnInfo(name = "description")
   private String description;
    @ColumnInfo(name = "image")
   private int imageResId;
// Initializes the perfume details.
    public Perfume( String name,double price,String category, String description,int imageResId){
        this.name=name;
        this.price=price;
        this.category=category;
        this.description=description;
        this.imageResId=imageResId;
    }
    // Getter methods used to access perfume data.
    public int getId() {
        return id;
    }
    // Sets the perfume ID when updating or deleting an existing perfume.
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getImageResId() {
        return imageResId;
    }

    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }
}
