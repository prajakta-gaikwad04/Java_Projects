package com.tka.Jan1;

public class Player {

    private int p_id;
    private int j_no;
    private String p_name;
    private int runs;
    private int wickets;
    private String t_name;

    public Player() {
    }

   
    public Player(int pid, int jno, String pname, int rns, int wkts, String tname) {
        p_id = pid;
        j_no = jno;
        p_name = pname;
        runs = rns;
        wickets = wkts;
        t_name = tname;
    }

    public int getP_id() {
        return p_id;
    }

    public void setP_id(int pid) {
        p_id = pid;
    }

    public int getJ_no() {
        return j_no;
    }

    public void setJ_no(int jno) {
        j_no = jno;
    }

    public String getP_name() {
        return p_name;
    }

    public void setP_name(String pname) {
        p_name = pname;
    }

    public int getRuns() {
        return runs;
    }

    public void setRuns(int rns) {
        runs = rns;
    }

    public int getWickets() {
        return wickets;
    }

    public void setWickets(int wkts) {
        wickets = wkts;
    }

    public String getT_name() {
        return t_name;
    }

    public void setT_name(String tname) {
        t_name = tname;
    }
}
