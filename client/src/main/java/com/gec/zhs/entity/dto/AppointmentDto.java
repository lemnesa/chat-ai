package com.gec.zhs.entity.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.gec.zhs.utils.LangChainDateDeserializer;
import lombok.Data;

import java.util.Date;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-26
 * @description
 */
@Data
public class AppointmentDto {
    /**
     *
     */

    private Long id;

    /**
     *
     */
    private String username;

    /**
     *
     */
    private String idCard;

    /**
     *
     */
    private String department;

    /**
     *
     */
    private String date;

    /**
     *
     */
    private String time;

    /**
     *
     */
    private String doctorName;

    /**
     *
     */
    private Integer isDeleted;

    /**
     *
     */
    @JsonDeserialize(using = LangChainDateDeserializer.class)
    private Date createTime;

    /**
     *
     */
    @JsonDeserialize(using = LangChainDateDeserializer.class)
    private Date updateTime;


    private static final long serialVersionUID = 1L;
}
