package leiphotos.domain.views;

import java.util.function.Predicate;
import leiphotos.domain.facade.IPhoto;
import leiphotos.domain.core.TrashLibrary;

/**
 * Vista sobre a TrashLibrary (biblioteca de lixo).
 * Permite visualizar um subconjunto de fotos removidas.
 */
public class TrashLibraryView extends ALibraryView {

    /**
     * Constrói uma nova vista do lixo.
     * 
     * @param trashLibrary A instância que contém as fotos removidas.
     * @param filter       O predicado que decide se uma foto do lixo aparece nesta
     *                     vista.
     * @requires trashLibrary != null && filter != null
     */
    public TrashLibraryView(TrashLibrary trashLibrary, Predicate<IPhoto> filter) {
        super(trashLibrary, filter);
        this.type = leiphotos.domain.facade.ViewsType.ALL_TRASH;
    }
}