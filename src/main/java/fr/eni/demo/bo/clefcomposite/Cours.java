package fr.eni.demo.bo.clefcomposite;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Document(collection = "computer_course")
public class Cours {
    @Id
    private CoursId id;

    @Field(name="title")
    private String titre;

    @Field(name="duration")
    private int duree;
}
