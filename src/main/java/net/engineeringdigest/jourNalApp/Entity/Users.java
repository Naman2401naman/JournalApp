package net.engineeringdigest.jourNalApp.Entity;

import lombok.Builder;
import lombok.Data;
import lombok.NonNull;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document("users")   // better: use collection name without slash
@Data
@Builder
public class Users {
    @Id
    private ObjectId id;

    @Indexed(unique = true)
    @NonNull
    private String userName;   // changed to camelCase

    @NonNull
    private String password;

    @DBRef
    private List<JournalEntry> journal = new ArrayList<>();
    private List<String> roles;
}
