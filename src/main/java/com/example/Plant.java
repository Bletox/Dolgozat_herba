/*
* File: Plant.java
* Author: Lengyel István
* Copyright: 2026, Lengyel István
* Group: Szoft II/N
* Date: 2026-12-13
* Github: https://github.com/Bletox/Dolgozat_herba.git
* Licenc: MIT
*/

package com.example;

public class Plant {
    private int id;
    private String name;

    public Plant() {
    }

    public Plant(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}