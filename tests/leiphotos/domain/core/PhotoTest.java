package leiphotos.domain.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.time.LocalDateTime;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import leiphotos.domain.facade.GPSCoordinates;

class PhotoTest {

    private static final String TEST_JPG = "test.jpg";
    private static final String TEST_PHOTO_TITLE = "Test Photo";
    private static final String TEST_CAMERA = "test camera";
    private static final String TEST_MANUFACTURER = "test manufacturer";

    @Test
    void testCreatePhotoWithoutGPS() {
        LocalDateTime expectedCapturedDate = LocalDateTime.of(2024, 1, 1, 0, 0);
        PhotoMetadata meta = new PhotoMetadata(java.util.Optional.empty(), expectedCapturedDate, TEST_CAMERA,
                TEST_MANUFACTURER);
        File expectedFile = new File(TEST_JPG);
        String expectedTitle = TEST_PHOTO_TITLE;
        LocalDateTime expectedAddedDate = LocalDateTime.now();
        Photo photo = new Photo(expectedTitle, expectedAddedDate, meta, expectedFile);

        LocalDateTime actualCapturedDate = photo.capturedDate();
        assertEquals(expectedCapturedDate, actualCapturedDate);

        LocalDateTime actualAddedDate = photo.addedDate();
        assertEquals(expectedAddedDate, actualAddedDate);

        boolean isFavourite = photo.isFavourite();
        assertFalse(isFavourite);

        String actualTitle = photo.title();
        assertEquals(expectedTitle, actualTitle);

        Optional<? extends GPSCoordinates> actualPlace = photo.getPlace();
        assertEquals(Optional.empty(), actualPlace);
    }

    @Test
    void testCreatePhotoWithGPS() {
        LocalDateTime expectedCapturedDate = LocalDateTime.of(2024, 1, 1, 0, 0);

        double expectedLat = 38.755821;
        double expectedLon = -9.156157;
        String expectedDesc = "Lisboa, FCUL";

        GPSLocation expectedLoc = new GPSLocation(expectedLat, expectedLon, expectedDesc);

        PhotoMetadata meta = new PhotoMetadata(Optional.of(expectedLoc), expectedCapturedDate, TEST_CAMERA,
                TEST_MANUFACTURER);
        File expectedFile = new File(TEST_JPG);
        String expectedTitle = TEST_PHOTO_TITLE;
        LocalDateTime expectedAddedDate = LocalDateTime.now();
        Photo photo = new Photo(expectedTitle, expectedAddedDate, meta, expectedFile);

        LocalDateTime actualCapturedDate = photo.capturedDate();
        assertEquals(expectedCapturedDate, actualCapturedDate);

        LocalDateTime actualAddedDate = photo.addedDate();
        assertEquals(expectedAddedDate, actualAddedDate);

        boolean isFavourite = photo.isFavourite();
        assertFalse(isFavourite);

        String actualTitle = photo.title();
        assertEquals(expectedTitle, actualTitle);

        Optional<? extends GPSCoordinates> actualPlace = photo.getPlace();
        assertEquals(Optional.of(expectedLoc), actualPlace);
    }

    @Test
    void testToggleFavourite() {
        LocalDateTime expectedCapturedDate = LocalDateTime.of(2024, 1, 1, 0, 0);
        PhotoMetadata meta = new PhotoMetadata(java.util.Optional.empty(), expectedCapturedDate, TEST_CAMERA,
                TEST_MANUFACTURER);
        File expectedFile = new File(TEST_JPG);
        String expectedTitle = TEST_PHOTO_TITLE;
        LocalDateTime expectedAddedDate = LocalDateTime.now();
        Photo photo = new Photo(expectedTitle, expectedAddedDate, meta, expectedFile);

        photo.toggleFavourite();
        boolean isFavouriteAfterToggle1 = photo.isFavourite();
        photo.toggleFavourite();
        boolean isFavouriteAfterToggle2 = photo.isFavourite();

        // Assert
        assertTrue(isFavouriteAfterToggle1);
        assertFalse(isFavouriteAfterToggle2);
    }

