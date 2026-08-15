package com.karan.notes.notesapp.repository;

import com.karan.notes.notesapp.entity.Note;
import com.karan.notes.notesapp.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.swing.text.html.Option;
import java.util.Optional;
import java.util.UUID;

public interface NoteRepository extends JpaRepository<Note, UUID> {

    Page<Note> findByOwnerIdAndTrashedFalse(UUID ownerId,
                                            Pageable pageable);

    Optional<Note> findByIdAndOwnerId(UUID id, UUID ownerId);

    Page<Note> findByOwnerIdAndTrashedTrue(UUID ownerId, Pageable pageable);


    Page<Note> findByOwnerIdAndTrashedFalseAndTitleContainingIgnoreCase(UUID ownerId,String title, Pageable pageable);

    Page<Note> findByOwnerIdAndTrashedFalseAndContentContainingIgnoreCase(UUID ownerId,String content, Pageable pageable);


    Optional<Note> findByShareTokenAndSharedTrue(String shareToken);

    UUID owner(User owner);
}
