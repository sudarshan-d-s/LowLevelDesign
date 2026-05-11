package unixfilesearch;

import org.junit.jupiter.api.Test;
import unixfilesearch.file.DirectoryNode;
import unixfilesearch.file.FileAttribute;
import unixfilesearch.file.FileNode;
import unixfilesearch.file.RegularFileNode;
import unixfilesearch.search.SearchCriteria;
import unixfilesearch.search.operators.impl.EqualsOperator;
import unixfilesearch.search.operators.impl.RegExMatchOperator;
import unixfilesearch.search.predicates.SimpleFilePredicate;
import unixfilesearch.search.predicates.impl.AndPredicate;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FileSearchTest {

    @Test
    public void testFileSearch() {
        // Create a root directory and two files with different owners
        final DirectoryNode root = new DirectoryNode("root", 0, "adam");
        final FileNode a = new RegularFileNode("a", 2000, "adam");
        final FileNode b = new RegularFileNode("b", 3000, "george");

        // Add files to the root directory

        root.addFile(a);
        root.addFile(b);

        // Search criteria: Find non-directory files owned by users matching "ge.*"
        final SearchCriteria criteria =
                new SearchCriteria(
                        new AndPredicate(
                                List.of(
                                        new SimpleFilePredicate<>(
                                                FileAttribute.IS_DIRECTORY,
                                                false,
                                                new EqualsOperator<>()),
                                        new SimpleFilePredicate<>(
                                                FileAttribute.OWNER,
                                                "ge.*",
                                                new RegExMatchOperator<>()))));

        // Execute the search and get results
        final FileSearch fileSearch = new FileSearch();
        final List<FileNode> result = fileSearch.search(root, criteria);

        // Verify that only one file matches the criteria
        assertEquals(1, result.size());
        // Verify that the matching file is "b"
        assertEquals("b", result.get(0).extractAttribute(FileAttribute.NAME));
    }

}
