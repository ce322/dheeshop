package com.yuntian.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotePageQueryDto implements Serializable {

    //页码
    private int page;

    //每页记录数
    private int pageSize;

    private Integer noteId;
    private String noteTitle;
    private String noteDetail;
    private LocalDateTime noteCreate;
    private LocalDateTime noteUpdate;

    private Long userId;
}
