package com.matheusmendes.atleticahub.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "organizer")
@Builder
@Entity
public class Organizer {
    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    private Integer id;

    @Column(name = "name")
    private String name;

    @Column(name = "atletica")
    private String atletica;

    @Column(name = "email", unique = true)
    private String email;


}
