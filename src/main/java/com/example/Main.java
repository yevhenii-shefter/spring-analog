package com.example;

public class Main {

    public static void main(String[] args) {
        CoronaDisinfection coronaDisinfector = new CoronaDisinfection();
        coronaDisinfector.start(new Room());
    }
}
