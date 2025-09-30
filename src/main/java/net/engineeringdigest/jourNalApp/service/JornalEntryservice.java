package net.engineeringdigest.jourNalApp.service;

import net.engineeringdigest.jourNalApp.Entity.JournalEntry;
import net.engineeringdigest.jourNalApp.Entity.Users;
import net.engineeringdigest.jourNalApp.repositoryu.JornalEntryRepo;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Component
public class JornalEntryservice {
    @Autowired
    private JornalEntryRepo jornalEntryRepo;
    @Autowired
    private UserService userService;
    public List<JournalEntry> getAll(){
        return jornalEntryRepo.findAll();
    }
    @Transactional
    public JournalEntry saveEntry(JournalEntry journalEntry, String Username){
        Users user=userService.findByUserName(Username);
        journalEntry.setDate(LocalDateTime.now());
        JournalEntry saved=jornalEntryRepo.save(journalEntry);
        user.getJournal().add(saved);

        userService.saveuser(user);

        return saved;
    }
    public void saveEntry(JournalEntry journalEntry){
        jornalEntryRepo.save(journalEntry);
    }

    public Optional<JournalEntry> findById(ObjectId id){
        return jornalEntryRepo.findById(id);
    }
    @Transactional
    public boolean deleteById(ObjectId id, String userName) {
        boolean b = false;
        try {
            Users user = userService.findByUserName(userName);

            // FIXED: Use string comparison instead of ObjectId.equals()
            String targetId = id.toString();
            System.out.println("Looking for ID string: " + targetId);

            b = user.getJournal().removeIf(x -> {
                String entryId = x.getId().toString();
                boolean matches = entryId.equals(targetId);
                System.out.println("Comparing strings: '" + entryId + "' with '" + targetId + "' = " + matches);
                return matches;
            });

            System.out.println("Removal successful: " + b);

            if (b) {
                userService.saveuser(user);
                jornalEntryRepo.deleteById(id);
            }
        } catch (Exception e) {
            System.out.println("Error in deleteById: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Runtime error ok plz", e);
        }
        return b;
    }






    public List<JournalEntry> findByUserName(String userName) {
        Users user = userService.findByUserName(userName);
        return user != null ? user.getJournal() : Collections.emptyList();
    }

}
