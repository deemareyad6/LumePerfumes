package com.example.lumeperfumes;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import android.content.Intent;
// Connects perfume data to the RecyclerView.
public class PerfumeAdapter extends RecyclerView.Adapter<PerfumeAdapter.PerfumeViewHolder> {
    private List<Perfume>perfumeList;
    private boolean isGrid = false;
    // Initializes the perfume adapter.
    public PerfumeAdapter(List<Perfume>perfumeList){
        this.perfumeList=perfumeList;
    }

    // Updates the perfume list when the database changes.
    public void setPerfumes(List<Perfume> perfumes){
        this.perfumeList= perfumes;
        notifyDataSetChanged();
    }
    // Switches between list and grid display modes.
   public void setGrid(boolean grid){
        isGrid = grid;
        notifyDataSetChanged();
   }
   @Override
   public int getItemViewType(int position){
        if (isGrid){
            return 1;
        }else {
            return 0;
        }
   }
    @NonNull
    @Override
    // Creates the appropriate item layout.
    public PerfumeViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType){
        int layoutId;
        if (viewType==1){
            layoutId= R.layout.item_perfume_grid;
        }else {
            layoutId= R.layout.item_perfume;
        }
        View view=LayoutInflater.from(parent.getContext()).inflate(layoutId, parent, false);
        return new PerfumeViewHolder(view);
    }
    @Override
    // Binds perfume data to the item views.
    public void onBindViewHolder(
            @NonNull PerfumeViewHolder holder, int position){
        Perfume perfume =perfumeList.get(position);
        holder.tvPerfumeName.setText(perfume.getName());
        holder.tvPerfumeCategory.setText(perfume.getCategory());
        holder.tvPerfumePrice.setText("$"+perfume.getPrice());
        holder.imgPerfume.setImageResource(perfume.getImageResId());
        // Opens the details activity and passes the selected perfume data.
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(
                    v.getContext(),DetailsActivity.class);
            intent.putExtra("id",perfume.getId());
            intent.putExtra("name",perfume.getName());
            intent.putExtra("price", perfume.getPrice());
            intent.putExtra("category",perfume.getCategory());
            intent.putExtra("description",perfume.getDescription());
            intent.putExtra("image",perfume.getImageResId());
            v.getContext().startActivity(intent);
        });
    }
    @Override
    // Returns the total number of perfumes.
    public int getItemCount(){
        return perfumeList.size();
    }

    public static class PerfumeViewHolder extends RecyclerView.ViewHolder
    {
        ImageView imgPerfume;
        TextView tvPerfumeName;
        TextView tvPerfumeCategory;
        TextView tvPerfumePrice;
        public PerfumeViewHolder(View itemView){
            super(itemView);
            imgPerfume=itemView.findViewById(R.id.imgPerfume);
            tvPerfumeName=itemView.findViewById(R.id.tvPerfumeName);
            tvPerfumeCategory=itemView.findViewById(R.id.tvPerfumeCategory);
            tvPerfumePrice=itemView.findViewById(R.id.tvPerfumePrice);
    }


    }
}
