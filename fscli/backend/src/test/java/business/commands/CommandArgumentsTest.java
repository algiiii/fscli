package business.commands;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("CommandArguments Tests")
class CommandArgumentsTest {

    @Nested
    @DisplayName("Flag Parsing Tests")
    class FlagParsingTests {

        @Test
        @DisplayName("parses single flag correctly")
        void parsesSingleFlag() {
            CommandArguments args = new CommandArguments(List.of("-l"));

            assertTrue(args.hasFlag('l'));
            assertFalse(args.hasFlag('a'));
            assertTrue(args.getOperands().isEmpty());
        }

        @Test
        @DisplayName("parses multiple flags in one argument")
        void parsesMultipleFlagsInOneArg() {
            CommandArguments args = new CommandArguments(List.of("-la"));

            assertTrue(args.hasFlag('l'));
            assertTrue(args.hasFlag('a'));
            assertEquals(2, args.getFlags().size());
        }

        @Test
        @DisplayName("parses flags from separate arguments")
        void parsesFlagsFromSeparateArgs() {
            CommandArguments args = new CommandArguments(List.of("-l", "-a", "-r"));

            assertTrue(args.hasFlag('l'));
            assertTrue(args.hasFlag('a'));
            assertTrue(args.hasFlag('r'));
            assertEquals(3, args.getFlags().size());
        }

        @Test
        @DisplayName("returns unmodifiable set of flags")
        void returnsUnmodifiableFlags() {
            CommandArguments args = new CommandArguments(List.of("-abc"));

            Set<Character> flags = args.getFlags();
            assertThrows(UnsupportedOperationException.class, () -> flags.add('x'));
        }

        @Test
        @DisplayName("emptyFlags returns true when no flags")
        void emptyFlagsReturnsTrue() {
            CommandArguments args = new CommandArguments(List.of("file.txt"));

            assertTrue(args.emptyFlags());
        }

        @Test
        @DisplayName("emptyFlags returns false when flags present")
        void emptyFlagsReturnsFalse() {
            CommandArguments args = new CommandArguments(List.of("-v", "file.txt"));

            assertFalse(args.emptyFlags());
        }
    }

    @Nested
    @DisplayName("Operand Parsing Tests")
    class OperandParsingTests {

        @Test
        @DisplayName("parses single operand correctly")
        void parsesSingleOperand() {
            CommandArguments args = new CommandArguments(List.of("file.txt"));

            assertEquals(1, args.operandSize());
            assertEquals("file.txt", args.getOperand(0));
        }

        @Test
        @DisplayName("parses multiple operands correctly")
        void parsesMultipleOperands() {
            CommandArguments args = new CommandArguments(List.of("source.txt", "dest.txt"));

            assertEquals(2, args.operandSize());
            assertEquals("source.txt", args.getOperand(0));
            assertEquals("dest.txt", args.getOperand(1));
        }

        @Test
        @DisplayName("getOperand returns null for invalid index")
        void getOperandReturnsNullForInvalidIndex() {
            CommandArguments args = new CommandArguments(List.of("file.txt"));

            assertNull(args.getOperand(5));
            assertNull(args.getOperand(-1));
        }

        @Test
        @DisplayName("getOperands returns immutable list")
        void getOperandsReturnsImmutableList() {
            CommandArguments args = new CommandArguments(List.of("file.txt"));

            List<String> operands = args.getOperands();
            assertThrows(UnsupportedOperationException.class, () -> operands.add("other.txt"));
        }

        @Test
        @DisplayName("handles empty argument list")
        void handlesEmptyArgumentList() {
            CommandArguments args = new CommandArguments(Collections.emptyList());

            assertEquals(0, args.operandSize());
            assertTrue(args.emptyFlags());
        }
    }

    @Nested
    @DisplayName("Mixed Flags and Operands Tests")
    class MixedFlagsAndOperandsTests {

        @Test
        @DisplayName("parses flags before operands")
        void parsesFlagsBeforeOperands() {
            CommandArguments args = new CommandArguments(List.of("-la", "directory"));

            assertTrue(args.hasFlag('l'));
            assertTrue(args.hasFlag('a'));
            assertEquals(1, args.operandSize());
            assertEquals("directory", args.getOperand(0));
        }

        @Test
        @DisplayName("parses complex command with flags and multiple operands")
        void parsesComplexCommand() {
            CommandArguments args = new CommandArguments(List.of("-r", "-f", "source", "dest"));

            assertTrue(args.hasFlag('r'));
            assertTrue(args.hasFlag('f'));
            assertEquals(2, args.operandSize());
            assertEquals("source", args.getOperand(0));
            assertEquals("dest", args.getOperand(1));
        }

        @Test
        @DisplayName("double dash stops flag parsing")
        void doubleDashStopsFlagParsing() {
            CommandArguments args = new CommandArguments(List.of("--", "-file"));

            assertTrue(args.emptyFlags());
            assertEquals(1, args.operandSize());
            assertEquals("-file", args.getOperand(0));
        }

        @Test
        @DisplayName("single dash is treated as operand")
        void singleDashIsTreatedAsOperand() {
            CommandArguments args = new CommandArguments(List.of("-"));

            assertTrue(args.emptyFlags());
            assertEquals(1, args.operandSize());
            assertEquals("-", args.getOperand(0));
        }
    }

    @Nested
    @DisplayName("Help Flag Tests")
    class HelpFlagTests {

        @Test
        @DisplayName("recognizes --help flag")
        void recognizesHelpFlag() {
            CommandArguments args = new CommandArguments(List.of("--help"));

            assertTrue(args.isHelp());
        }

        @Test
        @DisplayName("isHelp returns false when no help flag")
        void isHelpReturnsFalseWhenNoHelpFlag() {
            CommandArguments args = new CommandArguments(List.of("-v", "file.txt"));

            assertFalse(args.isHelp());
        }

        @Test
        @DisplayName("--help with other arguments")
        void helpWithOtherArgs() {
            CommandArguments args = new CommandArguments(List.of("-v", "--help", "file.txt"));

            assertTrue(args.isHelp());
            assertTrue(args.hasFlag('v'));
            assertEquals(1, args.operandSize());
        }
    }

    @Nested
    @DisplayName("Edge Cases Tests")
    class EdgeCasesTests {

        @Test
        @DisplayName("handles paths with dashes")
        void handlesPathsWithDashes() {
            CommandArguments args = new CommandArguments(List.of("-v", "/path/to/my-file.txt"));

            assertTrue(args.hasFlag('v'));
            assertEquals("/path/to/my-file.txt", args.getOperand(0));
        }

        @Test
        @DisplayName("handles numeric flags")
        void handlesNumericFlags() {
            CommandArguments args = new CommandArguments(List.of("-1", "file.txt"));

            assertTrue(args.hasFlag('1'));
            assertEquals("file.txt", args.getOperand(0));
        }

        @Test
        @DisplayName("preserves operand order")
        void preservesOperandOrder() {
            CommandArguments args = new CommandArguments(List.of("c", "b", "a"));

            assertEquals("c", args.getOperand(0));
            assertEquals("b", args.getOperand(1));
            assertEquals("a", args.getOperand(2));
        }
    }
}
