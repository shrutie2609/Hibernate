package entities;

import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long generateID;

    @Column(name = "student_name",length  = 100 ,unique = true)
    private String name;

    @Column(name  = "student_college",length = 200 ,nullable = true)
    private String college;

    private String phone;

    private String fatherName;

    private boolean isActive = true;

    @Lob
    private String about;

    public long getGenerateID() {
        return generateID;
    }

    public void setGenerateID(long generateID) {
        this.generateID = generateID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege(String college) {
        this.college = college;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public String getAbout() {
        return about;
    }

    public void setAbout(String about) {
        this.about = about;
    }



}
