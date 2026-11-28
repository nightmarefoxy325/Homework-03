package com.example.homework3;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class UpdateUserData extends AppCompatActivity {
    DataBaseHolder db;
    Button btn_Upd_Update;
    Button btn_Upd_Return;
    EditText ED_Upd_Fname;
    EditText ED_Upd_Lname;
    EditText ED_Upd_Email;
    EditText ED_Upd_GPA;
    EditText ED_Upd_Age;
    MajorInformation major;
    StudentInformation student;
    String username;
    Spinner MajorData;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update_user_data);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        btn_Upd_Update = (Button) findViewById(R.id.btn_Upd_Update);
        btn_Upd_Return = (Button) findViewById(R.id.button);
        ED_Upd_Fname = (EditText) findViewById(R.id.ED_Upd_Fname);
        ED_Upd_Lname = (EditText) findViewById(R.id.ED_Upd_Lname);
        ED_Upd_Email = (EditText) findViewById(R.id.ED_Upd_Email);
        ED_Upd_GPA = (EditText) findViewById(R.id.ED_Upd_GPA);
        ED_Upd_Age = (EditText) findViewById(R.id.ED_Upd_Age);
        MajorData = (Spinner) findViewById(R.id.spinner);


        db = new DataBaseHolder(this);
        Intent intent = getIntent();
        student = (StudentInformation) intent.getSerializableExtra("student");
        major = (MajorInformation) intent.getSerializableExtra("major");
        username = intent.getStringExtra("username");
        String firstName = db.getStudentFName(username);
        String lastName = db.getStudentLName(username);
        String email = db.getStudentEmail(username);
        int age = db.getStudentAge(username);
        Double GPA = db.getStudentGPA(username);
        ED_Upd_Fname.setHint(firstName);
        ED_Upd_Lname.setHint(lastName);
        ED_Upd_Email.setHint(email);
        ED_Upd_Age.setHint(String.valueOf(age));
        ED_Upd_GPA.setHint(String.valueOf(GPA));
        String majorName = db.getStudentMajorName(username);
        String majorID = db.getStudentMajorID(username);
        String majorPrefix = db.getStudentMajorPrefix(username);
        DataBaseHolder db = new DataBaseHolder(this);
        ArrayList<MajorInformation> majors = db.getMajors();
        ArrayAdapter<MajorInformation> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, majors);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        MajorData.setAdapter(adapter);
        String currentMajorID = db.getStudentMajorID(username);
        if (currentMajorID != null) {
            for (int i = 0; i < majors.size(); i++) {
                if (currentMajorID.equals(majors.get(i).getID())) {
                    MajorData.setSelection(i);
                    break;
                }
            }
        }
        setListeners();
    }

    private void setListeners() {
        btn_Upd_Update.setOnClickListener(new View.OnClickListener()
        {           //User updated information
            @Override
            public void onClick(View v) {
                String firstName = ED_Upd_Fname.getText().toString().trim();
                if (firstName.isEmpty()) firstName = ED_Upd_Fname.getHint().toString();

                String lastName = ED_Upd_Lname.getText().toString().trim();
                if (lastName.isEmpty()) lastName = ED_Upd_Lname.getHint().toString();

                String email = ED_Upd_Email.getText().toString().trim();
                if (email.isEmpty()) email = ED_Upd_Email.getHint().toString();

                String ageStr = ED_Upd_Age.getText().toString().trim();
                if (ageStr.isEmpty()) ageStr = ED_Upd_Age.getHint().toString();

                String GPAStr = ED_Upd_GPA.getText().toString().trim();
                if (GPAStr.isEmpty()) GPAStr = ED_Upd_GPA.getHint().toString();

                MajorInformation selectedMajor = (MajorInformation) MajorData.getSelectedItem();
                if (selectedMajor == null) {
                    Log.d("Error", "MAJOR NOT SELECTED");
                    return;
                }
                for (int i=0;i<ageStr.length();i++)
                {
                    if (!Character.isDigit(ageStr.charAt(i)))
                    {
                        ageStr = ageStr.substring(0, i);
                        break;
                    }
                }
                int age;
                double GPA;
                try
                {
                    age = Integer.parseInt(ageStr);
                    GPA = Double.parseDouble(GPAStr);
                } catch (NumberFormatException e)
                {
                    return;
                }
                major = new MajorInformation(selectedMajor.getMajorName(), selectedMajor.getID(), selectedMajor.getPrefix());
                student = new StudentInformation(firstName, lastName, username, email, age, GPA, major);

                db.UpdateUser(student, major);
                finish();
                Intent intent = new Intent(UpdateUserData.this, MainActivity.class);
                startActivity(intent);
            }
        });
        btn_Upd_Return.setOnClickListener(new View.OnClickListener() {           //User backed out of updating
            @Override
            public void onClick(View v) {
                finish();
                Intent intent = new Intent(UpdateUserData.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }

}