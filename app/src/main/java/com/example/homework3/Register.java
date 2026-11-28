package com.example.homework3;

import android.content.Intent;
import android.os.Bundle;
import android.os.Debug;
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

public class Register extends AppCompatActivity {

    EditText et_Reg_FName;
    EditText et_Reg_LName;
    EditText et_Reg_Email;
    EditText et_Reg_Age;
    EditText et_Reg_GPA;
    EditText et_Reg_Username;
    Button btn_Reg_Return;
    Button btn_Reg_Register;
    Spinner MajorObjects;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        et_Reg_FName = (EditText) findViewById(R.id.et_Reg_FName);
        et_Reg_LName = (EditText) findViewById(R.id.et_Reg_LName);
        et_Reg_Email = (EditText) findViewById(R.id.et_Reg_Email);
        et_Reg_Age = (EditText) findViewById(R.id.et_Reg_Age);
        et_Reg_GPA = (EditText) findViewById(R.id.et_Reg_GPA);
        et_Reg_Username = (EditText) findViewById(R.id.et_Reg_Username);
        btn_Reg_Return = (Button) findViewById(R.id.btn_Reg_Return);
        btn_Reg_Register = (Button) findViewById(R.id.btn_Reg_Register);
        MajorObjects = (Spinner) findViewById(R.id.Spn_Reg_Major);
        DataBaseHolder db = new DataBaseHolder(this);
        ArrayList<MajorInformation> majors = db.getMajors();
        ArrayAdapter<MajorInformation> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, majors);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        MajorObjects.setAdapter(adapter);

        setListeners();
    }
    private void setListeners() {
        btn_Reg_Return.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                finish();
            }

        });
        btn_Reg_Register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DataBaseHolder db = new DataBaseHolder(Register.this);
                String firstname = et_Reg_FName.getText().toString();
                String lastname = et_Reg_LName.getText().toString();
                String username = et_Reg_Username.getText().toString();
                String email = et_Reg_Email.getText().toString();
                String ageText = et_Reg_Age.getText().toString().trim();
                String gpaText = et_Reg_GPA.getText().toString().trim();
                MajorInformation selectedMajor = (MajorInformation) MajorObjects.getSelectedItem();
                if (selectedMajor == null) {
                    Log.d("Error", "MAJOR NOT SELECTED");
                    return;
                }
                else {
                    String majorname = selectedMajor.getMajorName();
                    String ID = selectedMajor.getID();
                    String prefix = selectedMajor.getPrefix();
                    boolean hasValidInputs = !firstname.isEmpty() && !lastname.isEmpty() && !username.isEmpty() && !email.isEmpty() && !ageText.isEmpty() && !gpaText.isEmpty() && majorname != null && !majorname.isEmpty() && ID != null && !ID.isEmpty() && prefix != null && !prefix.isEmpty();
                    if (hasValidInputs && db.checkifUserNameExists(username) == false) {
                        int age = Integer.parseInt(ageText);
                        Double GPA = Double.parseDouble(gpaText);
                        if (GPA <= 4.0 && GPA >= 0 && age >= 18 && age <= 100) {
                            MajorInformation majorObj = new MajorInformation(majorname, ID, prefix);
                            StudentInformation newstudent = new StudentInformation(firstname, lastname, username, email, age, GPA, majorObj);


                            db.addStudent(newstudent, majorObj);
                            Intent intent = new Intent(Register.this, MainActivity.class);
                            startActivity(intent);
                        }
                    } else {
                        Log.d("Error", "FIELDS NOT PROPERLY FILLED");
                    }

                }
            }
        });
    }
}