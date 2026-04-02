package me.spark.springDeveloper;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    public void changeName(String name, String email) {
        this.name = name;
        this.email = email;
    }
    public Member(String name, String email) {
        this.name = name;
        this.email = email;
    }
}