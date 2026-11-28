package com.techshastriedu.mhtcet2019;

import android.content.Context;
import android.os.AsyncTask;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.DatabaseConfiguration;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

@Database(entities = {Table_Branch.class, Table_Category_List.class, Table_CategoryLevel.class,
        Table_Colleges.class, Table_CollegeStatus.class, Table_CutOffMarks.class,
        Table_University.class}, version = 1,exportSchema = true)
public abstract class DATABASE_MHTCET extends RoomDatabase {

    public static final String DBNAME = "mhtcetdb.db";

    private static DATABASE_MHTCET instance;

    public abstract Dao_Branch daoBranch();

    public abstract Dao_CategoryLevel daoCategoryLevel();

    public abstract Dao_CategoryList daoCategoryList();

    public abstract Dao_Colleges daoColleges();

    public abstract Dao_CollegeStatus daoCollegeStatus();

    public abstract Dao_CutOff dao_cutOff();

    public abstract Dao_University daoUniversity();

    public static synchronized DATABASE_MHTCET getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(), DATABASE_MHTCET.class, "mhtcetdb.db")
                    .fallbackToDestructiveMigration()
                  //  .addCallback(roomCallback)
                    .build();
        }
        return instance;
    }


    @Override
    public void init(@NonNull DatabaseConfiguration configuration) {
        configuration.context.deleteDatabase(DBNAME);
        importExistingDatabase(configuration.context,true);
        super.init(configuration);
    }



    private void importExistingDatabase(Context context, boolean throw_exception) {
        File dbpath = context.getDatabasePath(DBNAME);
        int buffer_size = 32768;
        if (dbpath.exists()) {
            return; // Database already exists
        }
        File dirs = new File(dbpath.getParent());
        dirs.mkdirs();
        int stage = 0;
        byte[] buffer = new byte[buffer_size];
        long total_bytes_read = 0;
        long total_bytes_written = 0;
        int bytes_read = 0;
        try {
            InputStream assetdb = context.getAssets().open(DBNAME);
            stage++;
            dbpath.createNewFile();
            stage++;
            OutputStream realdb = new FileOutputStream(dbpath);
            stage++;
            while ((bytes_read = assetdb.read(buffer)) > 0) {
                total_bytes_read = total_bytes_read + bytes_read;
                realdb.write(buffer, 0, bytes_read);
                total_bytes_written = total_bytes_written + bytes_read;
            }
            stage++;
            realdb.flush();
            stage++;
            assetdb.close();
            stage++;
            realdb.close();
            stage++;
        } catch (IOException e) {
            String failed_at = "";
            switch (stage) {
                case 0:
                    failed_at = "Opening Asset " + DBNAME;
                    break;
                case 1:
                    failed_at = "Creating Output Database " + dbpath.getAbsolutePath();
                    break;
                case 2:
                    failed_at = "Genreating Database OutputStream " + dbpath.getAbsolutePath();
                    break;
                case 3:
                    failed_at = "Copying Data from Asset Database to Output Database. " +
                            " Bytes read=" + String.valueOf(total_bytes_read) +
                            " Bytes written=" + String.valueOf(total_bytes_written);
                    break;
                case 4:
                    failed_at = "Flushing Written Data (" +
                            String.valueOf(total_bytes_written) +
                            " bytes written)";
                    break;
                case 5:
                    failed_at = "Closing Asset Database File.";
                    break;
                case 6:
                    failed_at = "Closing Created Database File.";
            }
            String msg = "An error was encountered copying the Database " +
                    "from the asset file to New Database. " +
                    "The error was encountered whilst :-\n\t" + failed_at;
            Log.e("IMPORTDATABASE", msg);
            e.printStackTrace();
            if (throw_exception) {
                throw new RuntimeException(msg);
            }
        }
    }




    private static RoomDatabase.Callback roomCallback = new RoomDatabase.Callback() {

        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);
            new PopulateDataAsyncTask(instance).execute();
        }

        @Override
        public void onOpen(@NonNull SupportSQLiteDatabase db) {
            super.onOpen(db);
        }
    };



    private static class PopulateDataAsyncTask extends AsyncTask<Void, Void, Void> {

        Dao_Branch daoBranch;
        Dao_CategoryLevel daoCategoryLevel;
        Dao_CategoryList daoCategoryList;
        Dao_Colleges daoColleges;
        Dao_CollegeStatus daoCollegeStatus;
        Dao_CutOff dao_cutOff;
        Dao_University daoUniversity;

        private PopulateDataAsyncTask(DATABASE_MHTCET db) {

            daoBranch = db.daoBranch();
            daoCategoryLevel = db.daoCategoryLevel();
            daoCategoryList = db.daoCategoryList();
            daoColleges = db.daoColleges();
            daoCollegeStatus = db.daoCollegeStatus();
            dao_cutOff = db.dao_cutOff();
            daoUniversity = db.daoUniversity();
        }


        @Override
        protected Void doInBackground(Void... voids) {
/*
            daoBranch.insert(new Table_Branch("Mechanical",100020));
            daoCategoryLevel.insert(new Table_CategoryLevel("State Level"));
            daoCategoryList.insert(new Table_Category_List("OPEN"));
            daoColleges.insert(new Table_Colleges("College",1002));
            daoCollegeStatus.insert(new Table_CollegeStatus("Auto"));
            dao_cutOff.insert(new Table_CutOffMarks(1,1,1,1,
                    1,1,1.000000222,2));
            daoUniversity.insert(new Table_University("University"));

*/
            return null;
        }
    }


}


