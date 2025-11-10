package spring.tparchitectureetudiants.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import spring.tparchitectureetudiants.enums.Genre;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "etudiants")
public class Etudiant {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    Long id;
    @Column(name = "nom_etudiant" , nullable = false)
    String nom;
    @Column(name = "prenom_etudiat")
    String prenom;
    @Enumerated(EnumType.STRING)
    Genre genre;
    @ManyToOne
    @JoinColumn(name = "centre_id")
    Centre centre;



}
