package com.example;

public class CoronaDisinfection {

    private Announcer announcer = ObjectFactory.getInstance().createObject(Announcer.class);
    private Policeman policeman = ObjectFactory.getInstance().createObject(Policeman.class);

    public void start(Room room) {
        announcer.announce("Starting disinfection! Everyone please leave the room!");
        policeman.makePeopleLeaveRoom();
        disinfect(room);
        announcer.announce("Everyone can go back to the room!");
    }

    public void disinfect(Room room) {
        System.out.println("Disinfecting!...");
    }
}
