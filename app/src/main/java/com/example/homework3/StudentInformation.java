package com.example.homework3;

public class StudentInformation
{
    private String firstname;
    private String lastname;
    private String username;
    private String email;
    private int age;
    private MajorInformation major;
    private Double GPA;
    public StudentInformation()
    {

    }

    public StudentInformation(String f, String l, String u, String e, int a, Double g, MajorInformation m)
    {
        firstname = f;
        lastname = l;
        username = u;
        email = e;
        age = a;
        GPA = g;
        major = m;
    }
    public String getFirstName()
    {
        return firstname;
    }
    public String getLastName()
    {
        return lastname;
    }
    public String getUsername()
    {
        return username;
    }
    public String getEmail()
    {
        return email;
    }
    public int getAge()
    {
        return age;
    }
    public String getMajorname()
    {
        return major.getMajorName();
    }
    public String getID()
    {
        return major.getID();
    }
    public String getPrefix()
    {
        return major.getPrefix();
    }

    public Double getGPA()
    {
        return GPA;
    }
}
