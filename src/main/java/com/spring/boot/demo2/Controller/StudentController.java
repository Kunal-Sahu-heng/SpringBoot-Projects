package com.spring.boot.demo2.Controller;

import com.spring.boot.demo2.Model.Student;
import com.spring.boot.demo2.Services.StudentServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;


//@RestController
@Controller
public class StudentController {
    @Autowired
    StudentServices studentServices;

    @RequestMapping(value = "/", method = RequestMethod.GET)
    public String success() {
        System.out.println("Reach");
        return "forward:/login.html";
    }

    @PostMapping("login")
    public String form(@RequestParam(name="username") String name,@RequestParam(name = "password") String password){
        if(name==null || name.isEmpty()){
            return "redirect:/login.html";
        }
        if(name.equals("Kunal Sahu") && password.equals("111111")){
            return "studentForm";
        }
        else{
            return "redirect:/login.html";
        }
    }

    @RequestMapping(value = "student_form", method = RequestMethod.POST)
//    public String save(@RequestBody Student student) {
    public String save(@ModelAttribute Student student) {
        if(student.getId()!=null &&
                student.getName()!=null && !student.getName().isEmpty() &&
                student.getStream()!=null && !student.getStream().isEmpty()) {
            studentServices.save(student);
            return "save";
        }
       else{
           return "studentForm";
       }
    }

    @GetMapping("getStudent")
    public Student get(@RequestParam(name = "id") Long id) {
        return studentServices.get(id);
    }

    @GetMapping("getAll")
    public String getAllStudent(Model model) {
        List<Student> students= studentServices.getAll();
        model.addAttribute("students",students);
        return "viewAllStudent";
    }

    @PutMapping("update")
    public String updateStudent(@RequestParam(name = "id") Long id, @RequestBody Student newData) {
        if (studentServices.update(id, newData)) {
            return "update successfully";
        } else {
            return "failed updation";
        }
    }

    @RequestMapping(value = "/updateStudentButton",method = RequestMethod.POST)
    public String updateStudentButton(@RequestParam("id")Long id,ModelMap modelMap){
        System.out.println("updated student id "+id);
        Student students=studentServices.get(id);
        System.out.println("after getting student which is updated");
        modelMap.addAttribute("students",students);
        return "editStudent";

    }
    @RequestMapping(value = "/updateStudent",method = RequestMethod.POST)
    public String updateStudent(Student student,ModelMap modelMap){
        System.out.println("before student update");
        System.out.println(student);
        studentServices.save(student);
        System.out.println("student update successfully");
        modelMap.addAttribute("students",studentServices.getAll());
        return "viewAllStudent";
    }


    @PostMapping("deleteStudentButton")
    public String deleteStudent(@RequestParam(name="id") Long id, ModelMap modelMap){
       studentServices.delete(id);
       modelMap.addAttribute("students",studentServices.getAll());
       return "viewAllStudent";
    }
}
