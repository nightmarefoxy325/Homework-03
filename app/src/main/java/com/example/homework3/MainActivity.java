//=======================================================================
//Author: Tyler Markavich
//Date: 11-27-2026
//DESC: Databases and SQL
//=======================================================================

package com.example.homework3;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    Button btn_Main_Register;
    Button btn_Main_Find;
    Button btn_Main_Update;

    Button btn_Main_AddMajor;
    ListView LV_Main_Students;
    Button btn_Update;
    DataBaseHolder db;
    EditText get_Username;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btn_Main_Register = (Button) findViewById(R.id.btn_Main_Register);
        db = new DataBaseHolder(this);
        LV_Main_Students = (ListView) findViewById(R.id.LV_Main_StudentList);
        btn_Main_Find = (Button) findViewById(R.id.btn_Main_Search);
        btn_Main_AddMajor = (Button) findViewById(R.id.btn_Main_AddMajor);
        btn_Update = (Button) findViewById(R.id.btn_Main_Update);
        get_Username = (EditText) findViewById(R.id.et_Main_Username);
        DisplayUsers();
        setListeners();


    }
    protected void onResume()
    {
        super.onResume();
        DisplayUsers();
    }
    private void setListeners()
    {
        btn_Main_Register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                Intent intent = new Intent(MainActivity.this, Register.class);
                startActivity(intent);
            }
        });
        LV_Main_Students.setOnItemClickListener((parent, view, position, id) ->
        {
            StudentInformation student = (StudentInformation) parent.getItemAtPosition(position);
            Intent intent = new Intent(MainActivity.this, ViewStudentInfo.class);
            intent.putExtra("username", student.getUsername());
            startActivity(intent);
        });
        LV_Main_Students.setOnItemLongClickListener((parent, view, position, id) ->
        {
            StudentInformation student = (StudentInformation) parent.getItemAtPosition(position);
            db.DeleteUser(student.getUsername());
            DisplayUsers();
            return true;
        });
        btn_Main_Find.setOnClickListener(v ->
        {
            Intent intent = new Intent(MainActivity.this, LocateStudent.class);
            startActivity(intent);
        });
        btn_Main_AddMajor.setOnClickListener(v ->
        {
            Intent intent = new Intent(MainActivity.this, AddMajor.class);
            startActivity(intent);
        });
        btn_Update.setOnClickListener(v ->
        {
            if (get_Username.getText().toString().isEmpty())
            {
                Log.d("Error", "Username is empty");
            }
            else if (db.StudentExists(get_Username.getText().toString()) && get_Username.getText().toString() != null)
            {
                Intent intent = new Intent(MainActivity.this, UpdateUserData.class);
                intent.putExtra("username", get_Username.getText().toString());
                startActivity(intent);
            }
        });
    }
    private void DisplayUsers()
    {
        ArrayList<StudentInformation> students = db.getStudents();
        StudentAdapter adapter = new StudentAdapter(this, students);
        LV_Main_Students.setAdapter(adapter);
        Log.d("DB_TEST", "Students count: " + students.size());
    }
}