package com.ul.lms.view.tm;

import javafx.scene.control.Button;

public class LaptopTm {
    private long id;
    private String brand;
    private Button deleteBtn;

    public LaptopTm() {
    }

    public LaptopTm(long id, String brand, Button deleteBtn) {
        this.id = id;
        this.brand = brand;
        this.deleteBtn = deleteBtn;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Button getDeleteBtn() {
        return deleteBtn;
    }

    public void setDeleteBtn(Button deleteBtn) {
        this.deleteBtn = deleteBtn;
    }
}
