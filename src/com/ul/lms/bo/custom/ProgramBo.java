package com.ul.lms.bo.custom;

import com.ul.lms.dto.CustomRegistrationDto;
import com.ul.lms.dto.ProgramDto;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

public interface ProgramBo {
    public void saveProgram(ProgramDto dto) throws SQLException, ClassNotFoundException;

    public List<ProgramDto> findAllPrograms() throws SQLException, ClassNotFoundException;

    public void deleteProgram(long id) throws SQLException, ClassNotFoundException;

    public List<Long> findAllStudentIds();

    public void register(long studentId, long programId);

    public List<CustomRegistrationDto> findAllRegistrations();
}
