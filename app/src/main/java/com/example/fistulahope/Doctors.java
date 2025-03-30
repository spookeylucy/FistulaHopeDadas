package com.example.fistulahope;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Doctors extends AppCompatActivity {
    ListView list_item;
    String doctors[]={"Dr.Lucy",
            "Dr .Barack",
            "Dr Nancy",
            "Dr Charity",
            "Dr Satoshi",
            "Dr Nakamoto"
    };



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_doctors);

        list_item=(ListView)findViewById(R.id.doctor);
        ArrayAdapter<String> adapter=new ArrayAdapter<String>(Doctors.this, android.R.layout.simple_list_item_1,doctors);
        list_item.setAdapter(adapter);


        list_item.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) {
                    Intent r = new Intent(Intent.ACTION_DIAL, Uri.parse("+254708263083"));
                    startActivity(r);
                } else if (position == 1) {
                    Intent k= new Intent(Intent.ACTION_DIAL, Uri.parse("+2547137626331"));
                    startActivity(k);
                }
                else{
                }
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
