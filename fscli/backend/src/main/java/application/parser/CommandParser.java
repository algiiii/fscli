package application.parser;

import exceptions.FSException;
import exceptions.InvalidCommandArgumentException;
import exceptions.ShellSyntaxException;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CommandParser implements CommandParserInterface {
    /*
     * Non uso split perchè se avessi mkdir tesi di lurea me le crea tutte e 3, con viroglette ne crea 1 , questo lo gestisce.
     *
     * */

    private static final Pattern TOKEN_PATTERN = Pattern.compile("\"([^\"]*)\"|'([^']*)'|[^\\s\"']+");

    @Override
    public List<String> parse(String rawInput) throws FSException {

        if (rawInput == null || rawInput.isBlank())
            throw new InvalidCommandArgumentException("you have to insert  the command ");


        validateQuotes(rawInput);

        List<String> tokens = new ArrayList<>();

        Matcher matcher = TOKEN_PATTERN.matcher(rawInput);
        while (matcher.find()) {
            if (matcher.group(1) != null) {
                //prendo il testo tra i doppi apici, il contenuto viene aggiunto senza virgolett
                tokens.add(matcher.group(1));
            } else if (matcher.group(2) != null) {
                //prendo il testo tra i singoli apici
                tokens.add(matcher.group(2));
            } else {
                //parole normali
                tokens.add(matcher.group());
            }
        }
        return tokens;

    }

    // verifico le virgolette siano pari
    private void validateQuotes(String command) throws ShellSyntaxException {
        long doubleQuotes = command.chars().filter(ch -> ch == '"').count();
        long singleQuotes = command.chars().filter(ch -> ch == '\'').count();

        if (doubleQuotes % 2 != 0)
            throw new ShellSyntaxException("bash: unexpected EOF while looking for matching `\\\"'\\nbash: syntax error: unexpected end of file");

        if (singleQuotes % 2 != 0)
            throw new ShellSyntaxException("bash: unexpected EOF while looking for matching `''\\nbash: syntax error: unexpected end of file");

    }


}
