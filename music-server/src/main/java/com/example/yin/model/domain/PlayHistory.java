package com.example.yin.model.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.util.Date;

@Data
@TableName("play_history")
public class PlayHistory {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private Integer consumerId;
    private Integer songId;
    private Integer playTime;
    
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;
    
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;
}