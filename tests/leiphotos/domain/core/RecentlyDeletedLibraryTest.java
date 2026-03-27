package leiphotos.domain.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.util.Collection;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import leiphotos.domain.facade.IPhoto;

class RecentlyDeletedLibraryTest {

    private static final long MILISSECONDS_IN_TRASH = 2000; // CHANGE ME
    private static final long MILISSECONDS_TO_CHECK = 1000; // CHANGE ME

    private static final String TEST_JPG = "Test.jpg";
    private static final String ONE_JPG = "One.jpg";
    private static final String TWO_JPG = "Two.jpg";

    private RecentlyDeletedLibrary library;

    @BeforeEach
    void setUp() {
        library = new RecentlyDeletedLibrary(MILISSECONDS_TO_CHECK, MILISSECONDS_IN_TRASH);
    }

    @Test
    void testAddPhoto() {
        MockPhoto photo = new MockPhoto(new File(TEST_JPG));

        assertTrue(library.addPhoto(photo));
        assertTrue(library.getPhotos().contains(photo));
        assertEquals(1, library.getNumberOfPhotos());
    }

    @Test
    void testAddExistingPhoto() {
        MockPhoto photo = new MockPhoto(new File(TEST_JPG));

        assertTrue(library.addPhoto(photo), "A primeira inserção deve ter sucesso");

        boolean addedAgain = library.addPhoto(photo);

        assertFalse(addedAgain, "Não deve ser possível adicionar a mesma foto duas vezes");
        assertEquals(1, library.getNumberOfPhotos(), "O número de fotos deve continuar a ser 1");
    }

    @Test
    void testDeletePhoto() {
        MockPhoto photo = new MockPhoto(new File(TEST_JPG));
        library.addPhoto(photo);

        assertEquals(1, library.getNumberOfPhotos(), "A biblioteca deve ter 1 foto antes de apagar.");
        boolean deleted = library.deletePhoto(photo);

        assertTrue(deleted, "A remoção de uma foto existente deve devolver true.");
        assertFalse(library.getPhotos().contains(photo), "A foto não deve estar na biblioteca.");
        assertEquals(0, library.getNumberOfPhotos(), "O contador de fotos deve voltar a 0.");

    }

    @Test
    void testDeleteNotExistingPhoto() {
        MockPhoto photo1 = new MockPhoto(new File(ONE_JPG));
        MockPhoto photo2 = new MockPhoto(new File(TWO_JPG));
        library.addPhoto(photo1);

        boolean deleted = library.deletePhoto(photo2);

        assertFalse(deleted, "A remoção de uma foto inexistente deve devolver false.");
        assertEquals(1, library.getNumberOfPhotos(), "O número de fotos deve permanecer inalterado.");
        assertTrue(library.getPhotos().contains(photo1), "A foto que estava no lixo deve lá continuar.");
    }

    @Test
    void testDeleteAll() {
        MockPhoto photo1 = new MockPhoto(new File(ONE_JPG));
        MockPhoto photo2 = new MockPhoto(new File(TWO_JPG));
        library.addPhoto(photo1);
        library.addPhoto(photo2);

        assertEquals(2, library.getNumberOfPhotos(), "A biblioteca deve ter 2 fotos.");

        boolean result = library.deleteAll();
        assertTrue(result, "O deleteAll deve devolver true quando remove fotos.");

        assertEquals(0, library.getNumberOfPhotos(), "A biblioteca deve ficar com 0 fotos.");
        assertTrue(library.getPhotos().isEmpty(), "A coleção de fotos deve estar vazia.");
        assertFalse(library.deleteAll(), "O deleteAll deve devolver false se não houver nada para apagar.");
    }

    @Test
    void testGetMatchesEmpty() {
        Collection<IPhoto> matches = library.getMatches(".*");
        assertNotNull(matches);

        assertTrue(matches.isEmpty(), "A coleção de matches deve estar vazia para uma biblioteca vazia.");
        assertEquals(0, matches.size(), "O tamanho da coleção de matches deve ser 0.");
    }

    @Test
    void testGetMatchesNotEmpty() {
        MockPhoto photoY = new MockPhoto(new File("Y.jpg"), true);

        // N.jpg retorna false no matches
        MockPhoto photoN = new MockPhoto(new File("N.jpg"), false);

        library.addPhoto(photoY);
        library.addPhoto(photoN);
        Collection<IPhoto> matches = library.getMatches(".*");

        assertNotNull(matches, "A coleção de matches não deve ser null.");
        assertEquals(1, matches.size(), "Deve existir apenas 1 foto (a photoY).");
        assertTrue(matches.contains(photoY), "A coleção deve conter a photoY.");
        assertFalse(matches.contains(photoN), "A coleção NÃO deve conter a photoN.");
    }

