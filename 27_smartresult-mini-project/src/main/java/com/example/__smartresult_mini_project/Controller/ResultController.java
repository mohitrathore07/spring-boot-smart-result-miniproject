package com.example.__smartresult_mini_project.Controller;
import com.example.__smartresult_mini_project.Service.ResultService;

import com.example.__smartresult_mini_project.entity.Mark;
import com.example.__smartresult_mini_project.entity.Student;

import com.example.__smartresult_mini_project.payload.StudentForm;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import java.text.DecimalFormat;


@Controller
@RequestMapping("/results")
public class ResultController {
    @Autowired
    private ResultService resultService;

    @RequestMapping("/input")
    public  String viewResult() {
        System.out.println("Result page");
        return "view-result";
    }

    @RequestMapping("/view")
    public  String getResult() {
        System.out.println("result page");
        return "result-data";
    }
    @RequestMapping("/add")
    public  String addResult(Model model) {
        StudentForm studentForm = new StudentForm();
        model.addAttribute("studentForm",studentForm);
        return "result-add";
    }

    @RequestMapping(value="/process-form",method = RequestMethod.POST)
    public String saveResult(
            @ModelAttribute StudentForm studentForm,
            Model model
    ) {


        int studentId =  resultService.save(studentForm);
        model.addAttribute("studentId", studentId);
        return "result-success";
    }

    @RequestMapping(value="/viewresult",method = RequestMethod.POST)
    public String viewResultByRollNumber(@RequestParam("rollNumber") String rollNumber, Model model) {
        Student student = resultService.getResultByRollNumber(rollNumber);
        if(student == null) {
            return "result-not-found";
        }
        else  {

            double totalMarks = 0;
            double totalMaxMarks = 0;

            for (Mark mark: student.getMarkList()) {
                totalMarks += mark.getMarks();
                totalMaxMarks += mark.getMaxMarks();
            }

            double percentage = (totalMarks / totalMaxMarks) /  100;
            DecimalFormat df = new DecimalFormat("#0.00");

            String totalGrade ="F";
            if (percentage > 90) {
                totalGrade = "A+";
            } else if (percentage > 80 && percentage <= 90) {
                totalGrade = "A";
            } else if (percentage > 70 && percentage <= 80) {
                totalGrade = "B+";
            } else if (percentage > 60 && percentage <= 70) {
                totalGrade = "B";
            } else {
                totalGrade = "F";
            }

            model.addAttribute("totalGrade",totalGrade);
            model.addAttribute("totalMarks", Double.valueOf(totalMaxMarks).intValue());
            model.addAttribute("totalMaxMarks",Double.valueOf(totalMaxMarks).intValue());
            model.addAttribute("percentage",df.format(percentage));

            model.addAttribute("student" ,student);
            model.addAttribute("marks", student.getMarkList());

            return  "result-data";
        }

    }

}
