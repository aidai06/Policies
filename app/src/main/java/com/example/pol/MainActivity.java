package com.example.pol;

import android.content.Context;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        findViewById(R.id.btn_export).setOnClickListener(v -> {
            List<String> demoData = new ArrayList<>();
            demoData.add("Policy_01,Electronics,China,Apple");
            demoData.add("Policy_02,Clothing,Turkey,Zara");

            exportToCSV(demoData);
        });
    }

    public void exportToCSV(List<String> policies) {
        StringBuilder csvContent = new StringBuilder();
        csvContent.append("Policy Name,Category,Country,Brand\n");

        for (String policy : policies) {
            csvContent.append(policy).append("\n");
        }

        try {
            FileOutputStream out = openFileOutput("policies.csv", Context.MODE_PRIVATE);
            out.write(csvContent.toString().getBytes());
            out.close();
            Toast.makeText(this, "Файл policies.csv сохранен!", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Ошибка экспорта", Toast.LENGTH_SHORT).show();
        }
    }
}