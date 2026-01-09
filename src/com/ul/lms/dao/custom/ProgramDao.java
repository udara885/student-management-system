package com.ul.lms.dao.custom;

import com.ul.lms.dao.CrudDao;
import com.ul.lms.entity.Program;
import com.ul.lms.entity.Registration;

import java.util.List;

public interface ProgramDao extends CrudDao<Program, Long> {
    public List<Long> findAllProgramIds();

    public void register(long studentId, long programId);

    public List<Registration> findAllRegistrations();
}
