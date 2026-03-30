package com.example.lr_2_1;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;

public class Recipe implements Serializable  {
    private String name; //Название рецепта
    private String cuisine; //Кухня
    private String type; //Тип блюда
    private List<String> ingredients; //Ингредиенты
    private ArrayList<String> steps; //Шаги
    private int picture; //Картинка. !!!Сделать из числа какртинку!!!
    private int SoundRep;
    public Recipe(String name, String cuisine, String type, List<String> ingredient,
                  ArrayList<String> steps, int picture, int SoundRep){
        this.name=name;
        this.cuisine=cuisine;
        this.type=type;
        this.ingredients=ingredient;
        this.steps=steps;
        this.picture=picture;
        this.SoundRep=SoundRep;
    }
    public String getName() {
        return name;
    }

    public String getCuisine() {

        return cuisine;
    }

    public String getType() {
        return type;
    }

    public List<String> getIngredients() {
        return ingredients;
    }

    public ArrayList<String> getSteps() {
        return steps;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCuisine(String cuisine) {

        this.cuisine = cuisine;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setIngredients(List<String> ingredients) {
        this.ingredients = ingredients;
    }

    public void setSteps(ArrayList<String> steps) {
        this.steps = steps;
    }

    public Integer getPicture() {
        return picture;
    }

    public void setPicture(Integer picture) {
        this.picture = picture;
    }

    public int getSoundRep() {
        return SoundRep;
    }

    public void setPicture(int picture) {
        this.picture = picture;
    }

    public void setSoundRep(int soundRep) {
        SoundRep = soundRep;
    }
}
