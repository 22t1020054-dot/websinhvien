package org.o7planning.sbi18n.controller;

import org.o7planning.sbi18n.entity.RegistrationDTO;
import org.o7planning.sbi18n.entity.Student;
import org.o7planning.sbi18n.entity.Subject;
import org.o7planning.sbi18n.entity.Subjectdto;
import org.o7planning.sbi18n.service.RegistrationService;
import org.o7planning.sbi18n.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/subjects")
public class SubjectController {

    private final SubjectService subjectService;
    @Autowired
    private RegistrationService registrationService;

    @Autowired
    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    @GetMapping
    public String viewSubjects(Model model) {
        List<Subjectdto> subjects = subjectService.getAllSubjects();
        model.addAttribute("subjects", subjects);
        return "subjects";
    }
    @GetMapping("/search")
    public ResponseEntity<List<Subjectdto>> searchSubjects(@RequestParam("keyword") String keyword) {
        List<Subjectdto> subjects = subjectService.searchSubjects(keyword);
        return ResponseEntity.ok(subjects);
    }

    @GetMapping("/new")
    public String showSubjectForm(Model model) {
        model.addAttribute("subject", new Subjectdto());
        return "create_subject";
    }

    @PostMapping("/new")
    public String addSubject(@Valid @ModelAttribute("subject") Subjectdto subjectDto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "create_subject";
        }
        subjectService.saveSubject(subjectDto);
        return "redirect:/subjects";
    }

    @GetMapping("/edit/{id}")
    public String showEditSubjectForm(@PathVariable Long id, Model model) {
        Subjectdto subjectDto = subjectService.getSubjectById(id);
        if (subjectDto == null) {
            return "error/404"; // or some appropriate error page
        }
        model.addAttribute("subject", subjectDto);
        return "edit_subject";
    }

    @PostMapping("/edit/{id}")
    public String updateSubject(@PathVariable Long id, @Valid @ModelAttribute("subject") Subjectdto subjectDto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "edit_subject";
        }
        subjectDto.setId(id);
        subjectService.updateSubject(subjectDto);
        return "redirect:/subjects";
    }

    @GetMapping("/delete/{id}")
    public String deleteSubject(@PathVariable Long id) {
        subjectService.deleteSubjectById(id);
        return "redirect:/subjects";
    }

//    @GetMapping("/search")
//    public String searchSubjects(@RequestParam("keyword") String keyword, Model model) {
//        List<Subjectdto> subjects = subjectService.searchSubjects(keyword);
//        model.addAttribute("subjects", subjects);
//        return "subjects";
//    }
  

    @GetMapping("/{id}/registrations")
    public String getRegistrationsBySubject(@PathVariable Long id, Model model) {
        List<RegistrationDTO> registrations = registrationService.getRegistrationsBySubject(id);
        model.addAttribute("registrations", registrations);
        return "registrations_by_subject";
    }
}
