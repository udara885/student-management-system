package com.ul.lms.dao.custom.impl;

import com.ul.lms.dao.custom.StudentDao;
import com.ul.lms.entity.Student;
import com.ul.lms.exceptions.NotFoundException;
import com.ul.lms.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

public class StudentDaoImpl implements StudentDao {
    @Override
    public void save(Student student) throws SQLException, ClassNotFoundException {
        try (Session session = HibernateUtil.getInstance().openSession()) {
            session.beginTransaction();
            session.save(student);
            session.getTransaction().commit();
        }
    }

    @Override
    public void update(Student student) throws SQLException, ClassNotFoundException {
        try (Session session = HibernateUtil.getInstance().openSession()) {
            session.beginTransaction();
            String hql = "FROM Student WHERE id=:providedId";
            Query<Student> query = session.createQuery(hql, Student.class);
            query.setParameter("providedId", student.getId());
            Student selectedStudent = query.uniqueResult();
            if (null != selectedStudent) {
                selectedStudent.setName(student.getName());
                selectedStudent.setContact(student.getContact());
                session.update(selectedStudent);
                session.getTransaction().commit();
                return;
            }
            throw new NotFoundException("Can't find Student");
        }
    }

    @Override
    public Student find(Long id) throws SQLException, ClassNotFoundException {
        try (Session session = HibernateUtil.getInstance().openSession()) {
            String hql = "FROM Student WHERE id=:providedId";
            Query<Student> query = session.createQuery(hql, Student.class);
            query.setParameter("providedId", id);
            return query.uniqueResult();
        }
    }

    @Override
    public void delete(Long id) throws SQLException, ClassNotFoundException {
        try (Session session = HibernateUtil.getInstance().openSession()) {
            session.beginTransaction();
            Query query = session.createQuery("DELETE FROM Student WHERE id=:selectedId");
            query.setParameter("selectedId", id);
            query.executeUpdate();
        }
    }

    @Override
    public List<Student> findAll() throws SQLException, ClassNotFoundException {
        try (Session session = HibernateUtil.getInstance().openSession()) {
            return session.createQuery("FROM Student", Student.class).list();
        }
    }
}
