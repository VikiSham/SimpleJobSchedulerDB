package zeev.fraiman.simplejobschedulerdb;

import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.media.MediaPlayer;
import android.os.IBinder;
import android.widget.Toast;

public class JBService extends JobService {

    @Override
    public boolean onStartJob(JobParameters params) {
        Toast.makeText(this, "Start", Toast.LENGTH_SHORT).show();

        insertData();

        return true;
    }

    @Override
    public boolean onStopJob(JobParameters params) {
        return true;
    }

    private void insertData() {
        HelperDB helperDB = new HelperDB(getApplicationContext());
        SQLiteDatabase db = helperDB.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("pointX", "" + (-100+(int)(201*Math.random())));
        contentValues.put("pointY", "" + (-100+(int)(201*Math.random())));
        db.insert("My_Points", null, contentValues);
        db.close();
        Toast.makeText(getApplicationContext(), "Insert data in DB", Toast.LENGTH_SHORT).show();
        MediaPlayer mp=MediaPlayer.create(getApplicationContext(),R.raw.gong);
        mp.start();
        return;
    }


}