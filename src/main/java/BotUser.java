import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class BotUser extends User {
    public BotUser(String identifier) {
        super(identifier);
    }
}

