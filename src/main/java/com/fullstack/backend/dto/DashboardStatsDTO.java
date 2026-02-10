package com.fullstack.backend.dto;

public class DashboardStatsDTO {

    private long students;
    private long teachers;
    private long courses;
    private long users;

    public DashboardStatsDTO(long students, long teachers, long courses, long users) {
        this.students = students;
        this.teachers = teachers;
        this.courses = courses;
        this.users = users;
    }

    public long getStudents() { return students; }
    public long getTeachers() { return teachers; }
    public long getCourses() { return courses; }
    public long getUsers() { return users; }
}
