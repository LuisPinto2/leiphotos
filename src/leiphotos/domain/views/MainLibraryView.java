package leiphotos.domain.views;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import leiphotos.domain.facade.IPhoto;
import leiphotos.domain.core.MainLibrary;
import leiphotos.domain.core.events.PhotoLibraryEvent;
import leiphotos.utils.Listener;

/**
 * Vista sobre a MainLibrary que mantém uma cache atualizada através de eventos.
 */
public class MainLibraryView extends ALibraryView implements Listener<PhotoLibraryEvent> {

    private List<IPhoto> cache;

    public MainLibraryView(MainLibrary library, Predicate<IPhoto> predicado) {
        super(library, predicado);
        library.registerListener(this);
        updateCache();
    }

    private void updateCache() {
        this.cache = library.getPhotos().stream()
                .filter(predicado)
                .sorted(comparador)
                .collect(Collectors.toList());
    }

    @Override
    public List<IPhoto> getPhotos() {
        return new ArrayList<>(this.cache);
    }

    @Override
    public void setComparator(Comparator<IPhoto> c) {
        super.setComparator(c);
        updateCache();
    }


    @Override
    public void processEvent(PhotoLibraryEvent e) {
        updateCache();
    }
}