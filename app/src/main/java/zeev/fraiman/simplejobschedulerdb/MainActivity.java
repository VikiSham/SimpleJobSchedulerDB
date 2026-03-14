package zeev.fraiman.simplejobschedulerdb;

import androidx.appcompat.app.AppCompatActivity;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    Button bStart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bStart= (Button) findViewById(R.id.bStart);
        bStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                JobScheduler jobScheduler = (JobScheduler) getSystemService(JOB_SCHEDULER_SERVICE);
                ComponentName componentName=new ComponentName(MainActivity.this,JBService.class);
                JobInfo.Builder builder = new JobInfo.Builder(1, componentName);
                builder.setPeriodic(15 * 60 * 1000);
                builder.setRequiresDeviceIdle(false);
                //builder.setRequiredNetworkType(JobInfo.NETWORK_TYPE_ANY);
                jobScheduler.schedule(builder.build());
                Toast.makeText(MainActivity.this, "Start service", Toast.LENGTH_SHORT).show();
                startService(new Intent(MainActivity.this,JBService.class));

            }
        });
    }
}