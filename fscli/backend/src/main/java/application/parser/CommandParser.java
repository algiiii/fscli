package application.parser;

import exceptions.ShellSyntaxException;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CommandParser implements CommandParserInterface {

    //non posso usare split(" \\s+") perchè se  la directory si chiama tesi di bho mkdir creerebbe 3 cartelle non entrebbe li dentro

    //quindi uso le regex
    private static final Pattern TOKEN_PATTERN = Pattern.compile("\"([^\"]*)\"|'([^']*)'|[^\\s\"']+");

    @Override
    public List<String> parse(String rawInput) {

        if (rawInput == null || rawInput.isBlank())
            //TODO capire come integreare eccezione
            return null;

        try {
            validateQuotes(rawInput);
        } catch (ShellSyntaxException e) {
            return null;
        }
        List<String> tokens = new ArrayList<>();

        Matcher matcher = TOKEN_PATTERN.matcher(rawInput);
        while (matcher.find()) {
            if (matcher.group(1) != null) {
                // Trovato testo tra doppi apici (es: "file name") -> Aggiunge: file name
                tokens.add(matcher.group(1));
            } else if (matcher.group(2) != null) {
                // Trovato testo tra singoli apici (es: 'file name') -> Aggiunge: file name
                tokens.add(matcher.group(2));
            } else {
                // Trovata parola normale (es: ls, -l, /asd/)
                tokens.add(matcher.group());
            }
        }
        return tokens;

    }


    //funzione che serve per verificare già dall'inizio che le virgolette siano corrette, cosa che fa unix, se no da eccezione
    private void validateQuotes(String command) throws ShellSyntaxException {
        long doubleQuotes = command.chars().filter(ch -> ch == '"').count();
        long singleQuotes = command.chars().filter(ch -> ch == '\'').count();

        if (doubleQuotes % 2 != 0)
            throw new ShellSyntaxException("bash: unexpected EOF while looking for matching `\\\"'\\nbash: syntax error: unexpected end of file");

        if (singleQuotes % 2 != 0)
            throw new ShellSyntaxException("bash: unexpected EOF while looking for matching `''\\nbash: syntax error: unexpected end of file");

    }


}
