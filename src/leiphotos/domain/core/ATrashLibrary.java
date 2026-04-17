package leiphotos.domain.core;

import java.util.*;

import leiphotos.domain.facade.IPhoto;

/**
 * Classe abstrata que serve de base para bibliotecas de lixo.
 * Guarda as fotos removidas temporariamente.
 */
public abstract class ATrashLibrary implements TrashLibrary {

    protected List<IPhoto> trashPhotos;

    protected ATrashLibrary() {
        this.trashPhotos = new ArrayList<>();
    }

    // Não implementa cleaningTime() nem clean() para não forçar
    // todas as futuras possíveis lixeiras a adotar uma mesma maneira
    // de limpar a lixeira

    protected abstract boolean cleaningTime();

    protected abstract void clean();

    @Override
    public int getNumberOfPhotos() {
        return trashPhotos.size();
    }

    @Override
    public boolean addPhoto(IPhoto photo) {
        if (!trashPhotos.contains(photo)) {
            trashPhotos.add(photo);
            return true;
        }
        return false;
    }

    @Override
    public boolean deletePhoto(IPhoto photo) {
        if (trashPhotos.contains(photo)) {
            trashPhotos.remove(photo);
            return true;
        }
        return false;
    }

    @Override
    public Collection<IPhoto> getPhotos() {
        if (cleaningTime()) {
            clean();
        }
        return new ArrayList<>(this.trashPhotos);
    }

    @Override
    public Collection<IPhoto> getMatches(String regexp) {
        List<IPhoto> matches = new ArrayList<>();
        for (IPhoto p : this.trashPhotos) {
            if (p.matches(regexp)) {
                matches.add(p);
            }
        }
        return matches;
    }

    @Override
    public boolean deleteAll() {
        if (trashPhotos.isEmpty()) {
            return false;
        }
        trashPhotos.clear();
        return true;
    }

    @Override
    public String toString() {
        List<IPhoto> sortedPhotos = new ArrayList<>(this.trashPhotos);

        sortedPhotos.sort((p1, p2) -> p1.file().getPath().compareTo(p2.file().getPath()));

        StringBuilder sb = new StringBuilder();
        sb.append("***** TRASH PHOTO LIBRARY: ")
                .append(getNumberOfPhotos())
                .append(" photos *****\n");

        for (IPhoto p : sortedPhotos) {
            sb.append(p.toString()).append("\n");
        }
        return sb.toString();
    }

}