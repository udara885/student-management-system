package com.ul.lms.bo.custom;

import com.ul.lms.dto.LaptopDto;

import java.sql.SQLException;
import java.util.List;

public interface LaptopBo {
    public void saveLaptop(LaptopDto dto) throws SQLException, ClassNotFoundException;

    public List<LaptopDto> findAllLaptops() throws SQLException, ClassNotFoundException;

    public void deleteLaptop(long id) throws SQLException, ClassNotFoundException;
}
