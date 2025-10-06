import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import com.examrattrapage.*;
import static org.junit.jupiter.api.Assertions.*;

public class NGL_test {
    private Publication publication1;
    private Publication publication2;
    private User user;
    private List<Message> messages;

    @BeforeEach
    public void setUp() {
        user = new RealUser("User123", "FirstName", "LastName", "user123@example.com");
        messages = new ArrayList<>();
        messages.add(new Message("Hello World", LocalDateTime.now(), false, false));
        messages.add(new Message("Confidential Message", LocalDateTime.now(), true, true));
        publication1 = new Publication(messages, user);
        publication2 = new Publication(new ArrayList<>(), user);

    }

   @Test
    public void testCreatePublicationByUser() {
        Publication result = new Publication(new ArrayList<>(), user);
        assertEquals(user, result.getAuthor());
        assertEquals("User123", result.getAuthor().getIdentifier());
    }

    @Test
    public void testAddMultipleMessagesToPublication(List<Message> messages, User user) {
        Publication publication = new Publication(messages, user);
        assertEquals(2, publication.getMessages().size());
        assertEquals("Hello World", publication.getMessages().get(0).getText());
        assertEquals("Confidential Message", publication.getMessages().get(1).getText());
    }

}
