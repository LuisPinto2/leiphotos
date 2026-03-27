package leiphotos.domain.controllers;

import java.io.FileNotFoundException;
import java.util.Optional;
import java.util.Set;

import leiphotos.domain.facade.ILibrariesController;
import leiphotos.domain.facade.IPhoto;
import leiphotos.domain.core.MainLibrary;
import leiphotos.domain.core.PhotoFactory;
import leiphotos.domain.core.TrashLibrary;

/**
 * Controlador que gere as operações sobre as bibliotecas (Main e Trash).
 */
public class LibrariesController implements ILibrariesController {

    private final MainLibrary mainLib;
    private final TrashLibrary trashLib;

    /**
     * Construtor do controlador.
     * Recebe as instâncias criadas no LEIPhotos.java.
     */
    public LibrariesController(MainLibrary mainLib, TrashLibrary trashLib) {
        this.mainLib = mainLib;
        this.trashLib = trashLib;
    }

    @Override
    public Optional<IPhoto> importPhoto(String title, String pathToPhotoFile) {
        try {
            IPhoto newPhoto = PhotoFactory.INSTANCE.createPhoto(title, pathToPhotoFile);
            if (mainLib.addPhoto(newPhoto)) {
                return Optional.of(newPhoto);
            }
        } catch (FileNotFoundException e) {

            return Optional.empty();
        } catch (RuntimeException e) {
            return Optional.empty();
        }
        return Optional.empty();
    }

    @Override
    public void deletePhotos(Set<IPhoto> selectedPhotos) {
        for (IPhoto photo : selectedPhotos) {
            if (mainLib.deletePhoto(photo)) {
                trashLib.addPhoto(photo);
            }
        }
    }

    @Override
    public void emptyTrash() {
        trashLib.deleteAll();
    }

    @Override
    public void toggleFavourite(Set<IPhoto> selectedPhotos) {
        for (IPhoto photo : selectedPhotos) {
            if (mainLib.getPhotos().contains(photo)) {
                photo.toggleFavourite();
                mainLib.photoChanged(photo);
            }
        }
    }

    @Override
    public Iterable<IPhoto> getMatches(String regExp) {
        return mainLib.getMatches(regExp);
    }
}