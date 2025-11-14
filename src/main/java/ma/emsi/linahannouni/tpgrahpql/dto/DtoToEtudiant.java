package ma.emsi.linahannouni.tpgrahpql.dto;

import ma.emsi.linahannouni.tpgrahpql.Genre;

public record EtudiantDTO (
        String nom,
        String prenom,
        Genre genre,
        Long centreId
){ }
