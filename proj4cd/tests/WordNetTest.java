import main.WordNet;
import org.junit.jupiter.api.Test;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class WordNetTest {

    @Test
    public void testUnknownWord() {
        WordNet wn = new WordNet(
                "./data/synsets_size16.txt",
                "./data/hyponyms_size16.txt"
        );
        assertEquals(Set.of(), wn.getHyponyms("nonexistentword123"));
    }

    @Test
    public void testStartingWordIncluded() {
        WordNet wn = new WordNet(
                "./data/synsets_size16.text",
                "./data/hyponyms_size16.txt"
        );
        org.junit.jupiter.api.Assertions.assertTrue(
                wn.getHyponyms("change").contains("change")
        );
    }
}
