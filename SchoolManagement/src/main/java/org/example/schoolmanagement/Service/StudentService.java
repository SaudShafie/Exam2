package org.example.schoolmanagement.Service;

import org.example.schoolmanagement.Model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class StudentService {
    ArrayList<Student> students= new ArrayList<>();
    public ArrayList<Student> getStudents(){
        return students;
    }
    public void addStudent(Student student){
        students.add(student);

    }
    public boolean updateStudent(String id, Student student){
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)){
                students.set(i,student);
                return true;
            }
        }
        return false;
    }
    public boolean deleteStudent(String id){
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)){
                students.remove(i);
                return true;
            }
        }
        return false;
    }
    public Student searchByName(String name){
        for (Student x: students){
            if (x.getName().equals(name)){
                return x;
            }
        }
        return null;
    }
    public ArrayList<Student> searchByMajor(String major){
        ArrayList<Student>students1=new ArrayList<>();
        for (Student x :students ){
            if (x.getMajor().equals(major)){
                students1.add(x);
            }
        }
        return students1;

    }
}
