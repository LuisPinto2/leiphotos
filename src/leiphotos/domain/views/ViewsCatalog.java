package leiphotos.domain.views;

import java.util.EnumMap;
import java.util.Map;

import leiphotos.domain.core.MainLibrary;
import leiphotos.domain.core.TrashLibrary;
import leiphotos.domain.facade.IPhoto;
import leiphotos.domain.facade.ViewsType;

/**
 * Catálogo que gere as diferentes vistas (ILibraryView) da aplicação.
 * Implementa a interface IViewsCatalog.
 */
public class ViewsCatalog implements IViewsCatalog {

    // Map que guarda as instâncias das vistas (Main, Trash, etc.)
    private final Map<ViewsType, ILibraryView> views;

    /**
     * Construtor do catálogo.
     */
    public ViewsCatalog(MainLibrary mainLib, TrashLibrary trashLib) {
        this.views = new EnumMap<>(ViewsType.class);

        this.views.put(ViewsType.ALL_MAIN, new MainLibraryView(mainLib, p -> true));
        this.views.put(ViewsType.ALL_TRASH, new TrashLibraryView(trashLib, p -> true));
        this.views.put(ViewsType.FAVOURITES, new MainLibraryView(mainLib, IPhoto::isFavourite)); // O mesmo que p ->
                                                                                                 // p.isFavourite()
    }

    @Override
    public ILibraryView getView(ViewsType type) {
        return this.views.get(type);
    }
}
