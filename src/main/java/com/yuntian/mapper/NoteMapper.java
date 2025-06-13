package com.yuntian.mapper;

import com.yuntian.entity.Note;

import java.util.List;

public interface NoteMapper {
    List<Note> selectList();

    void insertNote(Note note);

    void updateNote(Note note);

    void deleteNote(Integer noteId);
}