    @Test
    void testSize() { // requires the use of a mock file class
        LocalDateTime expectedCapturedDate = LocalDateTime.of(2024, 1, 1, 0, 0);
        PhotoMetadata meta = new PhotoMetadata(java.util.Optional.empty(), expectedCapturedDate, TEST_CAMERA,
                TEST_MANUFACTURER);
        long expectedSize = 1024;
        MockFile expectedFile = new MockFile(TEST_JPG, expectedSize);
        String expectedTitle = TEST_PHOTO_TITLE;
        LocalDateTime expectedAddedDate = LocalDateTime.now();

        Photo photo = new Photo(expectedTitle, expectedAddedDate, meta, expectedFile);
        long actualSize = photo.size();

        assertEquals(expectedSize, actualSize);
    }

    @Test
    void testNoMatches() {
        String regexp = "Exp.*";
        PhotoMetadata meta = new PhotoMetadata(java.util.Optional.empty(), LocalDateTime.now(), "", "");
        Photo photo = new Photo(TEST_PHOTO_TITLE, LocalDateTime.now(), meta, new File(TEST_JPG));

        boolean matches = photo.matches(regexp);
        assertFalse(matches);
    }

    @Test
    void testMatchesTitle() {
        String expectedTitle = "Férias";
        LocalDateTime now = LocalDateTime.now();

        PhotoMetadata meta = new PhotoMetadata(Optional.empty(), now, "", "");
        Photo photo = new Photo(expectedTitle, now, meta, new File("ferias.jpg"));

        String regexp = "Férias.*";

        boolean matches = photo.matches(regexp);

        assertTrue(matches);
    }

    @Test
    void testMatchesFile() {
        String fileName = "ferias_2026.jpg";
        File expectedFile = new File(fileName);

        PhotoMetadata meta = new PhotoMetadata(Optional.empty(), LocalDateTime.now(), "", "");
        Photo photo = new Photo("Unrelated", LocalDateTime.now(), meta, expectedFile);

        String regexp = ".*2026.*";
        boolean matches = photo.matches(regexp);

        assertTrue(matches);
    }

    @Test
    void testEquals() {
        File file1 = new File(TEST_JPG);
        File file2 = new File("test2.jpg");
        File file3 = new File(TEST_JPG);

        PhotoMetadata meta = new PhotoMetadata(Optional.empty(), LocalDateTime.now(), "IPhone", "Apple");

        Photo p1 = new Photo("Foto A", LocalDateTime.now(), meta, file1);
        Photo p2 = new Photo("Foto B", LocalDateTime.now(), meta, file2);
        Photo p3 = new Photo("Foto C", LocalDateTime.now(), meta, file3);

        assertEquals(p1, p3, "Fotos com o mesmo ficheiro devem ser consideradas iguais.");
        assertNotEquals(p1, p2, "Fotos com ficheiros diferentes não devem ser iguais.");
        assertEquals(p1, p1);
        assertNotEquals(null, p1, "Uma foto não pode ser igual a null.");
    }

    @Test
    void testHashCode() {
        File file1 = new File("test1.jpg");
        File file2 = new File("test2.jpg");
        File file3 = new File("test1.jpg");

        PhotoMetadata meta = new PhotoMetadata(Optional.empty(), LocalDateTime.now(), "Cam", "Man");

        Photo p1 = new Photo("Foto A", LocalDateTime.now(), meta, file1);
        Photo p2 = new Photo("Foto B", LocalDateTime.now(), meta, file2);
        Photo p3 = new Photo("Foto C", LocalDateTime.now(), meta, file3);

        assertEquals(p1.hashCode(), p3.hashCode(), "Fotos com o mesmo ficheiro devem ter o mesmo hashCode.");
        assertNotEquals(p1.hashCode(), p2.hashCode(), "Fotos com ficheiros diferentes devem ter hashCodes diferentes.");
    }

}