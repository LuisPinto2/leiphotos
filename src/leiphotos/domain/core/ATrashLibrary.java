package leiphotos.domain.core;

import java.util.*;

import leiphotos.domain.facade.IPhoto;

/**
 * Classe abstrata que serve de base para bibliotecas de lixo.
 * Guarda as fotos removidas temporariamente.
 */
public abstract class ATrashLibrary implements TrashLibrary {

    protected List<IPhoto> trashPhotos;

    public ATrashLibrary() {
        this.trashPhotos = new ArrayList<>();
    }

    protected abstract boolean cleaningTime();
    
    protected abstract void clean();


    @Override
    public Collection<IPhoto> getPhotos() {
        if (cleaningTime()) {
            clean();
        }
        return new ArrayList<>(this.trashPhotos);
    }

    @Override
    public boolean deleteAll() {
        if (trashPhotos.isEmpty()) {
            return false;
        }
        trashPhotos.clear();
        return true;
    }

}