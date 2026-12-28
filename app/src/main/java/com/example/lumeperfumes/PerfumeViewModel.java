package com.example.lumeperfumes;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import java.util.List;
// Provides perfume data to the user interface.
public class PerfumeViewModel extends AndroidViewModel {

    private PerfumeRepository mRepository;
    private LiveData<List<Perfume>> mAllPerfumes;
    // Initializes the repository and LiveData.
    public PerfumeViewModel(Application application){
        super(application);
        mRepository= new PerfumeRepository(application);
        mAllPerfumes= mRepository.getAllPerfumes();
    }
    // Returns the observable list of perfumes.
    LiveData<List<Perfume>>getAllPerfumes(){
        return mAllPerfumes;
    }
    // Requests the repository to insert a perfume.
    public void insert(Perfume perfume){
        mRepository.insert(perfume);
    }
    // Requests the repository to delete a perfume.
    public void delete(Perfume perfume){
        mRepository.delete(perfume);
    }
    // Requests the repository to update a perfume.
    public void update(Perfume perfume){
        mRepository.update(perfume);
    }
}
