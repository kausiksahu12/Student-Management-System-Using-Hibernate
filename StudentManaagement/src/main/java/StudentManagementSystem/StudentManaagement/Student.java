package StudentManagementSystem.StudentManaagement;
import java.util.Objects;

import jakarta.persistence.*;

@Entity
@Table(name = "studentmanage")
public class Student {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Integer id;

 @Column(name="first_name", nullable=false)
 private String firstName;

 @Column(name="last_name", nullable=false)
 private String lastName;

 @Column(nullable=false, unique=true)
 private String email;

 private String course;
 private String phone;

 public Student() {}

 public Student(String firstName, String lastName, String email, String course, String phone) {
     this.firstName = firstName;
     this.lastName = lastName;
     this.email = email;
     this.course = course;
     this.phone = phone;
 }

 // getters & setters
 public Integer getId() { return id; }
 public void setId(Integer id) { this.id = id; }

 public String getFirstName() { return firstName; }
 public void setFirstName(String firstName) { this.firstName = firstName; }

 public String getLastName() { return lastName; }
 public void setLastName(String lastName) { this.lastName = lastName; }

 public String getEmail() { return email; }
 public void setEmail(String email) { this.email = email; }

 public String getCourse() { return course; }
 public void setCourse(String course) { this.course = course; }

 public String getPhone() { return phone; }
 public void setPhone(String phone) { this.phone = phone; }

 @Override
 public String toString() {
     return "Student{" + "id=" + id + ", firstName='" + firstName + '\'' +
             ", lastName='" + lastName + '\'' + ", email='" + email + '\'' +
             ", course='" + course + '\'' + ", phone='" + phone + '\'' + '}';
 }
}

