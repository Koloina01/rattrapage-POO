import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Message {
    private String text;
    private LocalDateTime sendAt;
    private boolean isConfidential;
    private boolean isRealUserOrBot;
}
