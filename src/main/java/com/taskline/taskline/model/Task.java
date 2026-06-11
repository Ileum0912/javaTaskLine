package com.taskline.taskline.model;

import com.taskline.taskline.enums.Status;
import com.taskline.taskline.enums.Priority;

//"업무" 객체 클래스
public class Task {
    private String title;               //업무 제목
    private String manager;             //담당자 이름

    private Status status;              //업무 진행 상태
    private Priority priority;          //업무 우선 순위

    //그냥 생성자임
    public Task(String title, String manager,
                Status status, Priority priority){

        this.title = title;
        this.manager = manager;
        this.status = status;
        this.priority = priority;
    }

    //업무 정보 출력 부분
    public void showInfo() {
        System.out.println("제목 : " + title);
        System.out.println("담당자 : " + manager);
        System.out.println("상태 : " + status);
        System.out.println("우선순위 : " + priority);
    }
    public void showTitle(){
        System.out.println(title);
    }

    //업무 상태 변경
    public void setStatus(Status status){
        this.status = status;
    }

    //업무 상태 반환
    public Status getStatus(){
        return status;
    }

    //제목 수정
    public void setTitle(String title){
        this.title = title;
    }

    //담당자 변경
    public void setManager(String manager){
        this.manager = manager;
    }

    //우선순위 변경
    public void setPriority(Priority priority){
        this.priority = priority;
    }

    //업무 제목 반환
    public String getTitle(){
        return title;
    }

    //담당자 반환
    public String getManager(){
        return manager;
    }

    //아마 더 추가사항 없을듯?
}
