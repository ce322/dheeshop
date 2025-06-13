package com.yuntian.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class Note {
    private Integer noteId;
    private String noteTitle;
    private String noteDetail;
    private LocalDateTime noteCreate;
    private LocalDateTime noteUpdate;

    private Long userId;
}
