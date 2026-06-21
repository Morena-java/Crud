package Crude.app.CRUD.respository;

import Crude.app.CRUD.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepo extends MongoRepository<User, String> {

}
