package com.example;

public class CoronaDisinfection {

    private Announcer announcer = new ConsoleAnnouncer();
    private Policeman policeman = new PolicemanImpl();

    public void start(Room room) {
        announcer.announce("Начинаем дезинфекцию, всем покинуть помещение!");
        policeman.makePeopleLeaveRoom();
        disinfect(room);
        announcer.announce("Можете зайти обратно!");
    }

    public void disinfect(Room room) {
        System.out.println("Дезинфецируем...");
    }
}
