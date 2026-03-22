package leiphotos.domain.core;

import java.util.*;
import leiphotos.domain.facade.IPhoto;
import leiphotos.domain.core.events.*;
import leiphotos.utils.AbsSubject;
import leiphotos.utils.Event;

/**
 * Implementação de uma biblioteca principal que notifica observadores
 * sobre adições, remoções e alterações de fotos.
 */
public class MainLibrary extends AbsSubject<PhotoLibraryEvent> implements Library {

    // Lista para guardar as instâncias de IPhoto
    private List<IPhoto> photos;

    public MainLibrary() {
        super(); // Inicializar estruturas da superclasse (AbsSubject<E>)
        this.photos = new ArrayList<>();
    }

    @Override
    public int getNumberOfPhotos() {
        return photos.size();
    }

    @Override
    public boolean addPhoto(IPhoto photo) {
        if (!photos.contains(photo)) {
            photos.add(photo);
            // TODO: 1. MainLibrary está na package core e PhotoLibraryEvent está na package
            // event
            // Como o construtor da classe dada não é public o java não permite instanciá-la
            // em MainLibrary
            // Deve PhotoLibraryEvent ter um construtor public?
            // TODO: 2. MainLibrary não tem dependência para PhotoLibraryEvent, só para
            // AbsSubject<E>
            // Devemos implementar MainLibrary como AbsSubject<Event> em vez de
            // AbsSubject<PhotoLibraryEvent>?
            emitEvent(new PhotoLibraryEvent(photo, this));
            return true;
        }
        return false;
    }

    @Override
    public boolean deletePhoto(IPhoto photo) {
        if (photo != null && photos.contains(photo)) {
            photos.remove(photo);
            emitEvent(new PhotoLibraryEvent(photo, this));
            return true;
        }
        return false;
    }

    /**
     * Notifica os observers de que uma foto específica foi alterada
     * 
     * @param photo A foto que foi alterada
     * @requires photo != null
     * @return Se a alteração na foto foi notificada
     */
    public boolean photoChanged(IPhoto photo) {
        if (photos.contains(photo)) {
            emitEvent(new PhotoLibraryEvent(photo, this));
            return true;
        }
        return false;
    }

    @Override
    public Collection<IPhoto> getPhotos() {
        return new ArrayList<>(this.photos);
    }

    @Override
    public Collection<IPhoto> getMatches(String regexp) {
        List<IPhoto> matches = new ArrayList<>();
        for (IPhoto p : this.photos) {
            if (p.matches(regexp)) {
                matches.add(p);
            }
        }
        return matches;
    }

    @Override
    public String toString() {
        List<IPhoto> sortedPhotos = new ArrayList<>(this.photos);

        // Ordenar alfabeticamente os paths das fotos
        sortedPhotos.sort((p1, p2) -> p1.file().getPath().compareTo(p2.file().getPath()));

        StringBuilder sb = new StringBuilder();

        sb.append("***** MAIN PHOTO LIBRARY: ")
                .append(getNumberOfPhotos())
                .append(" photos *****\n");

        for (IPhoto p : sortedPhotos) {
            sb.append(p.toString()).append("\n");
        }
        return sb.toString();
    }
}
