package net.engineeringdigest.jourNalApp.repositoryu;

import net.engineeringdigest.jourNalApp.Entity.Users;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

    public interface userRepo extends MongoRepository<Users, ObjectId> {
        Users findByUserName(String userName);

        void deleteByUserName(String userName);
    }

