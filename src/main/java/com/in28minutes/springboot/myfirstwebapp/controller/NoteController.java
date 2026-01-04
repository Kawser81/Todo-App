package com.in28minutes.springboot.myfirstwebapp.controller;

import com.in28minutes.springboot.myfirstwebapp.model.NotesInfo;
import com.in28minutes.springboot.myfirstwebapp.service.NotesService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/notes")
public class NoteController {
    @Autowired
    private NotesService notesService;

    @GetMapping
    public String listNotes(Model model, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }
        List<NotesInfo> notes = notesService.getNotesByUser(userId);
        model.addAttribute("notes", notes);
        model.addAttribute("username", session.getAttribute("username"));
        return "notes";
    }

    @GetMapping("/new")
    public String newNote(Model model, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) return "redirect:/login";
        model.addAttribute("notesInfo", new NotesInfo());
        model.addAttribute("isEdit", false);
        return "note-form";
    }

    @PostMapping("/new")
    public String createNote(@ModelAttribute NotesInfo notesInfo, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) return "redirect:/login";
        notesService.createNote(notesInfo, userId);
        return "redirect:/notes";
    }

    @GetMapping("/edit/{id}")
    public String editNote(@PathVariable Long id, Model model, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) return "redirect:/login";
        NotesInfo notesInfo = notesService.getNoteByIdAndUser(id, userId)
                .orElseThrow(() -> new RuntimeException("Note not found"));
        model.addAttribute("notesInfo", notesInfo);
        model.addAttribute("isEdit", true);
        return "note-form";
    }

    @PostMapping("/update/{id}")
    public String updateNote(@PathVariable Long id, @ModelAttribute NotesInfo notesInfo, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) return "redirect:/login";
        notesService.updateNote(id, notesInfo, userId);
        return "redirect:/notes";
    }

//    @GetMapping("/delete/{id}")
//    public String deleteNote(@PathVariable Long id, HttpSession session) {
//        Long userId = (Long) session.getAttribute("userId");
//        if (userId == null) return "redirect:/login";
//        notesService.deleteNote(id, userId);
//        return "redirect:/notes";
//    }

    @GetMapping("/delete/{id}")
    public String deleteNote(@PathVariable Long id, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) return "redirect:/login";
        try {
            notesService.deleteNote(id, userId);
        } catch (RuntimeException e) {
            // Silently ignore if note not found or unauthorized - no action needed
        }
        return "redirect:/notes";
    }

}