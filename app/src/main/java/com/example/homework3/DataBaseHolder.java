package com.example.homework3;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.ListView;

import androidx.core.content.res.TypedArrayUtils;

import java.util.ArrayList;

public class DataBaseHolder extends SQLiteOpenHelper {
    private static final String database_name = "Students.db";
    private static final String students_table_name = "Students";
    private static final String majors_table_name = "Majors";
    private static final String MajorsAdded_table_name = "MajorsAdded";

    public DataBaseHolder(Context context) {
        super(context, database_name, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + majors_table_name + " (" + "majorId TEXT PRIMARY KEY, " + "majorName TEXT, " + "prefix TEXT)");
        db.execSQL("CREATE TABLE " + students_table_name + " (" + "firstname TEXT, " + "lastname TEXT, " + "username TEXT PRIMARY KEY, " + "email TEXT, " + "age INTEGER, " + "GPA REAL, " + "majorId TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + students_table_name);
        db.execSQL("DROP TABLE IF EXISTS " + majors_table_name);
        onCreate(db);
    }

    public String getStudentFName(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT firstname FROM " + students_table_name + " WHERE username = ?", new String[]{username});

        if (cursor.moveToFirst()) {
            String firstName = cursor.getString(0);
            cursor.close();
            return firstName;
        } else {
            cursor.close();
            return null;
        }

    }

    public String getStudentLName(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT lastname FROM " + students_table_name + " WHERE username = ?", new String[]{username});
        if (cursor.moveToFirst()) {
            String lastName = cursor.getString(0);
            cursor.close();
            return lastName;
        } else {
            cursor.close();
            return null;
        }
    }

    public String getStudentEmail(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT email FROM " + students_table_name + " WHERE username = ?", new String[]{username});
        if (cursor.moveToFirst()) {
            String email = cursor.getString(0);
            cursor.close();
            return email;
        } else {
            cursor.close();
            return null;
        }
    }

    public int getStudentAge(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT age FROM " + students_table_name + " WHERE username = ?", new String[]{username});
        if (cursor.moveToFirst()) {
            int age = cursor.getInt(0);
            cursor.close();
            return age;
        } else {
            cursor.close();
            return -1;
        }
    }

    public Double getStudentGPA(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT GPA FROM " + students_table_name + " WHERE username = ?", new String[]{username});
        if (cursor.moveToFirst()) {
            Double GPA = cursor.getDouble(0);
            cursor.close();
            return GPA;
        } else {
            cursor.close();
            return -1.0;
        }
    }

    public String getStudentMajorName(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT majorId FROM " + students_table_name + " WHERE username = ?", new String[]{username});
        if (cursor.moveToFirst()) {
            String majorId = cursor.getString(0);
            if (majorId == null) {
                cursor.close();
                return null;
            }
            cursor.close();
            cursor = db.rawQuery("SELECT majorName FROM " + majors_table_name + " WHERE majorId = ?", new String[]{majorId});
            if (cursor.moveToFirst()) {
                String majorName = cursor.getString(0);
                cursor.close();
                return majorName;
            } else {
                cursor.close();
                return null;
            }
        } else {
            cursor.close();
            return null;

        }
    }

    public ArrayList<MajorInformation> getMajors() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + majors_table_name, null);
        ArrayList<MajorInformation> majors = new ArrayList<>();
        if (cursor.moveToFirst()) {
            do {
                String majorId = cursor.getString(cursor.getColumnIndexOrThrow("majorId"));
                String majorName = cursor.getString(cursor.getColumnIndexOrThrow("majorName"));
                String prefix = cursor.getString(cursor.getColumnIndexOrThrow("prefix"));
                majors.add(new MajorInformation(majorName, majorId, prefix));
            } while (cursor.moveToNext());

        }
        cursor.close();
        db.close();
        return majors;
    }

    public String getStudentMajorID(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT majorId FROM " + students_table_name + " WHERE username = ?", new String[]{username});
        if (cursor.moveToFirst()) {
            String majorId = cursor.getString(0);
            cursor.close();
            return majorId;
        } else {
            cursor.close();
            return null;
        }
    }

    public String getStudentMajorPrefix(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT majorId FROM " + students_table_name + " WHERE username = ?", new String[]{username});
        if (cursor.moveToFirst()) {
            String majorId = cursor.getString(0);
            if (majorId == null) {
                cursor.close();
                return null;
            }
            cursor.close();
            cursor = db.rawQuery("SELECT prefix FROM " + majors_table_name + " WHERE majorId = ?", new String[]{majorId});
        } else {
            cursor.close();
            return null;
        }
        if (cursor.moveToFirst()) {
            String prefix = cursor.getString(0);
            cursor.close();
            return prefix;
        } else {
            cursor.close();
            return null;
        }
    }

    public boolean StudentExists(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        String check = "SELECT * FROM " + students_table_name + " WHERE username = ?";
        Cursor cursor = db.rawQuery(check, new String[]{username});
        cursor.moveToFirst();
        int count = cursor.getCount();
        cursor.close();
        if (count == 0) {
            return false;
        } else {
            return true;
        }
    }

    public ArrayList<StudentInformation> getStudents() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + students_table_name, null);
        ArrayList<StudentInformation> students = new ArrayList<>();
        if (cursor.moveToFirst()) {
            do {
                String firstName = cursor.getString(0);
                String lastName = cursor.getString(1);
                String username = cursor.getString(2);
                String email = cursor.getString(3);
                int age = cursor.getInt(4);
                Double GPA = cursor.getDouble(5);
                String majorId = cursor.getString(6);
                students.add(new StudentInformation(firstName, lastName, username, email, age, GPA, new MajorInformation(getStudentMajorName(username), getStudentMajorID(username), getStudentMajorPrefix(username))));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return students;
    }

    public void addStudent(StudentInformation student, MajorInformation major) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues studentValues = new ContentValues();
        ContentValues majorValues = new ContentValues();
        majorValues.put("majorId", major.getID());
        majorValues.put("majorName", major.getMajorName());
        majorValues.put("prefix", major.getPrefix());
        studentValues.put("firstname", student.getFirstName());
        studentValues.put("lastname", student.getLastName());
        studentValues.put("username", student.getUsername());
        studentValues.put("email", student.getEmail());
        studentValues.put("age", student.getAge());
        studentValues.put("GPA", student.getGPA());
        studentValues.put("majorId", major.getID());
        db.insert(majors_table_name, null, majorValues);
        db.insert(students_table_name, null, studentValues);
        db.close();

    }

    public void UpdateUser(StudentInformation student, MajorInformation major) {
        //parse the data
        String f = student.getFirstName();
        String l = student.getLastName();
        String us = student.getUsername();
        String em = student.getEmail();
        int ag = student.getAge();
        Double G = student.getGPA();
        String mNa = major.getMajorName();
        String mPR = major.getPrefix();
        String mID = major.getID();
        String UpdateCommand = "UPDATE " + students_table_name + " SET firstname = '" + f + "', lastname = '" + l + "', email = '" + em + "', age = " + ag + ", GPA = " + G + ", majorId = '" + mID + "' WHERE username = '" + us + "'";
        String UpdateMajorCommand = "UPDATE " + majors_table_name + " SET majorName = '" + mNa + "', prefix = '" + mPR + "' WHERE majorId = '" + mID + "'";
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL(UpdateCommand);
        db.execSQL(UpdateMajorCommand);
        db.close();
    }

    public void DeleteUser(String username) {
        SQLiteDatabase db = this.getWritableDatabase();
        String DeleteCommand = "DELETE FROM " + students_table_name + " WHERE username = '" + username + "'";
        db.execSQL(DeleteCommand);
        db.close();
    }

    public ArrayList<StudentInformation> getStudentsInformation(String fname, String username, String majorname, String MinGPA, String MaxGPA) {
        ArrayList<StudentInformation> FilteredStudents = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String selectStatement = "SELECT s.* FROM " + students_table_name + " s " + "LEFT JOIN " + majors_table_name + " m ON s.majorId = m.majorId " + "WHERE 1=1";
        if (!fname.isEmpty()) {
            selectStatement += " AND s.firstname = '" + fname + "'";
        }
        if (!username.isEmpty()) {
            selectStatement += " AND s.username = '" + username + "'";
        }
        if (!majorname.isEmpty()) {
            selectStatement += " AND m.majorName = '" + majorname + "'";
        }
        if (!MinGPA.isEmpty()) {
            selectStatement += " AND s.GPA >= " + MinGPA;
        }
        if (!MaxGPA.isEmpty()) {
            selectStatement += " AND s.GPA <= " + MaxGPA;
        }
        Cursor cursor = db.rawQuery(selectStatement, null);
        if (cursor.moveToFirst()) {
            do {
                String firstNameSearch = cursor.getString(0);
                String lastNameSearch = cursor.getString(1);
                String usernameSearch = cursor.getString(2);
                String emailSearch = cursor.getString(3);
                int ageSearch = cursor.getInt(4);
                Double GPASearch = cursor.getDouble(5);
                String majorIdSearch = cursor.getString(6);

                FilteredStudents.add(new StudentInformation(firstNameSearch, lastNameSearch, usernameSearch, emailSearch, ageSearch, GPASearch, new MajorInformation(getStudentMajorName(usernameSearch), majorIdSearch, getStudentMajorPrefix(usernameSearch))));
            } while (cursor.moveToNext());

        }

        cursor.close();
        return FilteredStudents;
    }

    public void addMajor(MajorInformation majorr)
    {
        if (majorr == null || majorr.getMajorName() == null || majorr.getMajorName().trim().isEmpty() || majorr.getPrefix() == null || majorr.getPrefix().trim().isEmpty())  //Check for broken strings
        {
            return;
        }
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues majorVal = new ContentValues();
        majorVal.put("majorName", majorr.getMajorName());
        majorVal.put("majorId", majorr.getID());
        majorVal.put("prefix", majorr.getPrefix());
        String whereClause = "majorName IS NULL OR TRIM(majorName) = '' " + "OR prefix IS NULL OR TRIM(prefix) = '' " + "OR majorId IS NULL";
        db.delete(majors_table_name, whereClause, null);
        db.insert(majors_table_name, null, majorVal);
        db.close();
    }

    public boolean checkifMajorExists(String MajorName)
    {
        SQLiteDatabase db = this.getReadableDatabase();
        String check = "SELECT * FROM " + majors_table_name + " WHERE majorName = ?";
        Cursor cursor = db.rawQuery(check, new String[]{MajorName});
        cursor.moveToFirst();
        int count = cursor.getCount();
        cursor.close();
        if (count == 0) {
            return false;
        } else {
            return true;
        }

    }

    public boolean checkifUserNameExists(String username)
    {
        SQLiteDatabase db = this.getReadableDatabase();
        String check = "SELECT * FROM " + students_table_name + " WHERE username = ?";
        Cursor cursor = db.rawQuery(check, new String[]{username});
        cursor.moveToFirst();
        int count = cursor.getCount();
        cursor.close();
        if (count == 0) {
            return false;
        } else {
            return true;
        }
    }
}

