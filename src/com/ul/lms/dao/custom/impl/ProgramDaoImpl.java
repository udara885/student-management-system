package com.ul.lms.dao.custom.impl;

import com.ul.lms.dao.custom.ProgramDao;
import com.ul.lms.entity.Program;
import com.ul.lms.entity.Registration;
import com.ul.lms.entity.Student;
import com.ul.lms.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.sql.SQLException;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class ProgramDaoImpl implements ProgramDao {
    @Override
    public void save(Program program) throws SQLException, ClassNotFoundException {
        try (Session session = HibernateUtil.getInstance().openSession()) {
            session.beginTransaction();
            session.save(program);
            session.getTransaction().commit();
        }
    }

    @Override
    public void update(Program program) throws SQLException, ClassNotFoundException {

    }

    @Override
    public Program find(Long aLong) throws SQLException, ClassNotFoundException {
        return null;
    }

    @Override
    public void delete(Long id) throws SQLException, ClassNotFoundException {
        try (Session session = HibernateUtil.getInstance().openSession()) {
            session.beginTransaction();
            Query query = session.createQuery("DELETE FROM Program WHERE program_id=:selectedId");
            query.setParameter("selectedId", id);
            query.executeUpdate();
        }
    }

    @Override
    public List<Program> findAll() throws SQLException, ClassNotFoundException {
        try (Session session = HibernateUtil.getInstance().openSession()) {
            return session.createQuery("FROM Program", Program.class).list();
        }
    }

    @Override
    public List<Long> findAllProgramIds() {
        List<Long> list;
        try (Session session = HibernateUtil.getInstance().openSession()) {
            String hql = "SELECT p.id FROM Program p";
            list = session.createQuery(hql).list();
        }
        return list;
    }

    @Override
    public void register(long studentId, long programId) {
        try (Session session = HibernateUtil.getInstance().openSession()) {
            Query<Student> query = session.createQuery("FROM Student WHERE student_id=:sId", Student.class);
            query.setParameter("sId", studentId);
            Student student = query.uniqueResult();
            if (student == null) {
                throw new RuntimeException("Student not found");
            }
            //--------------
            Query<Program> pQuery = session.createQuery("FROM Program WHERE program_id=:pId", Program.class);
            pQuery.setParameter("pId", programId);
            Program program = pQuery.uniqueResult();
            if (program == null) {
                throw new RuntimeException("Program not found");
            }
            session.beginTransaction();
            Registration registration = new Registration();
            registration.setStudent(student);
            registration.setProgram(program);
            registration.setDate(new Date());
            session.save(registration);
            session.getTransaction().commit();
        }
    }

    @Override
    public List<Registration> findAllRegistrations() {
        try(Session session = HibernateUtil.getInstance().openSession()){
            String hql = "FROM Registration";
            Query<Registration> query = session.createQuery(hql, Registration.class);
            return query.list();
        }
    }
}
