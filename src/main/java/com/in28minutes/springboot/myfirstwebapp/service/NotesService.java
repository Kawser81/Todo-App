package com.in28minutes.springboot.myfirstwebapp.service;

import com.in28minutes.springboot.myfirstwebapp.domain.Notes;
import com.in28minutes.springboot.myfirstwebapp.model.NotesInfo;
import com.in28minutes.springboot.myfirstwebapp.repository.NoteRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class NotesService {
    @Autowired
    private NoteRepository noteRepository;

    public List<NotesInfo> getNotesByUser(Long userId) {
        return noteRepository.findByUserId(userId).stream()
                .map(note -> new NotesInfo(note.getId(), note.getTitle(), note.getContent()))
                .collect(Collectors.toList());
    }

    public NotesInfo createNote(NotesInfo notesInfo, Long userId) {
        Notes note = new Notes(null, notesInfo.getTitle(), notesInfo.getContent(), userId);
        note = noteRepository.save(note);
        return new NotesInfo(note.getId(), note.getTitle(), note.getContent());
    }

    public Optional<NotesInfo> getNoteByIdAndUser(Long id, Long userId) {
        return noteRepository.findByIdAndUserId(id, userId)
                .map(note -> new NotesInfo(note.getId(), note.getTitle(), note.getContent()));
    }

    public NotesInfo updateNote(Long id, NotesInfo notesInfo, Long userId) {
        Optional<Notes> optionalNote = noteRepository.findByIdAndUserId(id, userId);
        if (optionalNote.isEmpty()) {
            throw new RuntimeException("Note not found");
        }
        Notes note = optionalNote.get();
        note.setTitle(notesInfo.getTitle());
        note.setContent(notesInfo.getContent());
        note = noteRepository.save(note);
        return new NotesInfo(note.getId(), note.getTitle(), note.getContent());
    }

//    public void deleteNote(Long id, Long userId) {
//        Optional<Notes> optionalNote = noteRepository.findByIdAndUserId(id, userId);
//        if (optionalNote.isEmpty()) {
//            throw new RuntimeException("Note not found");
//        }
//        noteRepository.deleteByIdAndUserId(id, userId);
//    }

    @Transactional
    public void deleteNote(Long id, Long userId) {
        Optional<Notes> optionalNote = noteRepository.findByIdAndUserId(id, userId);
        if (optionalNote.isEmpty()) {
            throw new RuntimeException("Note not found");
        }
        noteRepository.delete(optionalNote.get());  // Use built-in delete(entity)
    }

}