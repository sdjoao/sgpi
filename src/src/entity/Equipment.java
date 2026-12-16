package entity;

public class Equipment {

    private Long id;
    private String name;
    private String serialNumber;
    private Boolean active;
    private String location;

    public Long getId(){
        return this.id;
    }

    public String getName(){
        return this.name;
    }

    public String getSerialNumber(){
        return this.serialNumber;
    }

    public Boolean isActive(){
        return this.active;
    }

    public String getLocation() {
        return this.location;
    }
}
