package com.example;

import java.sql.SQLOutput;

public class PolicemanImpl implements Policeman {

    @Override
    public void makePeopleLeaveRoom() {
        System.out.println("Полицейский выводит людей из комнаты");
    }
}
