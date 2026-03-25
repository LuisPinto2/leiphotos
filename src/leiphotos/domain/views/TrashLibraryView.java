package leiphotos.domain.views;

import java.util.function.Predicate;
import leiphotos.domain.facade.IPhoto;
import leiphotos.domain.core.TrashLibrary;

/**
 * Vista sobre a TrashLibrary. 
 * A responsabilidade de filtrar quais as fotos do lixo que aparecem
 * é desta classe, através do predicado recebido.
 */
public class TrashLibraryView extends ALibraryView {

    /**
     * Construtor da TrashLibraryView.
     * @param library A biblioteca a que a vista se refere.
     * @param filter O predicado que decide se uma foto do lixo aparece nesta vista.
     */
    public TrashLibraryView(TrashLibrary library, Predicate<IPhoto> filter) {
        super(library, filter);
    }
}