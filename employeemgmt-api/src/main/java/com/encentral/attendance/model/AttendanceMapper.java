package com.encentral.attendance.model;

import com.attendancemgmt.entities.Attendance;

import java.util.ArrayList;
import java.util.List;

public class AttendanceMapper {

    public AttendanceResponse toDto(Attendance attendance) {
        return new AttendanceResponse(
                attendance.getId(),
                attendance.getUser().getEmail(),
                attendance.getUser().getFirstName() + " " + attendance.getUser().getLastName(),
                attendance.getAttendanceDate(),
                attendance.getMarkedAt()
        );

    }

    public List<AttendanceResponse> toDtoList(List<Attendance> attendances) {
        List<AttendanceResponse> attendanceResponses = new ArrayList<>();
        for (Attendance attendance: attendances) {
            attendanceResponses.add(toDto(attendance));
        }

        return attendanceResponses;
    }
}
