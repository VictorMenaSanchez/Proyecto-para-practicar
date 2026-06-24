/*
package com.victor.apicurso.Models;

public class MovieModel {

    private String id;
    private String name;
    private int runningTime;

    private boolean isRented;

    public MovieModel() {
    }

    public MovieModel(String id, String name, int runningTime) {
        this.id = id;
        this.name = name;
        this.runningTime = runningTime;
        this.isRented = false;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRunningTime() {
        return runningTime;
    }

    public void setRunningTime(int runningTime) {
        this.runningTime = runningTime;
    }

    public boolean isRented() {
        return isRented;
    }

    public void setRented(boolean rented) {
        isRented = rented;
    }
}
*/
package com.victor.apicurso.Models;

public class MovieModel {

    private String id;
    private String name;
    private int runningTime;

    private boolean available;

    public MovieModel() {
    }

    public MovieModel(String id, String name, int runningTime) {
        this.id = id;
        this.name = name;
        this.runningTime = runningTime;
        this.available = true;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getRunningTime() {
        return runningTime;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRunningTime(int runningTime) {
        this.runningTime = runningTime;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}