package com.ul.lms.dao.custom;

import com.ul.lms.dao.CrudDao;
import com.ul.lms.entity.Laptop;

public interface LaptopDao extends CrudDao<Laptop, Long> {
    public void saveLaptopWithStudentId(long studentId, Laptop laptop);
}
