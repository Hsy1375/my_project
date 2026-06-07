package com.tomato.medicalCore.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("fanqie")
public class Appointment {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String username;
    @TableField("id_card")
    private String idCard;
    private String department;
    @TableField("`date`")
    private String date;
    @TableField("`time`")
    private String time;
    @TableField("doctor_name")
    private String doctorName;
}
