package entity;

public class Equipment {

    private final Long id;
    private String name;
    private String serialNumber;
    private Boolean active = true;
    private String location;

    public Equipment(Long id, String name, String serialNumber, String location ){
        if(id <= 0){
            throw new IllegalArgumentException("Id cannot be zero or negative.");
        }
        if(name.isEmpty()){
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if(serialNumber.isEmpty()){
            throw new IllegalArgumentException("SerialNumber cannot be empty");
        }
        if(location.isEmpty()){
            throw new IllegalArgumentException("Location cannot be empty");
        }
        this.id = id;
        this.name = name;
        this.serialNumber = serialNumber;
        this.location = location;
    }

     public void changeName(String name){
         if(name.isEmpty()){
             throw new IllegalArgumentException("Name cannot be empty.");
         }
         this.name = name;
     }

    public void changeLocation(String localtion){
        if(location.isEmpty()){
            throw new IllegalArgumentException("Location cannot be empty");
        }
        this.location = localtion;
    }

    public void deactive(){
        if(this.active != false){
            throw new IllegalStateException("Object is alreay false.");
        }
        this.active = false;
    }

    public Long getId(){ return this.id; }
    public String getName(){  return this.name; }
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
