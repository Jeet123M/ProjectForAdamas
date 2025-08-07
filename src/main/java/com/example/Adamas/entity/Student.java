//package com.example.Adamas.entity;
//
//import javax.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//@Entity
//@Data
//@AllArgsConstructor
//@NoArgsConstructor
//public class Student {
//
//    @Id
//    private String studentId;
//
//    private String name;
//    private Double marks;
//
//}

package com.example.Adamas.entity;

import javax.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;

@Entity
//@Data
//@AllArgsConstructor
//@NoArgsConstructor
@Table(name = "XXRICE_STUDENT", schema = "RICE")
public class Student {

    @Id
    @Column(name = "STUDENT_ID")
    private String studentId;

    @Column(name = "NAME")
    private String name;

    @Column(name = "MARKS")
    private Double marks;

    public Student(String studentId, String name, Double marks) {
        this.studentId = studentId;
        this.name = name;
        this.marks = marks;
    }

    public Student(){}

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getMarks() {
        return marks;
    }

    public void setMarks(Double marks) {
        this.marks = marks;
    }
}

