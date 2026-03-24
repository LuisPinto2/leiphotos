package leiphotos.domain.albums;

import java.util.*;
import leiphotos.domain.core.events.PhotoLibraryEvent;
import leiphotos.domain.facade.IPhoto;

public abstract class AAlbum implements IAlbum {

    private final String name;
    protected Set<IPhoto> photos;

    public AAlbum(String name) {
        this.name = name;
        this.photos = new LinkedHashSet<>();
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public int numberOfPhotos() {
        return photos.size();
    }

    @Override
    public List<IPhoto> getPhotos() {
        List<IPhoto> sortedList = new ArrayList<>(this.photos);
        sortedList.sort((p1, p2) -> p1.file().getPath().compareTo(p2.file().getPath()));
        return sortedList;
    }

    @Override
    public boolean addPhotos(Set<IPhoto> photosToAdd) {
        if (photosToAdd.isEmpty()) {
            return false;
        }
        return photos.addAll(photosToAdd);
    }

    @Override
    public boolean removePhotos(Set<IPhoto> photosToRemove) {
        if (photosToRemove.isEmpty()) {
            return false;
        }
        return photos.removeAll(photosToRemove);
    }

    @Override
    public void processEvent(PhotoLibraryEvent e) {
        if (e.is)
    }
}
