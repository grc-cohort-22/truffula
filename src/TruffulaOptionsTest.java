import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class TruffulaOptionsTest {

  // NOTE: Need FileNotFoundException since we use TruffulaOptions(), that throws FileNotFoundException
  @Test
  void testValidDirectoryIsSet(@TempDir File tempDir) throws FileNotFoundException {
    // Arrange: Prepare the arguments with the temp directory
    File directory = new File(tempDir, "subfolder");
    directory.mkdir();
    String directoryPath = directory.getAbsolutePath();
    String[] args = {"-nc", "-h", directoryPath};

    // Act: Create TruffulaOptions instance
    TruffulaOptions options = new TruffulaOptions(args);

    // Assert: Check that the root directory is set correctly
    assertEquals(directory.getAbsolutePath(), options.getRoot().getAbsolutePath());
    assertTrue(options.isShowHidden());
    assertFalse(options.isUseColor());
  }

  @Test
  void testPathIsInvalid() {
    String[] args = {"-nc", "-h", "breaking/path"};

    assertThrows(FileNotFoundException.class, () -> {
      new TruffulaOptions(args);
    });
  }

  // NOTE: Need IO exception since we use createNewFile(), that throws IOException
  @Test
  void testFileNotDirectoryException(@TempDir File tempDir) throws IOException {
     // Arrange: Prepare the arguments with the temp directory
    File file = new File(tempDir, "breakingFile.txt");
    file.createNewFile();
    String[] args = {file.getAbsolutePath()};

    assertThrows(FileNotFoundException.class, () -> {
      new TruffulaOptions(args);
    });
  }

  @Test
  void testFakeFlag(@TempDir File tempDir) {
    String[] args = {"-fakeFlag", tempDir.getAbsolutePath()};

    assertThrows(IllegalArgumentException.class, () -> {
      new TruffulaOptions(args);
    });
  }
}
