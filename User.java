package Crude.app.CRUD.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("User")
public class User {

    @Id
    private String id;

    private String Name;

    private String Occupation;

    public  User(){

    }

    public User(String Name, String Occupation){
        this.Name = Name;
        this.Occupation = Occupation;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getOccupation() {
        return Occupation;
    }

    public void setOccupation(String occupation) {
        Occupation = occupation;
    }
}
