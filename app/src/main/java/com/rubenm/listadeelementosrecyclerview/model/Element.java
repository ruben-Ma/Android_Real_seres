package com.rubenm.listadeelementosrecyclerview.model;

// Asegúrate de tener el package correcto de tu clase MyApp
import com.rubenm.listadeelementosrecyclerview.app.MyApp;

import io.realm.RealmObject;
import io.realm.annotations.PrimaryKey;

public class Element extends RealmObject {

    @PrimaryKey
    private int id;
    private String name;
    private int imageResId;

    // Realm requiere un constructor público vacío
    public Element() {
    }

    // Constructor para crear nuevos objetos
    public Element(String name, int imageResId) {
        // Usamos el AtomicInteger de MyApp para el ID
        this.id = MyApp.elementId.incrementAndGet();
        this.name = name;
        this.imageResId = imageResId;
    }

    //  Getters y Setter

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getImageResId() {
        return imageResId;
    }

    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }
}