package com.example;

public class CoronaDesinfector {

    private Announcer announcer = new ConsoleAnnouncer();
    private Policeman policeman = new PolicemanImpl();

    public void start(Room room) {
        announcer.announce("Начинаем дезинфекцию, всем покинуть помещение!");
        policeman.makePeopleLeaveRoom();
        desinfect(room);
        announcer.announce("Можете зайти обратно!");
    }

    public void desinfect(Room room) {
        System.out.println("Дезинфецируем...");
    }
}
