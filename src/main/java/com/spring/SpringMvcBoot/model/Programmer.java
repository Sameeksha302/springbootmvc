package com.spring.SpringMvcBoot.model;

public class Programmer {
    private int pid;
    private String pname;

    public Programmer(int pid, String pname) {
        super();
        this.pid = pid;
        this.pname = pname;
    }

    public String getPname() {
        return pname;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }

    public int getPid() {
        return pid;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    @Override
    public String toString() {
        return "Programmer[" +
                "pid=" + pid +
                ", pname='" + pname + '\'' +
                ']';
    }

}
