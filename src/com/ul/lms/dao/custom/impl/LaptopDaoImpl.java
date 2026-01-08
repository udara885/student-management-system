package com.ul.lms.dao.custom.impl;

import com.ul.lms.dao.custom.LaptopDao;
import com.ul.lms.entity.Laptop;
import com.ul.lms.entity.Student;
import com.ul.lms.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.sql.SQLException;
import java.util.List;

public class LaptopDaoImpl implements LaptopDao {
    @Override
    public void save(Laptop laptop) throws SQLException, ClassNotFoundException {

    }

    @Override
    public void update(Laptop laptop) throws SQLException, ClassNotFoundException {

    }

    @Override
    public Laptop find(Long aLong) throws SQLException, ClassNotFoundException {
        return null;
    }

    @Override
    public void delete(Long id) throws SQLException, ClassNotFoundException {
        try (Session session = HibernateUtil.getInstance().openSession()) {
            session.beginTransaction();
            Query query = session.createQuery("DELETE FROM Laptop WHERE laptop_id=:selectedId");
            query.setParameter("selectedId", id);
            query.executeUpdate();
        }
    }

    @Override
    public List<Laptop> findAll() throws SQLException, ClassNotFoundException {
        try (Session session = HibernateUtil.getInstance().openSession()) {
            return session.createQuery("FROM Laptop", Laptop.class).list();
        }
    }

    @Override
    public void saveLaptopWithStudentId(long studentId, Laptop laptop) {
        try(Session session = HibernateUtil.getInstance().openSession()){
            session.beginTransaction();
            Query<Student> query = session.createQuery("FROM Student WHERE student_id=:sId", Student.class);
            query.setParameter("sId",studentId);
            Student student = query.uniqueResult();
            if (student == null){
                throw new RuntimeException("Student not found");
            }
            laptop.setStudent(student);
            session.save(laptop);
            session.getTransaction().commit();
        }
    }
}
