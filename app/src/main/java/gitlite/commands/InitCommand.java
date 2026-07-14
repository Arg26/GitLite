package gitlite.commands;

import gitlite.storage.Repository;

public class InitCommand implements Command {

    @Override
    public void execute() {

        Repository repository = new Repository();
        repository.initialize();

    }
}