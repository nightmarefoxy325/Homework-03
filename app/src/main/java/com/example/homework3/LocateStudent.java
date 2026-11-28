package com.example.homework3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class LocateStudent extends AppCompatActivity {

    Button btn_LCT_Return;
    ListView LV_LCT_FindStudents;
    EditText et_LCT_Fname;
    EditText et_LCT_Username;
    Button btn_LCT_Locate;
    EditText et_LCT_Major;
    EditText et_LCT_Min;
    EditText et_LCT_Max;
    TextView TV_LCT_ERROR;
    StudentAdapter adapter;
    StudentInformation student;
    DataBaseHolder db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_locate_student);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btn_LCT_Return = (Button) findViewById(R.id.btn_LCT_Return);
        LV_LCT_FindStudents = (ListView) findViewById(R.id.LV_LCT_FindStudents);
        et_LCT_Fname = (EditText) findViewById(R.id.et_LCT_Fname);
        et_LCT_Username = (EditText) findViewById(R.id.et_LCT_Username);
        et_LCT_Major = (EditText) findViewById(R.id.et_LCT_Major);
        et_LCT_Min = (EditText) findViewById(R.id.et_LCT_MinGPA);
        et_LCT_Max = (EditText) findViewById(R.id.et_LCT_Max);
        TV_LCT_ERROR = (TextView) findViewById(R.id.TV_LCT_ERROR);
        btn_LCT_Locate = (Button) findViewById(R.id.btn_LCT_Locate);
        adapter = new StudentAdapter(this, new ArrayList<>());
        db = new DataBaseHolder(this);
        SetOnClickListeners();
    }
    private void SetOnClickListeners()
    {
        btn_LCT_Return.setOnClickListener(v ->
        {
            finish();
        });
        btn_LCT_Locate.setOnClickListener(v ->
        {
            String fname = et_LCT_Fname.getText().toString();
            String username = et_LCT_Username.getText().toString();
            String major = et_LCT_Major.getText().toString();
            String min = et_LCT_Min.getText().toString();
            String max = et_LCT_Max.getText().toString();
            ArrayList<StudentInformation> students;
            students = db.getStudentsInformation(fname, username, major, min, max);
            if (fname.isEmpty() && username.isEmpty() && major.isEmpty() && min.isEmpty() && max.isEmpty())
            {
                TV_LCT_ERROR.setVisibility(View.VISIBLE);
                LV_LCT_FindStudents.setAdapter(null);
            }
            else if (min.isEmpty() != max.isEmpty())
            {
                TV_LCT_ERROR.setVisibility(View.VISIBLE);
                LV_LCT_FindStudents.setAdapter(null);
            }
            else if (students.isEmpty())
            {
                TV_LCT_ERROR.setVisibility(View.VISIBLE);
                LV_LCT_FindStudents.setAdapter(null);
            }
            else
            {
                TV_LCT_ERROR.setVisibility(View.INVISIBLE);
                adapter = new StudentAdapter(this, students);
                LV_LCT_FindStudents.setAdapter(adapter);
            }
        });
        LV_LCT_FindStudents.setOnItemClickListener((parent, view, position, id) ->
        {
            StudentInformation student = (StudentInformation) parent.getItemAtPosition(position);
            Intent intent = new Intent(LocateStudent.this, UpdateUserData.class);
            intent.putExtra("username", student.getUsername());
            startActivity(intent);
        });
        LV_LCT_FindStudents.setOnItemLongClickListener((parent, view, position, id) ->
        {
            StudentInformation student = (StudentInformation) parent.getItemAtPosition(position);
            db.DeleteUser(student.getUsername());
            adapter.notifyDataSetChanged();
            return true;
        });
    }
}