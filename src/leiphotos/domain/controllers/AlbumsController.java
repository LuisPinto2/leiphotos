package leiphotos.domain.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;

import leiphotos.domain.albums.IAlbumsCatalog;
import leiphotos.domain.facade.IAlbumsController;
import leiphotos.domain.facade.IPhoto;

public class AlbumsController implements IAlbumsController {

    private final IAlbumsCatalog albumsCatalog;
    private String albumNome;

    public AlbumsController(IAlbumsCatalog albumsCatalog) {
        this.albumsCatalog = albumsCatalog;
        this.albumNome = null;
    }

    @Override
    public boolean createAlbum(String name) {
        return albumsCatalog.createAlbum(name);
    }

    @Override
    public void removeAlbum() {
        // Se está um album selecionado, apaga-o
        if (albumNome != null) {
            albumsCatalog.deleteAlbum(albumNome);
            albumNome = null; // Desseleciona o álbum apagado
        }
    }

    @Override
    public void selectAlbum(String name) {
        if (albumsCatalog.containsAlbum(name)) {
            this.albumNome = name;
        }
    }

    @Override
    public void addPhotos(Set<IPhoto> selectedPhotos) {
        if (albumNome != null) {
            albumsCatalog.addPhotos(albumNome, selectedPhotos);
        }
    }

    @Override
    public void removePhotos(Set<IPhoto> selectedPhotos) {
        if (albumNome != null) {
            albumsCatalog.removePhotos(albumNome, selectedPhotos);
        }
    }

    @Override
    public List<IPhoto> getPhotos() {
        if (albumNome == null) {
            return new ArrayList<>();
        }
        return albumsCatalog.getPhotos(albumNome);
    }

    @Override
    public Optional<String> getSelectedAlbum() {
        return Optional.ofNullable(albumNome); // ofNullable pois albumNome pode ser null
    }

    @Override
    public boolean createSmartAlbum(String name, Predicate<IPhoto> criteria) {
        return false; // TODO: Devemos criar um novo tipo no domínio para suportar álbuns dinâmicos
                      // (que se atualizam sozinhos via Predicate), ou a intenção é apenas criar um
                      // Album normal que seja preenchido inicialmente com as fotos que passam no
                      // filtro?
    }

    @Override
    public Set<String> getAlbumNames() {
        return albumsCatalog.getAlbumsNames();
    }

}