    @Test
    void testAutomaticDelete() throws InterruptedException {
        MockPhoto photo1 = new MockPhoto(new File(ONE_JPG));
        MockPhoto photo2 = new MockPhoto(new File(TWO_JPG));
        library.addPhoto(photo1);
        library.addPhoto(photo2);
        Thread.sleep(MILISSECONDS_IN_TRASH);
        Collection<IPhoto> photos = library.getPhotos();

        assertTrue(photos.isEmpty(), "A coleção retornada deve estar vazia após a expiração.");
        assertEquals(0, library.getNumberOfPhotos(), "O contador da biblioteca deve estar a 0.");
        assertFalse(library.getPhotos().contains(photo1), "A photo1 não deve existir no lixo.");
    }

    @Test
    void testAutomaticDeleteNoEffectTooSoon() throws InterruptedException {
        MockPhoto photo1 = new MockPhoto(new File(ONE_JPG));
        MockPhoto photo2 = new MockPhoto(new File(TWO_JPG));
        library.addPhoto(photo1);
        library.addPhoto(photo2);

        Thread.sleep(500);

        Collection<IPhoto> photos = library.getPhotos();

        assertNotNull(photos, "A coleção não deve ser null.");
        assertEquals(2, photos.size(), "Devem continuar 2 fotos na biblioteca após 500ms.");
        assertTrue(photos.contains(photo1), "A photo1 ainda deve estar no lixo.");
        assertTrue(photos.contains(photo2), "A photo2 ainda deve estar no lixo.");

        // Verificar que o contador interno também não mudou
        assertEquals(2, library.getNumberOfPhotos(), "O contador deve manter-se em 2.");
    }

    @Test
    void testAutomaticDeleteNoEffectCheckedJustBefore() throws InterruptedException {
        MockPhoto photo1 = new MockPhoto(new File(ONE_JPG));
        MockPhoto photo2 = new MockPhoto(new File(TWO_JPG));
        library.addPhoto(photo1);
        library.addPhoto(photo2);
        Thread.sleep(MILISSECONDS_TO_CHECK);
        Collection<IPhoto> photos = library.getPhotos();

        assertNotNull(photos, "A coleção não deve ser null.");
        assertEquals(2, photos.size(), "As fotos devem ser mantidas porque ainda não atingiram o tempo de expiração.");
        assertTrue(photos.contains(photo1), "A photo1 deve continuar no lixo.");
        assertTrue(photos.contains(photo2), "A photo2 deve continuar no lixo.");
        assertEquals(2, library.getNumberOfPhotos(), "O contador deve permanecer em 2.");
    }

    @Test
    void testAutomaticDeleteEffectCheckedJustAfter() throws InterruptedException {
        MockPhoto photo1 = new MockPhoto(new File(ONE_JPG));
        MockPhoto photo2 = new MockPhoto(new File(TWO_JPG));
        library.addPhoto(photo1);
        library.addPhoto(photo2);

        Thread.sleep(MILISSECONDS_IN_TRASH + 100);

        Collection<IPhoto> photos = library.getPhotos();

        assertTrue(photos.isEmpty(), "A coleção deve estar vazia porque o tempo de expiração passou.");
        assertEquals(0, library.getNumberOfPhotos(), "O contador deve estar a 0.");

        assertFalse(photos.contains(photo1), "A photo1 já não deve existir.");
    }

    @Test
    void testAutomaticDeletePartial() throws InterruptedException {
        MockPhoto velha = new MockPhoto(new File("Velha.jpg"));
        library.addPhoto(velha);

        Thread.sleep(MILISSECONDS_IN_TRASH / 2);

        MockPhoto nova = new MockPhoto(new File("Nova.jpg"));
        library.addPhoto(nova);

        // Espera o resto do tempo para a "velha" expirar, mas a "nova" ainda não
        Thread.sleep(MILISSECONDS_IN_TRASH / 2 + 200);

        Collection<IPhoto> photos = library.getPhotos();

        assertTrue(photos.contains(nova), "A foto nova deve permanecer.");
        assertFalse(photos.contains(velha), "A foto velha deve ter sido limpa.");
        assertEquals(1, library.getNumberOfPhotos(), "Deve restar apenas 1 foto.");
    }

    @Test
    void testManualDeleteCleansTimer() {
        MockPhoto photo = new MockPhoto(new File("Manual.jpg"));
        library.addPhoto(photo);

        library.deletePhoto(photo);

        // Se tentar adicionar de novo, ela deve receber um novo tempo e não herda o
        // tempo antigo que estava no mapa
        assertTrue(library.addPhoto(photo), "Deve ser possível readicionar a foto limpando o estado antigo.");
    }

    // TODO: Adicionar mais testes?

}