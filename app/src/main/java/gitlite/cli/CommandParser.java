package gitlite.cli;

import gitlite.commands.AddCommand;
import gitlite.commands.CommitCommand;
import gitlite.commands.InitCommand;
import gitlite.commands.LogCommand;
import gitlite.commands.StatusCommand;
import gitlite.commands.BranchCommand;
import gitlite.commands.CheckoutCommand;

public class CommandParser {

    public void execute(String[] args) {

        if (args.length == 0) {
            System.out.println("No command provided.");
            return;
        }

        String command = args[0];

        switch (command) {

            case "init":
                new InitCommand().execute();
                break;


            case "add":

                if (args.length < 2) {
                    System.out.println("Usage: gitlite add <filename>");
                    return;
                }

                new AddCommand(args[1]).execute();
                break;

            case "commit":

                if (args.length < 3 || !args[1].equals("-m")) {
                    System.out.println("Usage: commit -m \"message\"");
                    return;
                }

                new CommitCommand(args[2]).execute();
                break;

            case "log":
                new LogCommand().execute();
                break;

            case "status":
                new StatusCommand().execute();
                break;

            case "branch":

                if (args.length == 1) {

                    new BranchCommand(null).execute();

                } else {

                    new BranchCommand(args[1]).execute();

                }

                break;

            case "checkout":

                if (args.length < 2) {

                    System.out.println(
                            "Usage: checkout <branch>"
                    );

                    return;

                }

                new CheckoutCommand(args[1]).execute();

                break;

            default:
                System.out.println("Unknown command: " + command);
        }

    }

}