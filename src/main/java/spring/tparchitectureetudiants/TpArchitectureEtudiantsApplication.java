package spring.tparchitectureetudiants;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import spring.tparchitectureetudiants.enums.Genre;
import spring.tparchitectureetudiants.model.Centre;
import spring.tparchitectureetudiants.model.Etudiant;
import spring.tparchitectureetudiants.repositories.CentreRepository;
import spring.tparchitectureetudiants.repositories.EtudiantRepository;

@SpringBootApplication
public class TpArchitectureEtudiantsApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(TpArchitectureEtudiantsApplication.class, args);
    }

    @Autowired
    EtudiantRepository etudiantRepository;
    @Autowired
    CentreRepository centreRepository;

    @Override
    public void run(String... args) throws Exception {


        Centre c1 = Centre.builder()
                .nom_centre("Roudani")
                .adresse("Casablanca")
                .build();
        centreRepository.save(c1);

        Centre c2 = Centre.builder()
                .nom_centre("Maarif")
                .adresse("Casablanca")
                .build();
        centreRepository.save(c2);

        Centre c3 = Centre.builder()
                .nom_centre("Oranger")
                .adresse("Casablanca")
                .build();
        centreRepository.save(c3);

        Etudiant e1 = Etudiant.builder()
                .nom("Meftah")
                .prenom("Omar")
                .genre(Genre.Homme)
                .centre(c1)
                .build();
        etudiantRepository.save(e1);

        Etudiant e2 = Etudiant.builder()
                .nom("Boulif")
                .prenom("Badr")
                .genre(Genre.Femme)
                .centre(c2)
                .build();
        etudiantRepository.save(e2);

        Etudiant e3 = Etudiant.builder()
                .nom("Lazrek")
                .prenom("Othmane")
                .genre(Genre.Homme_o_Nes)
                .centre(c3)
                .build();
        etudiantRepository.save(e3);

    }
}
