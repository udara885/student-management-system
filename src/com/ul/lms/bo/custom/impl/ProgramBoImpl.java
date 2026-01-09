package com.ul.lms.bo.custom.impl;

import com.ul.lms.bo.custom.ProgramBo;
import com.ul.lms.dao.DaoFactory;
import com.ul.lms.dao.custom.ProgramDao;
import com.ul.lms.dto.CustomRegistrationDto;
import com.ul.lms.dto.ProgramDto;
import com.ul.lms.entity.Program;
import com.ul.lms.entity.Registration;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class ProgramBoImpl implements ProgramBo {
    private final ProgramDao programDao = DaoFactory.getInstance().getDao(DaoFactory.DaoType.PROGRAM);

    @Override
    public void saveProgram(ProgramDto dto) throws SQLException, ClassNotFoundException {
        Program program = new Program();
        program.setTitle(dto.getTitle());
        program.setCredit(dto.getCredit());
        programDao.save(program);
    }

    @Override
    public List<ProgramDto> findAllPrograms() throws SQLException, ClassNotFoundException {
        ArrayList<ProgramDto> dtos = new ArrayList<>();
        for (Program p : programDao.findAll()) {
            ProgramDto dto = new ProgramDto(p.getId(), p.getTitle(), p.getCredit());
            dtos.add(dto);
        }
        return dtos;
    }

    @Override
    public void deleteProgram(long id) throws SQLException, ClassNotFoundException {
        programDao.delete(id);
    }

    @Override
    public List<Long> findAllStudentIds() {
        return programDao.findAllProgramIds();
    }

    @Override
    public void register(long studentId, long programId) {
        programDao.register(studentId, programId);
    }

    @Override
    public List<CustomRegistrationDto> findAllRegistrations() {
        List<CustomRegistrationDto> data = new ArrayList<>();
        for (Registration temp : programDao.findAllRegistrations()) {
            data.add(new CustomRegistrationDto(temp.getDate(), temp.getStudent().getName(), temp.getProgram().getTitle()));
        }
        return data;
    }
}
