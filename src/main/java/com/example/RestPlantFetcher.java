/*
* File: RestPlantFetcher.java
* Author: Lengyel István
* Copyright: 2026, Lengyel István
* Group: Szoft II/N
* Date: 2026-12-13
* Github: https://github.com/Bletox/Dolgozat_herba.git
* Licenc: MIT
*/

package com.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RestPlantFetcher implements PlantFetcher {

    // Ha a böngészőben más cím működik, itt írd át!
    private static final String API_URL = "http://localhost:8000/api/herbs";

    private static final Pattern ID = Pattern.compile("\"id\"\\s*:\\s*(\\d+)");
    private static final Pattern NAME = Pattern.compile("\"name\"\\s*:\\s*\"((?:[^\"\\\\]|\\\\.)*)\"");

    @Override
    public List<Plant> getPlants() throws Exception {
        HttpURLConnection connection = (HttpURLConnection) new URL(API_URL).openConnection();
        try {
            connection.setRequestMethod("GET");
            connection.setRequestProperty("Accept", "application/json");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(10000);

            int code = connection.getResponseCode();
            if (code != 200) {
                throw new Exception("A szerver hibakódot adott: " + code);
            }

            StringBuilder text = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    text.append(line);
                }
            }
            return parse(text.toString());
        } finally {
            connection.disconnect();
        }
    }

    // A lista legkülső objektumait olvassa be, a beágyazottakat kihagyja.
    private List<Plant> parse(String json) {
        List<Plant> plants = new ArrayList<>();
        int arrayStart = json.indexOf('[');
        if (arrayStart < 0) {
            return plants;
        }

        int depth = 0;
        int objStart = -1;
        boolean inString = false;

        for (int i = arrayStart + 1; i < json.length(); i++) {
            char c = json.charAt(i);

            if (inString) {
                if (c == '\\') {
                    i++;
                } else if (c == '"') {
                    inString = false;
                }
                continue;
            }

            if (c == '"') {
                inString = true;
            } else if (c == '{') {
                if (depth == 0) {
                    objStart = i;
                }
                depth++;
            } else if (c == '}') {
                depth--;
                if (depth == 0 && objStart >= 0) {
                    addPlant(plants, json.substring(objStart, i + 1));
                    objStart = -1;
                }
            } else if (c == ']' && depth == 0) {
                break;
            }
        }
        return plants;
    }

    private void addPlant(List<Plant> plants, String obj) {
        Matcher idMatcher = ID.matcher(obj);
        Matcher nameMatcher = NAME.matcher(obj);

        if (idMatcher.find() && nameMatcher.find()) {
            int id = Integer.parseInt(idMatcher.group(1));
            String name = nameMatcher.group(1)
                    .replace("\\\"", "\"")
                    .replace("\\\\", "\\");
            plants.add(new Plant(id, name));
        }
    }
}