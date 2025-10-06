import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
public class RealUser extends User {
    private String firstName;
    private String lastName;
    private String email;

    public RealUser(String identifier, String firstName, String lastName, String email) {
        super(identifier);
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }
}
