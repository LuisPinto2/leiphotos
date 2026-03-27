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
    private String AlbumNome;

    public AlbumsController(IAlbumsCatalog albumsCatalog) {
        this.albumsCatalog = albumsCatalog;
        this.AlbumNome = null;
    }

    @Override
    public boolean createAlbum(String name) {
        return albumsCatalog.createAlbum(name);
    }

    @Override
    public void removeAlbum() {
        if (AlbumNome != null) {
            albumsCatalog.deleteAlbum(AlbumNome);
            AlbumNome = null;
        }
    }

    @Override
    public void selectAlbum(String name) {
        if (albumsCatalog.containsAlbum(name)) {
            this.AlbumNome = name;
        }
    }

    @Override
    public void addPhotos(Set<IPhoto> selectedPhotos) {
        if (AlbumNome != null) {
            albumsCatalog.addPhotos(AlbumNome, selectedPhotos);
        }
    }

    @Override
    public void removePhotos(Set<IPhoto> selectedPhotos) {
        if (AlbumNome != null) {
            albumsCatalog.removePhotos(AlbumNome, selectedPhotos);
        }
    }

    @Override
    public List<IPhoto> getPhotos() {
        if (AlbumNome == null) {
            return new ArrayList<>();
        }
        return albumsCatalog.getPhotos(AlbumNome);
    }

    @Override
    public Optional<String> getSelectedAlbum() {
        return Optional.ofNullable(AlbumNome);
    }

    @Override
    public boolean createSmartAlbum(String name, Predicate<IPhoto> criteria) {
        return false; 
    }

    @Override
    public Set<String> getAlbumNames() { 
        return albumsCatalog.getAlbumsNames();
    }

}