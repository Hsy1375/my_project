package com.tomato.medicalCore.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.tomato.medicalCore.entity.Appointment;

public interface AppointmentService extends IService<Appointment> {

    Appointment getOne(Appointment appointment);
}
