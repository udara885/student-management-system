package com.ul.lms.view.tm;

import javafx.scene.control.Button;

public class ProgramTm {
    private long id;
    private String title;
    private int credit;
    private Button deleteBtn;

    public ProgramTm() {
    }

    public ProgramTm(long id, String title, int credit, Button deleteBtn) {
        this.id = id;
        this.title = title;
        this.credit = credit;
        this.deleteBtn = deleteBtn;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCredit() {
        return credit;
    }

    public void setCredit(int credit) {
        this.credit = credit;
    }

    public Button getDeleteBtn() {
        return deleteBtn;
    }

    public void setDeleteBtn(Button deleteBtn) {
        this.deleteBtn = deleteBtn;
    }
}
