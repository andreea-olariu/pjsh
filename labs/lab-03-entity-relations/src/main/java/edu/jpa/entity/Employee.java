package edu.jpa.entity;

import edu.jpa.entity.embeddables.Project;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.util.List;

import jakarta.persistence.ManyToOne;
import jakarta.persistence.ElementCollection;

@Entity
public class Employee {
    @Id
    private int id;
    private String name;

    @ManyToOne
    private Department department;

    @ElementCollection
    private List<Project> projects;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }
}
