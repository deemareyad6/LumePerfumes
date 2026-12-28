package com.example.lumeperfumes;
import android.app.Application;
import android.os.AsyncTask;
import androidx.lifecycle.LiveData;
import java.util.List;

// Manages access to perfume data.
public class PerfumeRepository {

    private PerfumeDao mPerfumeDao;
    private LiveData<List<Perfume>> mAllPerfumes;
    // Initializes the DAO and retrieves all perfumes.
    PerfumeRepository(Application application){
        PerfumeRoomDatabase db =
                PerfumeRoomDatabase.getDatabase(application);
        mPerfumeDao =db.perfumeDao();
        mAllPerfumes = mPerfumeDao.getAllPerfumes();
    }
    // Returns all perfumes as LiveData.
    LiveData<List<Perfume>> getAllPerfumes(){
        return mAllPerfumes;
    }
    // Inserts a perfume asynchronously.
    public void insert(Perfume perfume){
        new insertAsyncTask(mPerfumeDao).execute(perfume);
    }
    private static class insertAsyncTask extends
            AsyncTask<Perfume, Void, Void>{
        private  PerfumeDao mAsyncTaskDao;

        insertAsyncTask(PerfumeDao dao){
            mAsyncTaskDao= dao;
        }
        @Override
        protected Void doInBackground(final  Perfume... params){
            mAsyncTaskDao.insert(params[0]);
            return null;
        }
    }
    // Deletes a perfume asynchronously.
    private static class deletePerfumeAsycnTask
    extends AsyncTask<Perfume, Void, Void>{
        private PerfumeDao mAsyncTaskDao;
        deletePerfumeAsycnTask(PerfumeDao dao){
            mAsyncTaskDao= dao;
        }
        @Override
        protected Void doInBackground(final Perfume... params){
            mAsyncTaskDao.delete(params[0]);
            return null;
        }
    }
    // Deletes a perfume asynchronously.
    public void delete(Perfume perfume){
        new deletePerfumeAsycnTask(mPerfumeDao).execute(perfume);
    }
    private static class updatePerfumeAsyncTask
    extends AsyncTask<Perfume, Void, Void>{
        private PerfumeDao mAsyncTaskDao;
        updatePerfumeAsyncTask(PerfumeDao dao){
            mAsyncTaskDao= dao;
        }
        @Override
        protected Void doInBackground(final  Perfume...params){
            mAsyncTaskDao.update(params[0]);
        return null;
        }
    }
    // Updates a perfume asynchronously.

    public void update(Perfume perfume){
            new updatePerfumeAsyncTask(mPerfumeDao).execute(perfume);
        }
    }

