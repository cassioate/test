package org.teamcubation.entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "COURSE_TB")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @ManyToMany(mappedBy = "courses")
    private List<Student> students;
}
