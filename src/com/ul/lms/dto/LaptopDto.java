package com.ul.lms.dto;

public class LaptopDto {
    private long id;
    private String brand;

    public LaptopDto() {
    }

    public LaptopDto(long id, String brand) {
        this.id = id;
        this.brand = brand;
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
}
