/*
* File: PlantFetcher.java
* Author: Lengyel István
* Copyright: 2026, Lengyel István
* Group: Szoft II/N
* Date: 2026-12-13
* Github: https://github.com/Bletox/Dolgozat_herba.git
* Licenc: MIT
*/

package com.example;

import java.util.List;

public interface PlantFetcher {
    List<Plant> getPlants() throws Exception;
}