package leiphotos.domain.controllers;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import leiphotos.domain.facade.IPhoto;
import leiphotos.domain.facade.IViewsController;
import leiphotos.domain.facade.ViewsType;
import leiphotos.domain.views.ILibraryView;
import leiphotos.domain.views.IViewsCatalog;

/**
 * Controlador responsável por gerir o acesso às diferentes vistas das
 * bibliotecas.
 * Faz a ponte entre a UI e o catálogo de vistas.
 */
public class ViewsController implements IViewsController {

    private final IViewsCatalog viewsCatalog;

    /**
     * Constrói um ViewsController.
     * 
     * @param viewsCatalog O catálogo que contém as vistas configuradas
     * @requires viewsCatalog != null
     */
    public ViewsController(IViewsCatalog viewsCatalog) {
        this.viewsCatalog = viewsCatalog;
    }

    @Override
    public List<IPhoto> getPhotos(ViewsType viewType) {
        ILibraryView view = this.viewsCatalog.getView(viewType);

        return view != null ? view.getPhotos() : new ArrayList<>();
    }

    @Override
    public List<IPhoto> getMatches(ViewsType viewType, String regexp) {
        ILibraryView view = this.viewsCatalog.getView(viewType);

        return view != null ? view.getMatches(regexp) : new ArrayList<>();
    }

    @Override
    public void setSortingCriteria(ViewsType v, Comparator<IPhoto> criteria) {
        ILibraryView view = this.viewsCatalog.getView(v);

        if (view != null && criteria != null) {
            view.setComparator(criteria);
        }
    }

    @Override
    public String toString() {
        return "***** VIEWS *****\n" + viewsCatalog.toString();
    }
}
