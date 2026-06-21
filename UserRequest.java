package Crude.app.CRUD.resource;

public class UserRequest {

    private String Name;

    private String Address;

    public UserRequest(){
    }

    public UserRequest(String Name, String Address ){
        this.Name = Name;
        this.Address = Address;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String address) {
        Address = address;
    }
}
