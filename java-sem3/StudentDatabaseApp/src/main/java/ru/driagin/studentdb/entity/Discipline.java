package ru.driagin.studentdb.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "disciplines")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Discipline {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 80, nullable = false)
    private String name;

    @Column(nullable = false)
    private int hours;

    public Discipline(String name, int hours) {
        update(name, hours);
    }

    public void update(String name, int hours) {
        this.name = name;
        this.hours = hours;
    }
}
