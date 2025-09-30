package net.engineeringdigest.jourNalApp.repositoryu;
import net.engineeringdigest.jourNalApp.Entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JornalEntryRepo extends MongoRepository<JournalEntry, ObjectId> {

}
