package com.example.homework3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ViewStudentInfo extends AppCompatActivity {

    TextView tv_View_Fname;
    TextView tv_View_LName;
    TextView tv_View_Update;
    TextView tv_View_Email;
    TextView tv_View_Age;
    TextView tv_View_GPA;
    TextView tv_View_MajorName;
    TextView tv_View_Prefix;
    TextView tv_View_ID;
    Button btn_View_Return;
    Button btn_View_Update;
    DataBaseHolder db;
    String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_student_info);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        db=new DataBaseHolder(this);
        tv_View_Fname = (TextView) findViewById(R.id.tv_View_Fname);
        tv_View_LName = (TextView) findViewById(R.id.tv_View_LName);
        tv_View_Update = (TextView) findViewById(R.id.tv_View_Username);
        tv_View_Email = (TextView) findViewById(R.id.tv_View_Email);
        tv_View_Age = (TextView) findViewById(R.id.tv_View_Age);
        tv_View_GPA = (TextView) findViewById(R.id.tv_View_GPA);
        tv_View_MajorName = (TextView) findViewById(R.id.tv_View_MajorName);
        tv_View_Prefix = (TextView) findViewById(R.id.tv_View_Prefix);
        tv_View_ID = (TextView) findViewById(R.id.tv_View_ID);
        btn_View_Return = (Button) findViewById(R.id.btn_View_Return);
        btn_View_Update = (Button) findViewById(R.id.btn_View_Update);
        username = getIntent().getStringExtra("username");
        tv_View_Fname.setText(db.getStudentFName(username));
        tv_View_LName.setText(db.getStudentLName(username));
        tv_View_Update.setText(username);
        tv_View_Email.setText(db.getStudentEmail(username));
        tv_View_Age.setText(String.valueOf(db.getStudentAge(username)));
        tv_View_GPA.setText(String.valueOf(db.getStudentGPA(username)));
        tv_View_MajorName.setText(db.getStudentMajorName(username));
        tv_View_Prefix.setText(db.getStudentMajorPrefix(username));
        tv_View_ID.setText(db.getStudentMajorID(username));
        setListeners();
    }
        private void setListeners()
        {
            btn_View_Return.setOnClickListener(v ->
            {
                finish();
            });
            btn_View_Update.setOnClickListener(v ->
            {
                Intent intent = new Intent(ViewStudentInfo.this, UpdateUserData.class);
                intent.putExtra("username", username);
                startActivity(intent);
            });
    }
}