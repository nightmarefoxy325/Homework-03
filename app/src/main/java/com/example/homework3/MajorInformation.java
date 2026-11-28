package com.example.homework3;

public class MajorInformation
{
    private String majorname;
    private String id;
    private String Prefix;

    public MajorInformation(String m, String i, String p)
    {
        majorname = m;
        id = i;
        Prefix = p;
    }
    public String getMajorName()
    {
        return majorname;
    }
    public String getID()
    {
        return id;
    }
    public String getPrefix()
    {
        return Prefix;
    }

    @Override
    public String toString() {
        return majorname;
    }
}
