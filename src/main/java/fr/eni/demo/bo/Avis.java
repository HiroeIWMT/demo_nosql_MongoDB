package fr.eni.demo.bo;

import fr.eni.demo.bo.clefcomposite.Cours;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.format.annotation.DateTimeFormat;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Document(collection = "reviews")
public class Avis {

    @Id
    private String id;

    @Field(name="pedagogical_note")
    private int notePedagogie;

    @Field(name="pedagogical_commentary")
    private String commentairePedagogie;

    @Field(name="course_note")
    private int noteCours;

    @Field(name="course_commentary")
    private String commentaireCours;

    //Association(c'est un avis d'un stagiaire)
    @Field(name="student")
    private Stagiaire stagiaire;

    //Association N:1
    @DocumentReference
    @Field(name="trainer_id")//du coup est ce que lui, c'est un doc ou pas ?on va voir Formateur class
    private Formateur formateur;

    //Association N:1
    @DBRef
    @Field("computer_course_id")
    private Cours cours;

}
