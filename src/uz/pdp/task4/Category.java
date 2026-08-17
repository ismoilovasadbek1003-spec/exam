package uz.pdp.task4;

import java.io.Serializable;

public class Category implements Serializable {
    private int id;
    private String name;
    private Serializable serialVersionUID;

    public Category(int id, String name, Serializable serialVersionUID) {
        this.id = id;
        this.name = name;
        this.serialVersionUID = serialVersionUID;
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
