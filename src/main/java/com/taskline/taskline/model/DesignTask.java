package com.taskline.taskline.model;

import com.taskline.taskline.enums.Priority;
import com.taskline.taskline.enums.Status;

public class DesignTask extends Task {
    public DesignTask(String title,
                   String manager,
                   Status status,
                   Priority priority) {

        //부모(Task) 생성자 호출하는 거
        super(title, manager, status, priority);
    }
}
