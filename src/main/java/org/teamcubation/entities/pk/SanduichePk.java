package org.teamcubation.entities.pk;

public class SanduichePk {

    private Integer id;

    private String name;

    public SanduichePk(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public SanduichePk() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

