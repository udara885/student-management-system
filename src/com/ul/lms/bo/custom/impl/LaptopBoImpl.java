package com.ul.lms.bo.custom.impl;

import com.ul.lms.bo.custom.LaptopBo;
import com.ul.lms.dao.DaoFactory;
import com.ul.lms.dao.custom.LaptopDao;
import com.ul.lms.dto.LaptopDto;
import com.ul.lms.entity.Laptop;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LaptopBoImpl implements LaptopBo {
    LaptopDao laptopDao = DaoFactory.getInstance().getDao(DaoFactory.DaoType.LAPTOP);

    @Override
    public void saveLaptop(LaptopDto dto) throws SQLException, ClassNotFoundException {
        Laptop laptop = new Laptop();
        laptop.setBrand(dto.getBrand());
        laptopDao.saveLaptopWithStudentId(dto.getId(), laptop);
    }

    @Override
    public List<LaptopDto> findAllLaptops() throws SQLException, ClassNotFoundException {
        ArrayList<LaptopDto> dtos = new ArrayList<>();
        for (Laptop l : laptopDao.findAll()) {
            LaptopDto dto = new LaptopDto(l.getId(), l.getBrand());
            dtos.add(dto);
        }
        return dtos;
    }

    @Override
    public void deleteLaptop(long id) throws SQLException, ClassNotFoundException {
        laptopDao.delete(id);
    }
}
