package leiphotos.domain.views;

import java.util.EnumMap;
import java.util.Map;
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
    public ViewsCatalog() {
        this.views = new EnumMap<>(ViewsType.class);
    }

    /**
     * // TODO: Não sei se é suposto existir
     * Método auxiliar que regista uma vista no catálogo associada a um tipo.
     * 
     * @param type O tipo da vista (MAIN, TRASH...)
     * @param view A instância da vista
     * @requires type != null && view != null
     */
    public void addView(ViewsType type, ILibraryView view) {
        this.views.put(type, view);
    }

    @Override
    public ILibraryView getView(ViewsType type) {
        return this.views.get(type);
    }
}
