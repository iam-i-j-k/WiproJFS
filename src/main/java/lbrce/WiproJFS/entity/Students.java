package lbrce.WiproJFS.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "students")
public class Students {

    @Id
    @Column(name = "ID")
    private int id;

    @Column(name = "NAME", length = 10)
    private String name;

    @Column(name = "ROLL", length = 10, unique=true)
    private String roll;

    // Default Constructor (Required by Hibernate)
    public Students() {
    }

    // Parameterized Constructor (Convenient for creating objects)
    public Students(int id, String name, String roll) {
        this.id = id;
        this.name = name;
        this.roll = roll;
    }

    // Getters and Setters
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

    public String getRoll() {
        return roll;
    }

    public void setRoll(String roll) {
        this.roll = roll;
    }

    // ToString method for easy debugging/printing
    @Override
    public String toString() {
        return "Students [id=" + id + ", name=" + name + ", roll=" + roll + "]";
    }
}
