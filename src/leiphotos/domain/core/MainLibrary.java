package leiphotos.domain.core;

import java.util.*;
import leiphotos.domain.facade.IPhoto;
import leiphotos.domain.core.events.*;
import leiphotos.utils.AbsSubject;




/**
 * Implementação de uma biblioteca principal que notifica observadores
 * sobre adições, remoções e alterações de fotos.
 */
public class MainLibrary extends AbsSubject<PhotoLibraryEvent> implements Library {

    private List<IPhoto> photos;

    public MainLibrary() {
        this.photos = new ArrayList<>();
    }

    @Override
    public int getNumberOfPhotos() {
        return photos.size();
    }

    @Override
    public boolean addPhoto(IPhoto photo) {
        if (photo != null && !photos.contains(photo)) {
            photos.add(photo);
            emitEvent(new PhotoLibraryEvent(photo, this) {}); 
            return true;
        }
        return false;
    }

    @Override
    public boolean deletePhoto(IPhoto photo) {
        if (photo != null && photos.contains(photo)) {
            photos.remove(photo);
            emitEvent(new PhotoLibraryEvent(photo, this) {});
            return true;
        }
        return false;
    }

    public void photoChanged(IPhoto photo) {
        if (photos.contains(photo)) {
            emitEvent(new PhotoLibraryEvent(photo, this) {});
        }
    }

    @Override
    public Collection<IPhoto> getPhotos() {
        return new ArrayList<>(this.photos);
    }

    @Override
    public Collection<IPhoto> getMatches(String regexp) {
        List<IPhoto> matches = new ArrayList<>();
        for (IPhoto p : photos) {
            if (p.matches(regexp)) {
                matches.add(p);
            }
        }
        return matches;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("BiBlioteca com ").append(getNumberOfPhotos()).append(" fotos:\n");
        for (IPhoto p : photos) {
            sb.append("- ").append(p.toString()).append("\n");
        }
        return sb.toString();
    }
}
