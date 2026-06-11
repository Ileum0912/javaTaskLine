package com.taskline.taskline.model;

import com.taskline.taskline.enums.Priority;
import com.taskline.taskline.enums.Status;

//버그 수정 업무 클래스
public class BugTask extends Task {
    private int severity;                   //버그 심각도? 뭐라해야되지 발견된 버그?로 일단 함

    //얘도 상속해서 만드는 생성자
    public BugTask(String title,
                   String manager,
                   Status status,
                   Priority priority,
                   int severity) {

        //부모(Task) 생성자 호출하는 거
        super(title, manager, status, priority);

        this.severity = severity;
    }
}