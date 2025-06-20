package com.yuntian.mapper;

import com.yuntian.entity.Note;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface NoteMapper {
    List<Note> selectList();

    void insertNote(Note note);

    void updateNote(Note note);

    void deleteNote(Integer noteId);
}
