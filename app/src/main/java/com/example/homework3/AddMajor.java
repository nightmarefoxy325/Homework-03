package com.example.homework3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddMajor extends AppCompatActivity {

    Button AddMajorName;
    Button MajorReturn;
    EditText MajorName;
    EditText MajorID;
    EditText MajorPrefix;
    DataBaseHolder db;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_major);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        AddMajorName = (Button) findViewById(R.id.btn_Mjr_Add);
        MajorReturn = (Button) findViewById(R.id.btn_Mjr_Return);
        MajorName = (EditText) findViewById(R.id.et_Mjr_Name);
        MajorID = (EditText) findViewById(R.id.et_Mjr_ID);
        MajorPrefix = (EditText) findViewById(R.id.et_Mjr_Prefix);
        db = new DataBaseHolder(this);
        SetOnClickListeners();

    }
    private void SetOnClickListeners()
    {
        AddMajorName.setOnClickListener(v ->
        {

            String name = MajorName.getText().toString();
            String id = MajorID.getText().toString();
            String prefix = MajorPrefix.getText().toString();
            MajorInformation major = new MajorInformation(name, id, prefix);
            if (!db.checkifMajorExists(name))
            {
                db.addMajor(major);
                finish();
            }
    });
        MajorReturn.setOnClickListener(v ->
        {
            finish();
        });
    }
}