package com.example.homework3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.util.ArrayList;

public class StudentAdapter extends android.widget.BaseAdapter
{
    Context context;
    ArrayList<StudentInformation> students;

    public StudentAdapter(Context c, ArrayList<StudentInformation> st)
    {
        context=c;
        students=st;
    }
    public int getCount()
    {
        return students.size();
    }
    public Object getItem(int position)
    {
        return students.get(position);
    }
    public long getItemId(int position)
    {
        return position;
    }
    public View getView(int position, View vi, ViewGroup parent)
    {
        if (vi==null)
        {
            //The layout inflater converts an xml layout into a java view
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            vi = inflater.inflate(R.layout.studentcell, null);
        }
        TextView FName = (TextView) vi.findViewById(R.id.TV_StudentCell_FName);
        TextView LName = (TextView) vi.findViewById(R.id.TV_StudentCell_LName);
        TextView UserName = (TextView) vi.findViewById(R.id.TV_StudentCell_UserName);
        StudentInformation student = students.get(position);
        FName.setText(student.getFirstName());
        LName.setText(student.getLastName());
        UserName.setText(student.getUsername());
        return vi;
    }


}
