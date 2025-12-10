package StudentManagementSystem.StudentManaagement;


import StudentManagementSystem.StudentManaagement.StudentDAO;
import StudentManagementSystem.StudentManaagement.Student;

import java.util.List;

public class StudentService {
    private final StudentDAO dao = new StudentDAO();

    public Student addOrUpdate(Student s) {
        return dao.save(s);
    }

    public void deleteById(Integer id) {
        dao.delete(id);
    }

    public Student getById(Integer id) {
        return dao.findById(id);
    }

    public List<Student> getAll() {
        return dao.findAll();
    }

    public Student getByEmail(String email) {
        return dao.findByEmail(email);
    }
}