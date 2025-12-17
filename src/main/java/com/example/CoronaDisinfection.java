package com.example;

public class CoronaDisinfection {

    private Announcer announcer = ObjectFactory.getInstance().createObject(Announcer.class);
    private Policeman policeman = ObjectFactory.getInstance().createObject(Policeman.class);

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
