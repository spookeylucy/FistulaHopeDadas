package com.example.fistulahope;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Dashboard extends AppCompatActivity {
    Button doctor,donate,support,register,info;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);

        donate=(Button)findViewById(R.id.button);
        doctor=(Button)findViewById(R.id.button2);
        support=(Button)findViewById(R.id.button3);
        register=(Button)findViewById(R.id.button4);
        info=(Button)findViewById(R.id.info);

        info.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent info=new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.unfpa.org/obstetric-fistula"));
                startActivity(info);
            }
        });

        doctor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Dashboard.this,Doctors.class);
                startActivity(i);
            }
        });
        donate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent K=new  Intent(Intent.ACTION_VIEW, Uri.parse("https://www.googleadservices.com/pagead/aclk?sa=L&ai=DChcSEwiL_8XGorCMAxXJLgYAHW94A44YABAAGgJ3cw&ae=2&aspm=1&co=1&ase=5&gclid=Cj0KCQjwtJ6_BhDWARIsAGanmKecawziiDnW3N7vbULLAa8MNtkPIPLVRnrlvukRGVFc2FIHncHtSjEaAorQEALw_wcB&ohost=www.google.com&cid=CAESVuD28JFK9yEo1bIQXA7cbjbIFV4EIjLprXTPaFFmY8RwHsyHatAid6WEfNuv-4ls9m9kE_oZGZGFWs-fweCw367A-hpOXm00D-bcCeYrkfIecaBpuL3G&sig=AOD64_2SsUxTdLdYAVPG1JtS49cE5fH6fw&q&adurl&ved=2ahUKEwjKxL_GorCMAxWAQ_EDHfFuNs8Q0Qx6BAgWEAE"));
                startActivity(K);
            }
        });
        support.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent s=new Intent(Intent.ACTION_VIEW, Uri.parse("https://t.me/your-telegram-group"));
                startActivity(s);
            }
        });
        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent register=new Intent(Dashboard.this, Register.class);
                startActivity(register);
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}