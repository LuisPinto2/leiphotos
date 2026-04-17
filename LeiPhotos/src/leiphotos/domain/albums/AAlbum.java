package leiphotos.domain.albums;

import java.util.*;
import leiphotos.domain.core.events.PhotoLibraryEvent;
import leiphotos.domain.core.events.PhotoRemovedLibraryEvent;
import leiphotos.domain.facade.IPhoto;

public abstract class AAlbum implements IAlbum {

    private final String name;
    protected Set<IPhoto> photos;

    protected AAlbum(String name) {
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
        if (e instanceof PhotoRemovedLibraryEvent) {
            // A foto foi apagada, remover do álbum
            this.photos.remove(e.getPhoto());
        }
        /**
         * Não se trata aqui caso seja added ou changed pois:
         * Added: Não queremos que uma foto que acabou de ser tirada apareça no álbum
         * Changed: A foto continua a ser a mesma, não precisa de ser adicionada
         * É no entanto necessário fazer o removed pois:
         * Removed: Se a foto é apagada do dispositivo não deve ficar no álbum
         */
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("***** Album ").append(this.name)
                .append(": ").append(this.getPhotos().size()).append(" photos *****");

        // Listagem dos paths das fotos
        for (IPhoto p : this.getPhotos()) {
            sb.append("\n").append(p.file().getPath().replace("\\", "/"));
        }

        sb.append("\n");
        return sb.toString();
    }
}
