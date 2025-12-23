package restApi.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class MovieDto {
    private int id;

    private String title;

    private String genre;

    private int duration;

    private int rating;

    private String description;
}
