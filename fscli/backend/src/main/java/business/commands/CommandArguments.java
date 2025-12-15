package business.commands;

import java.util.*;

public class CommandArguments {
    private final Set<Character> flags = new HashSet<>();
    private final List<String> operands = new ArrayList<>();
    private boolean help = false;


    public CommandArguments(List<String> rawArgs) {
        parse(rawArgs);
    }

    private void parse(List<String> rawArgs) {
        boolean stopParsingFlags = false;

        for (String arg : rawArgs) {
            if (!stopParsingFlags && arg.startsWith("-") && !arg.equals("-")) {

                if (arg.equals("--help"))
                    help = true;

                if (arg.equals("--")) {
                    stopParsingFlags = true;
                } else {
                    // Parsa i flag (es. -la -> 'l', 'a')
                    for (int i = 1; i < arg.length(); i++) {
                        flags.add(arg.charAt(i));
                    }
                }

            } else {
                operands.add(arg);
            }
        }

    }

    public boolean hasFlag(char flag) {
        return flags.contains(flag);
    }

    public List<String> getOperands() {
        return List.copyOf(operands);
    }

    public String getOperand(int index) {
        if (index >= 0 && index < operands.size()) {
            return operands.get(index);
        }
        return null;

    }

    public int operandSize() {
        return operands.size();
    }

    public boolean emptyFlags() {
        return flags.isEmpty();
    }

    public boolean isHelp() {
        return help;
    }

    public Set<Character> getFlags() {
        return Collections.unmodifiableSet(flags);
    }
}
