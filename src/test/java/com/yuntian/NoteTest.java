package com.yuntian;

import com.yuntian.entity.Note;

import com.yuntian.service.Impl.NoteServiceImpl;
import org.springframework.boot.test.context.SpringBootTest;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

@SpringBootTest
public class NoteTest {

    @Autowired
    private NoteServiceImpl noteService;

    @Test
    void testList(){
        noteService.list();
    }

    @Test
    void testInsert(){
        Note note = new Note();
        note.setNoteTitle("测试标题");
        note.setNoteDetail("测试内容");
        noteService.insertNote(note);
    }

    @Test
    void testUpdate(){
        Note note = new Note();
        note.setNoteId(3);
        note.setNoteTitle("测试标题");
        note.setNoteDetail("测试内容111");
        noteService.updateNote(note);
    }
    @Test
    void testDelete(){
        noteService.deleteNote(3);
    }
}
