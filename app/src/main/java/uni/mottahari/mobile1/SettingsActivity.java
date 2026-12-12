package uni.mottahari.mobile1;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.os.Handler;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import uni.mottahari.mobile1.databinding.ActivitySettingsBinding;

public class SettingsActivity extends AppCompatActivity {

    private ActivitySettingsBinding vb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        vb = ActivitySettingsBinding.inflate(getLayoutInflater());
        setContentView(vb.getRoot());

//        Intent itt = getIntent();
//
//        String email = itt.getStringExtra("email");
//        String name = itt.getStringExtra("name");

        /// /////////
        vb.lytContent.setVisibility(INVISIBLE);
        vb.pgbLoading.setVisibility(VISIBLE);

        Handler han = new Handler();
        han.postDelayed(() -> {
            //
            Bundle bundle = getIntent().getExtras();
            String email = "";
            String name = "";
            if (bundle != null) {
                email = bundle.getString("email");
                name = bundle.getString("name");
            } else {
                email = "ERROR";
            }

//            if (email.isEmpty()) {
//                Toast.makeText(SettingsActivity.this, "ERROR", Toast.LENGTH_SHORT).show();
//                finish();
//            }

            vb.txtEmail.setText(email);
            vb.txtName.setText(name);

//            vb.lytContent.setVisibility(VISIBLE);
            vb.pgbLoading.animate().scaleX(1.2f).scaleY(1.2f).withEndAction(() -> {
                vb.pgbLoading.animate().scaleX(1f).scaleY(1f).withEndAction(() -> {
                    vb.pgbLoading.animate().alpha(0).setDuration(1000)
                            .withEndAction(() -> {
                                vb.lytContent.setVisibility(VISIBLE);
                            });
                });
            });

            vb.imgLogo.setOnClickListener(view -> {
                vb.imgLogo.animate().rotationBy(360);
                vb.imgLogo.animate().rotationBy(360);
            });



//            vb.pgbLoading.setAlpha(0);
//            vb.pgbLoading.setVisibility(INVISIBLE);
        }, 2000);


        /// //



        EdgeToEdge.enable(this);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}