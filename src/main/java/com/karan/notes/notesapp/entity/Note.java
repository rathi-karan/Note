package com.karan.notes.notesapp.entity;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name="notes")
@Getter
@Setter
public class Note {


    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Column(nullable = false)
    private boolean trashed = false;

    @Column(nullable = false)
    private boolean archived = false;

    @Column(nullable = false)
    private boolean pinned = false;

    @Column(nullable = false)
    private boolean favorite = false;

    @Column(nullable = false)
    private boolean shared = false;

    @Column(unique = true)
    private String shareToken;

    @ManyToOne
    @JoinColumn(name ="owner_id", nullable = false)
    private User owner;

    @CreationTimestamp
    @Column(updatable = false, nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;



}
