package leiphotos.domain.albums;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import leiphotos.domain.core.Library;
import leiphotos.domain.core.MainLibrary;
import leiphotos.domain.facade.IPhoto;

/**
 * Implementação de um catálogo de álbuns
 */
public class AlbumsCatalog implements IAlbumsCatalog {

    private final Map<String, IAlbum> albums;
    private final Library library;

    /**
     * Construtor da classe
     * 
     * @param library A biblioteca de fotos
     * @requires library != null
     */
    public AlbumsCatalog(Library library) {
        this.albums = new TreeMap<>();
        this.library = library;
    }

    @Override
    public boolean createAlbum(String albumName) {
        if (containsAlbum(albumName)) {
            return false;
        }

        IAlbum newAlbum = new Album(albumName, (MainLibrary) this.library);
        albums.put(albumName, newAlbum);
        return true;
    }

    @Override
    public boolean deleteAlbum(String albumName) {
        if (!containsAlbum(albumName)) {
            return false;
        }
        albums.remove(albumName);
        return true;
    }

    @Override
    public boolean containsAlbum(String albumName) {
        return albums.containsKey(albumName);
    }

    @Override
    public boolean addPhotos(String albumName, Set<IPhoto> selectedPhotos) {
        if (!containsAlbum(albumName)) {
            return false;
        }
        return albums.get(albumName).addPhotos(selectedPhotos);
    }

    @Override
    public boolean removePhotos(String albumName, Set<IPhoto> selectedPhotos) {
        if (!containsAlbum(albumName)) {
            return false;
        }
        return albums.get(albumName).removePhotos(selectedPhotos);
    }

    @Override
    public List<IPhoto> getPhotos(String albumName) {
        if (!containsAlbum(albumName)) {
            return new ArrayList<>();
        }
        return albums.get(albumName).getPhotos();
    }

    @Override
    public Set<String> getAlbumsNames() {
        return new TreeSet<>(this.albums.keySet());
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n***** ALBUMS *****\n");

        for (IAlbum album : this.albums.values()) {
            sb.append("\n").append(album.toString());
        }

        return sb.toString();
    }
}
