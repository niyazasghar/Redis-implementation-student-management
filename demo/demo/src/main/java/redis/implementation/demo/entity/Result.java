package redis.implementation.demo.entity;


import java.io.Serializable;

public class Result implements Serializable {
    private String marks;

    private String grade;
    public Result() {
    }

    public Result(String grade, String marks) {
        this.grade = grade;
        this.marks = marks;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getMarks() {
        return marks;
    }

    public void setMarks(String marks) {
        this.marks = marks;
    }


}
