package com.ul.lms.entity;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.ManyToOne;
import javax.persistence.MapsId;
import java.util.Date;

@Entity
public class Registration {
    @EmbeddedId
    private RegistrationIds registrationIds = new RegistrationIds(); // required to initiate the object
    @ManyToOne
    @MapsId("studentId")
    private Student student;
    @ManyToOne
    @MapsId("programId")
    private Program program;
    private Date date;

    public Registration() {
    }

    public Registration(RegistrationIds registrationIds, Student student, Program program, Date date) {
        this.registrationIds = registrationIds;
        this.student = student;
        this.program = program;
        this.date = date;
    }

    public RegistrationIds getRegistrationIds() {
        return registrationIds;
    }

    public void setRegistrationIds(RegistrationIds registrationIds) {
        this.registrationIds = registrationIds;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Program getProgram() {
        return program;
    }

    public void setProgram(Program program) {
        this.program = program;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }
}
