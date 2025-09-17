package com.example.__smartresult_mini_project.Service;

import com.example.__smartresult_mini_project.entity.Mark;
import com.example.__smartresult_mini_project.entity.Student;
import com.example.__smartresult_mini_project.payload.StudentForm;
import com.example.__smartresult_mini_project.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResultService {

    @Autowired
    private StudentRepo studentRepo;

    public int save(StudentForm studentForm) {
        Student student = new Student();

        student.setName(studentForm.getName());
        student.setEmail(studentForm.getEmail());
        student.setGender(studentForm.getGender());
        student.setRollNumber(studentForm.getRollNumber());
        student.setDob(studentForm.getDob());
        student.setSchoolName(studentForm.getSchoolName());
        List<Mark> markList = studentForm.getMarks().stream()
                .filter(mf -> mf.getSubject() != null && !mf.getSubject().isBlank())
                .map(markForm -> {
                    Mark mark = new Mark();
                    mark.setSubject(markForm.getSubject());
                    mark.setGrade(markForm.getGrade());
                    mark.setMarks(markForm.getMarks());
                    mark.setMaxMarks(markForm.getMaxMarks());
                    mark.setRemark(markForm.getRemark());
                    mark.setStudent(student);
                    return mark;
                })
                .toList();

        student.setMarkList(markList);
        Student savedStudent =  studentRepo.save(student);

        System.out.println("Student saved with ID: " + savedStudent.getId());
        return  savedStudent.getId();

    }

    public Student getResultByRollNumber(String rollNumber) {
        return  studentRepo.findByRollNumber(rollNumber);
    }
}
