package edu.jpa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.util.List;

import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;


@Entity
@Table(name="company")
public class Company {
    @Id
    private int id;
    private String name;
    @OneToMany(mappedBy = "company")
    private List<Department> departments;

    public Company() {
    }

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

    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }
}
