package fr.eni.demo.bo.clefcomposite;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

@EqualsAndHashCode(of={"reference", "filiere"})
@ToString
@Document(collection = "computer_course")
public class Cours {
    @Id
    private String reference;

    @Field(name="computer_science_course")
    private String filiere;

    @Field(name="title")
    private String titre;

    @Field(name="duration")
    private int duree;
}
