package fr.eni.demo.bo.clefcomposite;

import lombok.*;
import org.springframework.data.mongodb.core.mapping.Field;

import java.io.Serializable;

//POJO
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@ToString
@Builder
public class CoursId implements Serializable {
    private static final long serialVersionUID = 1L;

    private String reference;

    @Field(name="computer_science_course")
    private String filiere;
}
