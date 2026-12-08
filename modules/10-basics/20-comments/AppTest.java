import static org.assertj.core.api.Assertions.assertThat;

import java.nio.file.Files;
import java.nio.file.Path;

class AppTest {
    public static void main(final String[] args) throws Exception {
        final var code = Files.readString(Path.of("App.java"));

        // A single-line TODO comment with a note after it
        assertThat(code).containsPattern("//[ \\t]*TODO\\b(?::|[ \\t])[ \\t]*\\S");
    }
}
