package com.pack.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "user_activity")
@Data
public class Activity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @ElementCollection
    @CollectionTable(
            name = "user_search_history",
            joinColumns = @JoinColumn(name = "activity_id")
    )
    @Column(name = "search_term")
    private List<String> searchHistory;

    @Column(nullable = false, updatable = false)
    private LocalDateTime timeStamp;

    @PrePersist
    protected void onCreate() {
        this.timeStamp = LocalDateTime.now();
    }
}
