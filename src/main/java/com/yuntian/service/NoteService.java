package com.yuntian.service;

import com.yuntian.entity.Note;

import java.util.List;

public interface NoteService {
    /**
     * 分类列表
     * @return
     */
    List<Note> list();

    /**
     * 新增笔记
     * @param note
     */
    void insertNote(Note note);

    /**
     * 修改笔记
     * @param note
     */
    void updateNote(Note note);

    /**
     * 删除笔记
     * @param noteId
     */
    void deleteNote(Integer noteId);
}
