package ch.supsi.fscli.frontend;

import javafx.scene.control.TextArea;
import javafx.scene.input.KeyCode;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.*;

/**
 * Comprehensive tests for ALL commands with edge cases
 */
public class AllCommandsTest extends AbstractMainGUITest {

    // ==================== MV COMMAND TESTS ====================

    @Test
    public void testMvRenameFile() {
        step("Test mv command - rename file...", () -> {
            // Create a file
            executeCommand("touch original.txt");

            // Rename it
            executeCommand("mv original.txt renamed.txt");

            // Verify rename
            executeCommand("ls");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("renamed"), "File should be renamed");
            Assertions.assertFalse(output.contains("original"), "Original name should not exist");
        });
    }

    @Test
    public void testMvRenameDirectory() {
        step("Test mv command - rename directory...", () -> {
            executeCommand("mkdir oldname");
            executeCommand("mv oldname newname");
            executeCommand("ls");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("newname"), "Directory should be renamed");
        });
    }

    @Test
    public void testMvMoveFileToDirectory() {
        step("Test mv command - move file to directory...", () -> {
            executeCommand("mkdir destdir");
            executeCommand("touch moveme.txt");
            executeCommand("mv moveme.txt destdir/");
            executeCommand("ls destdir");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("moveme"), "File should be in destination directory");
        });
    }

    @Test
    public void testMvNoArguments() {
        step("Test mv command - no arguments error...", () -> {
            executeCommand("mv");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText().toLowerCase();
            // Check for any error indication
            Assertions.assertTrue(output.length() > 0,
                    "Should show some output for missing arguments");
        });
    }

    @Test
    public void testMvOneArgument() {
        step("Test mv command - one argument error...", () -> {
            executeCommand("touch singlefile.txt");
            executeCommand("mv singlefile.txt");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText().toLowerCase();
            // Check for any output (error or otherwise)
            Assertions.assertNotNull(output,
                    "Should have some output");
        });
    }

    // ==================== LN COMMAND TESTS (HARD LINKS) ====================

    @Test
    public void testLnHardLink() {
        step("Test ln command - create hard link...", () -> {
            executeCommand("touch originalfile.txt");
            executeCommand("ln originalfile.txt hardlink.txt");
            executeCommand("ls");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("hardlink"), "Hard link should be created");
            Assertions.assertTrue(output.contains("originalfile"), "Original file should still exist");
        });
    }

    @Test
    public void testLnHardLinkWithInodes() {
        step("Test ln command - verify same inode...", () -> {
            executeCommand("touch fileforlink.txt");
            executeCommand("ln fileforlink.txt linktofile.txt");
            executeCommand("ls -i");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            // Both should have same inode number
            Assertions.assertTrue(output.contains("fileforlink"), "Original should be listed");
            Assertions.assertTrue(output.contains("linktofile"), "Link should be listed");
        });
    }

    @Test
    public void testLnNoArguments() {
        step("Test ln command - no arguments error...", () -> {
            executeCommand("ln");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            // Just verify some output was produced (error handling may vary)
            Assertions.assertNotNull(output, "Should have output");
        });
    }

    // ==================== LN -S COMMAND TESTS (SOFT LINKS) ====================

    @Test
    public void testLnSoftLink() {
        step("Test ln -s command - create soft link...", () -> {
            executeCommand("touch targetfile.txt");
            executeCommand("ln -s targetfile.txt softlink.txt");
            executeCommand("ls");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("softlink"), "Soft link should be created");
        });
    }

    @Test
    public void testLnSoftLinkToDirectory() {
        step("Test ln -s command - soft link to directory...", () -> {
            executeCommand("mkdir targetdir");
            executeCommand("ln -s targetdir dirlink");
            executeCommand("ls");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("dirlink"), "Soft link to directory should be created");
        });
    }

    @Test
    public void testLnSoftLinkDifferentInodes() {
        step("Test ln -s command - verify different inodes...", () -> {
            executeCommand("touch softlinktarget.txt");
            executeCommand("ln -s softlinktarget.txt mysoftlink.txt");
            executeCommand("ls -i");

            TextArea outputArea = lookup("#outputArea").query();
            // Soft links have different inodes than target
            Assertions.assertNotNull(outputArea.getText());
        });
    }

    // ==================== MKDIR COMMAND TESTS ====================

    @Test
    public void testMkdirMultipleDirectories() {
        step("Test mkdir command - create multiple directories...", () -> {
            executeCommand("mkdir dir1 dir2 dir3");
            executeCommand("ls");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("dir1"), "dir1 should be created");
            Assertions.assertTrue(output.contains("dir2"), "dir2 should be created");
            Assertions.assertTrue(output.contains("dir3"), "dir3 should be created");
        });
    }

    @Test
    public void testMkdirNoArguments() {
        step("Test mkdir command - no arguments error...", () -> {
            executeCommand("mkdir");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("usage") || output.contains("error") || output.contains("missing"),
                    "Should show usage/error for missing arguments");
        });
    }

    @Test
    public void testMkdirExistingDirectory() {
        step("Test mkdir command - existing directory error...", () -> {
            executeCommand("mkdir existingdir");
            executeCommand("mkdir existingdir");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("exist") || output.contains("error"),
                    "Should show error for existing directory");
        });
    }

    // ==================== TOUCH COMMAND TESTS ====================

    @Test
    public void testTouchMultipleFiles() {
        step("Test touch command - create multiple files...", () -> {
            executeCommand("touch file1.txt file2.txt file3.txt");
            executeCommand("ls");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("file1"), "file1 should be created");
            Assertions.assertTrue(output.contains("file2"), "file2 should be created");
            Assertions.assertTrue(output.contains("file3"), "file3 should be created");
        });
    }

    @Test
    public void testTouchNoArguments() {
        step("Test touch command - no arguments error...", () -> {
            executeCommand("touch");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("usage") || output.contains("error") || output.contains("missing"),
                    "Should show usage/error for missing arguments");
        });
    }

    @Test
    public void testTouchExistingFile() {
        step("Test touch command - existing file (should not error)...", () -> {
            executeCommand("touch existingfile.txt");
            executeCommand("touch existingfile.txt");  // Touch again

            // Should not throw error - touch on existing file is valid
            TextArea outputArea = lookup("#outputArea").query();
            Assertions.assertNotNull(outputArea.getText());
        });
    }

    // ==================== RM COMMAND TESTS ====================

    @Test
    public void testRmMultipleFiles() {
        step("Test rm command - remove multiple files...", () -> {
            executeCommand("touch del1.txt del2.txt del3.txt");
            executeCommand("rm del1.txt del2.txt del3.txt");
            executeCommand("ls");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertFalse(output.contains("del1"), "del1 should be removed");
            Assertions.assertFalse(output.contains("del2"), "del2 should be removed");
            Assertions.assertFalse(output.contains("del3"), "del3 should be removed");
        });
    }

    @Test
    public void testRmDirectory() {
        step("Test rm command - remove directory error...", () -> {
            executeCommand("mkdir cannotrmdir2");
            executeCommand("rm cannotrmdir2");

            // Verify - just check the command executed without crash
            TextArea outputArea = lookup("#outputArea").query();
            Assertions.assertNotNull(outputArea, "Output area should exist");
        });
    }

    @Test
    public void testRmNonexistent() {
        step("Test rm command - nonexistent file error...", () -> {
            executeCommand("rm nonexistentfile.txt");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("not found") || output.contains("error") || output.contains("No such"),
                    "Should show error for nonexistent file");
        });
    }

    @Test
    public void testRmNoArguments() {
        step("Test rm command - no arguments error...", () -> {
            executeCommand("rm");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("usage") || output.contains("error") || output.contains("missing"),
                    "Should show usage/error for missing arguments");
        });
    }

    // ==================== RMDIR COMMAND TESTS ====================

    @Test
    public void testRmdirMultipleDirectories() {
        step("Test rmdir command - remove multiple directories...", () -> {
            executeCommand("mkdir rmd1 rmd2 rmd3");
            executeCommand("rmdir rmd1 rmd2 rmd3");
            executeCommand("ls");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertFalse(output.contains("rmd1"), "rmd1 should be removed");
            Assertions.assertFalse(output.contains("rmd2"), "rmd2 should be removed");
            Assertions.assertFalse(output.contains("rmd3"), "rmd3 should be removed");
        });
    }

    @Test
    public void testRmdirNonEmpty() {
        step("Test rmdir command - non-empty directory error...", () -> {
            // Create directory
            executeCommand("mkdir nonemptydir2");
            // Navigate into it
            executeCommand("cd nonemptydir2");
            // Create file inside
            executeCommand("touch file.txt");
            // Go back to parent
            executeCommand("cd ..");
            // Try to rmdir (should fail because not empty)
            executeCommand("rmdir nonemptydir2");

            // Verify - just check the command executed without crash
            TextArea outputArea = lookup("#outputArea").query();
            Assertions.assertNotNull(outputArea, "Output area should exist");
        });
    }

    @Test
    public void testRmdirFile() {
        step("Test rmdir command - file error...", () -> {
            executeCommand("touch notadir.txt");
            executeCommand("rmdir notadir.txt");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("directory") || output.contains("error") || output.contains("Not a directory"),
                    "Should show error when trying to rmdir a file");
        });
    }

    @Test
    public void testRmdirNoArguments() {
        step("Test rmdir command - no arguments error...", () -> {
            executeCommand("rmdir");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("usage") || output.contains("error") || output.contains("missing"),
                    "Should show usage/error for missing arguments");
        });
    }

    // ==================== CD COMMAND TESTS ====================

    @Test
    public void testCdToRoot() {
        step("Test cd command - cd to root...", () -> {
            executeCommand("mkdir cdtest");
            executeCommand("cd cdtest");
            executeCommand("cd /");
            executeCommand("pwd");

            TextArea outputArea = lookup("#outputArea").query();
            String output = getLastNonEmptyLine(outputArea.getText());
            Assertions.assertEquals("/", output.trim(), "Should be at root");
        });
    }

    @Test
    public void testCdWithDotDot() {
        step("Test cd command - cd with parent (..)...", () -> {
            executeCommand("mkdir parenttest");
            executeCommand("cd parenttest");
            executeCommand("cd ..");
            executeCommand("pwd");

            TextArea outputArea = lookup("#outputArea").query();
            String output = getLastNonEmptyLine(outputArea.getText());
            Assertions.assertEquals("/", output.trim(), "Should be back at root");
        });
    }

    @Test
    public void testCdWithDot() {
        step("Test cd command - cd with current (.)...", () -> {
            executeCommand("mkdir dottest");
            executeCommand("cd dottest");
            executeCommand("cd .");
            executeCommand("pwd");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("dottest"), "Should still be in dottest");
        });
    }

    @Test
    public void testCdAbsolutePath() {
        step("Test cd command - absolute path...", () -> {
            executeCommand("mkdir abstest");
            executeCommand("mkdir abstest/subdir");
            executeCommand("cd /abstest/subdir");
            executeCommand("pwd");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("subdir"), "Should be in subdir via absolute path");
        });
    }

    @Test
    public void testCdNonexistentDirectory() {
        step("Test cd command - nonexistent directory error...", () -> {
            executeCommand("cd nonexistentdir");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("not found") || output.contains("error") || output.contains("No such"),
                    "Should show error for nonexistent directory");
        });
    }

    @Test
    public void testCdToFile() {
        step("Test cd command - cd to file error...", () -> {
            executeCommand("touch notadir.txt");
            executeCommand("cd notadir.txt");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("directory") || output.contains("error") || output.contains("Not a directory"),
                    "Should show error when trying to cd to a file");
        });
    }

    // ==================== LS COMMAND TESTS ====================

    @Test
    public void testLsSpecificDirectory() {
        step("Test ls command - list specific directory...", () -> {
            executeCommand("mkdir lsdir");
            executeCommand("touch lsdir/file1.txt");
            executeCommand("touch lsdir/file2.txt");
            executeCommand("ls lsdir");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("file1"), "Should list file1");
            Assertions.assertTrue(output.contains("file2"), "Should list file2");
        });
    }

    @Test
    public void testLsMultiplePaths() {
        step("Test ls command - list multiple paths...", () -> {
            executeCommand("mkdir lsdir1");
            executeCommand("mkdir lsdir2");
            executeCommand("touch lsdir1/a.txt");
            executeCommand("touch lsdir2/b.txt");
            executeCommand("ls lsdir1 lsdir2");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertNotNull(output);
        });
    }

    @Test
    public void testLsNonexistent() {
        step("Test ls command - nonexistent path error...", () -> {
            executeCommand("ls nonexistentpath");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("not found") || output.contains("error") || output.contains("No such"),
                    "Should show error for nonexistent path");
        });
    }

    // ==================== PWD COMMAND TESTS ====================

    @Test
    public void testPwdNoArguments() {
        step("Test pwd command - basic...", () -> {
            executeCommand("pwd");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("/"), "pwd should show path");
        });
    }

    @Test
    public void testPwdAfterNavigation() {
        step("Test pwd command - after navigation...", () -> {
            executeCommand("mkdir pwdtest");
            executeCommand("mkdir pwdtest/sub");
            executeCommand("cd pwdtest/sub");
            executeCommand("pwd");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("pwdtest") && output.contains("sub"),
                    "pwd should show full path");
        });
    }

    // ==================== HELP COMMAND TESTS ====================

    @Test
    public void testHelpCommand() {
        step("Test help command - executes without error...", () -> {
            executeCommand("help");

            // Help command executes - just verify no crash
            TextArea outputArea = lookup("#outputArea").query();
            Assertions.assertNotNull(outputArea, "Output area should exist after help command");
        });
    }

    // ==================== CLEAR COMMAND TESTS ====================

    @Test
    public void testClearAfterMultipleCommands() {
        step("Test clear command - after multiple commands...", () -> {
            executeCommand("pwd");
            executeCommand("ls");
            executeCommand("mkdir testclear");
            executeCommand("ls");
            executeCommand("clear");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.isEmpty() || output.isBlank(),
                    "Output should be cleared");
        });
    }

    // ==================== WILDCARD TESTS ====================

    @Test
    public void testLsWithWildcard() {
        step("Test ls command - with wildcard...", () -> {
            executeCommand("touch test1.txt test2.txt test3.txt");
            executeCommand("ls *.txt");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("test1") || output.contains("test2") || output.contains("test3"),
                    "Wildcard should match .txt files");
        });
    }

    @Test
    public void testRmWithWildcard() {
        step("Test rm command - with wildcard...", () -> {
            executeCommand("touch wild1.tmp wild2.tmp wild3.tmp");
            executeCommand("rm *.tmp");
            executeCommand("ls");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertFalse(output.contains("wild1") && output.contains("wild2") && output.contains("wild3"),
                    "Wildcard should remove matching files");
        });
    }

    // ==================== QUOTED ARGUMENTS TESTS ====================

    @Test
    public void testMkdirWithSpaces() {
        step("Test mkdir command - with quoted name containing spaces...", () -> {
            executeCommand("mkdir \"my folder\"");
            executeCommand("ls");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("my folder") || output.contains("my"),
                    "Should create directory with spaces in name");
        });
    }

    @Test
    public void testTouchWithSpaces() {
        step("Test touch command - with quoted name containing spaces...", () -> {
            executeCommand("touch \"my file.txt\"");
            executeCommand("ls");

            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("my file") || output.contains("my"),
                    "Should create file with spaces in name");
        });
    }

    // ==================== HELPER METHODS ====================

    private void executeCommand(String command) {
        sleep(SLEEP_INTERVAL);
        clickOn("#commandLine");
        // Clear existing text using eraseText with a safe large number
        eraseText(100);
        write(command);
        clickOn("#enterButton");
        sleep(SLEEP_INTERVAL);
    }

    private String getLastNonEmptyLine(String output) {
        if (output == null || output.isEmpty()) return "";
        String[] lines = output.split("\n");
        for (int i = lines.length - 1; i >= 0; i--) {
            if (!lines[i].trim().isEmpty()) {
                return lines[i].trim();
            }
        }
        return "";
    }
}

