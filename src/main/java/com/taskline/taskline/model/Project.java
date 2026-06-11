package com.taskline.taskline.model;

import com.taskline.taskline.enums.Status;

import java.util.ArrayList;

//"프로젝트" 클래스
public class Project {
    private ArrayList<Task> tasks;                  //업무들을 저장하는 리스트

    //딱 봐도 생성자
    public Project() {
        tasks = new ArrayList<>();
    }

    //업무 추가 함수
    public void addTask(Task task){
        tasks.add(task);
    }

    //전체 업무 출력
    public void showTasks() {
        for (Task task : tasks){

            task.showInfo();
            System.out.println();
        }
    }

    //프로젝트 진행률 출력 함수
    public void showProgress(){

        int doneCount = 0;          //완료된 업무
        double progress = 0.0;
        //완료된 업무 갯수 계산
        for(Task task : tasks){
            if(task.getStatus() == Status.DONE){
                doneCount++;
            }
        }

        //진행률 계산
        if(!tasks.isEmpty()) {          //예외처리(tasks가 없을 때 제외)
            progress = (double) doneCount / tasks.size() * 100;
        }
        else {
            System.out.println("업무가 없습니다.");
            System.out.println();
            return;
        }

        System.out.println("진행률 : " + progress + "%");
        System.out.println();
    }

    //업무 삭제 함수
    public void removeTask(Task task){
        tasks.remove(task);
    }


    //제목으로 검색 기능
    public Task findTask(String title){
        for(Task task : tasks){
            if(task.getTitle().equals(title)){
                return task;
            }
        }
        return null;
    }


    //진행 전 업무들 보기
    public ArrayList<Task> getTodoTasks(){
        ArrayList<Task> todoTasks = new ArrayList<>();
        for(Task task : tasks){
            if(task.getStatus() == Status.TODO){
                todoTasks.add(task);
            }
        }
        if(todoTasks.isEmpty()){
            System.out.println("해당 사항이 없습니다.");
        }
        return todoTasks;
    }
    //TODO 업무 출력
    public void showTodoTasks() {
        System.out.println("[TODO 업무 리스트]");
        ArrayList<Task> todoList = getTodoTasks();      //todo 업무 리스트 가져오기
        for(Task task : todoList){
            task.showTitle();                  //todo 업무 출력
            System.out.println();
        }
    }
    //진행 중 업무들 보기
    public ArrayList<Task> getInProTasks(){
        ArrayList<Task> InProTasks = new ArrayList<>();
        for(Task task : tasks){
            if(task.getStatus() == Status.IN_PROGRESS){
                InProTasks.add(task);
            }
        }
        if(InProTasks.isEmpty()) {
            System.out.println("해당 사항이 없습니다.");
        }
        return InProTasks;
    }
    //InProgress 업무 출력
    public void showInProTasks() {
        ArrayList<Task> InProList = getInProTasks();
        System.out.println("[IN-PROGRESS 업무 리스트]");
        for(Task task : InProList){
            task.showTitle();
            System.out.println();
        }
    }
    //진행 완료 업무들 보기
    public ArrayList<Task> getDoneTasks(){
        ArrayList<Task> DoneTasks = new ArrayList<>();
        for(Task task : tasks){
            if(task.getStatus() == Status.DONE){
                DoneTasks.add(task);
            }
        }
        if(DoneTasks.isEmpty()) {
            System.out.println("해당 사항이 없습니다.");
        }
        return DoneTasks;
    }
    //DONE 업무 출력
    public void showDoneTasks() {
        ArrayList<Task> DoneList = getDoneTasks();
        System.out.println("[DONE 업무 리스트]");
        for (Task task : DoneList) {
            task.showTitle();
            System.out.println();
        }
    }

    //구현 된 사항(추가, 수정, 출력, 진행룰, 삭제, 검색, 제목 변환 Status관련 업무 출력)
    //추가예정 사항()
}
