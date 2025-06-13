package com.yuntian.service.Impl;


import com.yuntian.entity.Note;
import com.yuntian.mapper.NoteMapper;
import com.yuntian.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NoteServiceImpl implements NoteService {

    @Autowired
    private NoteMapper noteMapper;

    //分类列表 todo 分页查询
    public List<Note> list(){
        return noteMapper.selectList();

    }

    public void insertNote(Note note){
        note.setNoteCreate(LocalDateTime.now());
        noteMapper.insertNote(note);
    }

    public void updateNote(Note note){
        note.setNoteUpdate(LocalDateTime.now());
        noteMapper.updateNote(note);
    }

    public void deleteNote(Integer noteId){
        noteMapper.deleteNote(noteId);
    }

}
