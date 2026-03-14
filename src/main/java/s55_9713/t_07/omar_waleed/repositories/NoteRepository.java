package s55_9713.t_07.omar_waleed.repositories;

import s55_9713.t_07.omar_waleed.models.Note;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
public class NoteRepository {

    private List<Note> notes;
    private java.io.File jsonFile;

    public NoteRepository() {
        InputStream inputStream = getClass().getResourceAsStream("/notes.json");

        if (inputStream == null) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Unable to read notes.json");
        }

        try {
            this.jsonFile = new java.io.File(getClass().getResource("/notes.json").toURI());
        } catch (Exception e) {
            this.jsonFile = new java.io.File("/data/notes.json");
        }

        ObjectMapper objectMapper = new ObjectMapper();
        this.notes = objectMapper.readValue(inputStream, new TypeReference<List<Note>>() {});
    }

    public List<Note> findAll() {
        return notes;
    }

    public Optional<Note> findById(String id) {
        return notes.stream().filter(n -> n.getId().equals(id)).findFirst();
    }

    public List<Note> findByUserId(String userId) {
        return notes.stream().filter(n -> n.getUserId().equals(userId)).collect(Collectors.toList());
    }

    public Note save(Note note) {
        note.setId(UUID.randomUUID().toString());
        notes.add(note);
        new ObjectMapper().writeValue(jsonFile, notes);
        return note;
    }

    public Optional<Note> update(String id, Note updated) {
        Optional<Note> existingNote = findById(id);
        if (existingNote.isPresent()) {
            Note note = existingNote.get();
            note.setTitle(updated.getTitle());
            note.setContent(updated.getContent());
            note.setUserId(updated.getUserId());
            new ObjectMapper().writeValue(jsonFile, notes);
            return Optional.of(note);
        }
        return Optional.empty();
    }

    public boolean deleteById(String id) {
        boolean removed = notes.removeIf(n -> n.getId().equals(id));
        if (removed) {
            new ObjectMapper().writeValue(jsonFile, notes);
        }
        return removed;
    }
}
