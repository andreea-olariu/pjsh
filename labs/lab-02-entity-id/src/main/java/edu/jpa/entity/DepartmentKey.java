package edu.jpa.entity;

import java.io.Serializable;
import jakarta.persistence.Embeddable;

@Embeddable
public class DepartmentKey implements Serializable {

    private String companyName;
    private String departmentName;

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
}
