package com.yuntian.mapper;

import com.github.pagehelper.Page;
import com.yuntian.Dto.NotePageQueryDto;
import com.yuntian.entity.Note;
import com.yuntian.result.PageResult;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface NoteMapper {
    Page<Note> selectList(NotePageQueryDto notePageQueryDto);

    void insertNote(Note note);

    void updateNote(Note note);

    void deleteNote(Integer noteId);
}
