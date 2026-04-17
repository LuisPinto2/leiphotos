package leiphotos.domain.views;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

import leiphotos.domain.facade.IPhoto;
import leiphotos.domain.facade.ViewsType;
import leiphotos.domain.core.MainLibrary;
import leiphotos.domain.core.events.PhotoLibraryEvent;
import leiphotos.utils.Listener;

/**
 * Vista sobre a MainLibrary que mantém uma cache atualizada através de eventos.
 */
public class MainLibraryView extends ALibraryView implements Listener<PhotoLibraryEvent> {

    private List<IPhoto> cache;

    /**
     * Construtor da vista principal
     * 
     * @param library A biblioteca principal (MainLibrary)
     * @param filter  O predicado que define que fotos aparecem nesta vista
     * @requires library != null && filter != null
     */
    public MainLibraryView(MainLibrary library, Predicate<IPhoto> filter) {
        super(library, filter);

        // Inicializa a cache com o estado atual da library
        updateCache();

        // Regista-se como listener da library para manter a cache atualizada
        library.registerListener(this);

        if (filter.toString().contains("isFavourite")) {
            this.type = ViewsType.FAVOURITES;
        } else {
            this.type = ViewsType.ALL_MAIN;
        }
    }

    /**
     * Atualiza a cache interna recorrendo à lógica de filtragem e ordenação
     * definida na classe pai (ALibraryView)
     */
    private void updateCache() {
        // Usar o getPhotos() da superclasse que já faz o stream, filter e compare
        this.cache = new ArrayList<>(super.getPhotos());
    }

    @Override
    public void setComparator(Comparator<IPhoto> c) {
        super.setComparator(c);
        updateCache();
    }

    @Override
    public int numberOfPhotos() {
        return this.cache.size();
    }

    @Override
    public List<IPhoto> getPhotos() {
        return new ArrayList<>(this.cache);
    }

    @Override
    public void processEvent(PhotoLibraryEvent e) {
        updateCache();
    }

    @Override
    public List<IPhoto> getMatches(String regexp) {
        // Em vez de ir à library, procurar na cache (já filtrada e ordenada)
        return this.cache.stream()
                .filter(p -> p.matches(regexp))
                .toList();
    }
}