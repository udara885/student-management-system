package com.ul.lms.bo.custom.impl;

import com.ul.lms.bo.custom.StudentBo;
import com.ul.lms.dao.DaoFactory;
import com.ul.lms.dao.custom.StudentDao;
import com.ul.lms.dto.StudentDto;
import com.ul.lms.entity.Student;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentBoImpl implements StudentBo {
    private final StudentDao studentDao = DaoFactory.getInstance().getDao(DaoFactory.DaoType.STUDENT);

    @Override
    public void saveStudent(StudentDto dto) throws SQLException, ClassNotFoundException {
        Student student = new Student();
        student.setName(dto.getName());
        student.setContact(dto.getContact());
        studentDao.save(student);
    }

    @Override
    public List<StudentDto> findAllStudents() throws SQLException, ClassNotFoundException {
        ArrayList<StudentDto> dtos = new ArrayList<>();
        for (Student s : studentDao.findAll()) {
            StudentDto dto = new StudentDto(s.getId(), s.getName(), s.getContact());
            dto.setBooks(s.getBooks());
            dto.setLaptop(s.getLaptop());
            dtos.add(dto);
        }
        return dtos;
    }

    @Override
    public void deleteStudent(long id) throws SQLException, ClassNotFoundException {
        studentDao.delete(id);
    }

    @Override
    public void updateStudent(StudentDto dto) throws SQLException, ClassNotFoundException {
        Student student = new Student();
        student.setId(dto.getId());
        student.setName(dto.getName());
        student.setContact(dto.getContact());
        studentDao.update(student);
    }
}
