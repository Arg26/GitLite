package gitlite.storage;

import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class Commit {

    private final String message;
    private final LocalDateTime timestamp;
    private final String parent;
    private final List<String> files;


    public Commit(
            String message,
            String parent,
            List<String> files
    ){
        this.message = message;
        this.parent = parent;
        this.files = files;
        this.timestamp = LocalDateTime.now();
    }

    public Commit(
            String message,
            LocalDateTime timestamp,
            String parent,
            List<String> files
    ) {
        this.message = message;
        this.timestamp = timestamp;
        this.parent = parent;
        this.files = files;
    }


    public String serialize(){

        return 
        "message=" + message +
        "\ntime=" + timestamp +
        "\nparent=" + parent +
        "\nfiles=" + files;

    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getParent() {
        return parent;
    }

    public List<String> getFiles() {
        return files;
    }

    public static Commit deserialize(String content) {

        String[] lines = content.split("\n");

        String message = lines[0].substring("message=".length());

        LocalDateTime timestamp =
                LocalDateTime.parse(
                        lines[1].substring("time=".length())
                );

        String parent =
                lines[2].substring("parent=".length());

        if ("null".equals(parent)) {
            parent = null;
        }

        String filesString =
                lines[3].substring("files=".length());

        filesString = filesString
                .replace("[", "")
                .replace("]", "");

        List<String> files = new ArrayList<>();

        if (!filesString.isBlank()) {

            files.addAll(
                    Arrays.asList(
                            filesString.split(", ")
                    )
            );

        }

        return new Commit(
                message,
                timestamp,
                parent,
                files
        );

    }
}