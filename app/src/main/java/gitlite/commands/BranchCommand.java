package gitlite.commands;

import gitlite.storage.Repository;

public class BranchCommand implements Command {

    private final String branchName;

    public BranchCommand(String branchName) {
        this.branchName = branchName;
    }

    @Override
    public void execute() {

        Repository repository = new Repository();

        if (branchName == null) {

            System.out.println("Branches:");

            String current =
                    repository.getCurrentBranch();

            for (String branch : repository.getBranches()) {

                if (branch.equals(current)) {
                    System.out.println("* " + branch);
                } else {
                    System.out.println("  " + branch);
                }

            }

            return;
        }

        if (repository.createBranch(branchName)) {

            System.out.println("Created branch " + branchName);

        } else {

            System.out.println("Branch already exists.");

        }

    }

}