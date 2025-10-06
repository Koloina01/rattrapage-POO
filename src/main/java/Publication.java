import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Publication {
    private List<Message> messages;
    private User author;

    public String ShowAuthorPublications() {
        if (author instanceof RealUser) {
            return ((RealUser)author).getFirstName() + " " + ((RealUser) author).getLastName() + " " + ((RealUser) author).getEmail();
        }
        return author.getIdentifier();
    }
}