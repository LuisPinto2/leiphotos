package leiphotos.domain.views;

import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

import leiphotos.domain.facade.IPhoto;
import leiphotos.domain.facade.ViewsType;
import leiphotos.domain.core.Library;

/**
 * Classe abstrata ALibraryView com uma implementação esqueleto de ILibraryView.
 * Baseada num predicado para filtrar fotos e num critério de ordenação.
 */
public abstract class ALibraryView implements ILibraryView {

    protected Library library;
    protected Comparator<IPhoto> comparator;
    protected ViewsType type;
    private Predicate<IPhoto> filter;

    /**
     * Construtor da vista.
     * 
     * @param library A biblioteca original
     * @param filter  O predicado que indica se uma foto pertence à vista
     * @requires library != null && filter != null
     */
    protected ALibraryView(Library library, Predicate<IPhoto> filter) {
        this.library = library;
        this.filter = filter;

        // Ordenação por omissão: crescente em tamanho da foto
        this.comparator = (p1, p2) -> Long.compare(p1.size(), p2.size());
    }

    @Override
    public void setComparator(Comparator<IPhoto> c) {
        this.comparator = c;
    }

    @Override
    public int numberOfPhotos() {
        return getPhotos().size();
    }

    @Override
    public List<IPhoto> getPhotos() {
        return library.getPhotos().stream() // Faz uma stream
                .filter(filter) // Verifica se fotos pertencem à vista
                .sorted(comparator) // Compara os tamanhos das fotos que "sobreviveram"
                .toList(); // Coloca as fotos dentro de uma List<IPhoto>
    }

    @Override
    public List<IPhoto> getMatches(String regexp) {
        return library.getMatches(regexp).stream() // Devolve apenas as fotos que fazem match
                .filter(filter)
                .sorted(comparator)
                .toList();
    }

    // Dentro de leiphotos.domain.views.ALibraryView.java

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("***** VIEW ").append(this.type).append(": ")
                .append(this.numberOfPhotos()).append(" photos *****");

        for (IPhoto p : this.getPhotos()) {
            sb.append("\n").append(p.file().getPath().replace("\\", "/"));
        }

        return sb.toString();
    }
}