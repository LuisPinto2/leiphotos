package leiphotos.domain.views;

import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import leiphotos.domain.facade.IPhoto;
import leiphotos.domain.core.Library;

/**
 * Classe abstrata ALibraryView com uma implementação esqueleto de ILibraryView.
 * Baseada num predicado para filtrar fotos e num critério de ordenação.
 */
public abstract class ALibraryView implements ILibraryView {

    protected Library library;
    protected Comparator<IPhoto> comparador;
    private Predicate<IPhoto> predicado;

    /**
     * Construtor da vista.
     * @param library A biblioteca a que a vista se refere.
     * @param filterPredicate O predicado que indica se uma foto pertence à vista.
     */
    public ALibraryView(Library library, Predicate<IPhoto> predicado) {
        this.library = library;
        this.predicado = predicado;
        
   this.comparador = (p1, p2) -> Long.compare(p1.size(), p2.size());

    }

    @Override
    public void setComparator(Comparator<IPhoto> c) {
        this.comparador = c;
    }

    @Override
    public int numberOfPhotos() {
        return library.getPhotos().size();
    }

    @Override
    public List<IPhoto> getPhotos() {
        return library.getPhotos().stream()
                .filter(predicado)
                .sorted(comparador)
                .collect(Collectors.toList());
    }

    @Override
    public List<IPhoto> getMatches(String regexp) {
        return library.getMatches(regexp).stream()
                .filter(predicado)
                .sorted(comparador)
                .collect(Collectors.toList());
    }
}