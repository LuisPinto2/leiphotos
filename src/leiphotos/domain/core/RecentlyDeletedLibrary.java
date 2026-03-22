package leiphotos.domain.core;

import java.util.*;
import leiphotos.domain.facade.IPhoto;


/**
 * Implementação que apaga fotos após X tempo no lixo.
 * A verificação só ocorre se já passou determinado tempo desde a última limpeza.
 */
public class RecentlyDeletedLibrary extends ATrashLibrary {

    private long lastCleanupTime;
    private final long checkInterval; // Tempo entre verificações
    private final long maxPhotoAge;    // Tempo de vida da foto no lixo
    private final Map<IPhoto, Long> arrivalTimes;

    public RecentlyDeletedLibrary(long checkInterval, long maxPhotoAge) {
        this.checkInterval = checkInterval;
        this.maxPhotoAge = maxPhotoAge;
        this.lastCleanupTime = System.currentTimeMillis();
        this.arrivalTimes = new HashMap<>();
    }

    @Override
    public boolean addPhoto(IPhoto photo) {
        if (photo != null && !trashPhotos.contains(photo)) {
            trashPhotos.add(photo);
            arrivalTimes.put(photo, System.currentTimeMillis());
            return true;
        }
        return false;
    }

    @Override
    public boolean deletePhoto(IPhoto photo) {
        if (trashPhotos.remove(photo)) {
            arrivalTimes.remove(photo);
            return true;
        }
        return false;
    }

    @Override
    public int getNumberOfPhotos() {
        return trashPhotos.size();
    }

    @Override
    public Collection<IPhoto> getMatches(String regexp) {
        List<IPhoto> matches = new ArrayList<>();
        for (IPhoto p : trashPhotos) {
            if (p.matches(regexp)) {
                matches.add(p);
            }
        }
        return matches;
    }

    // metodos do ATrashLibrary

    @Override
    protected boolean cleaningTime() {
        long now = System.currentTimeMillis();
        return (now - lastCleanupTime) >= checkInterval;
    }


    @Override
    protected void clean() {
        long now = System.currentTimeMillis();
    
        Iterator<IPhoto> it = trashPhotos.iterator();
        while (it.hasNext()) {
            IPhoto photo = it.next();
            long addedAt = arrivalTimes.getOrDefault(photo, 0L);
            
            if ((now - addedAt) >= maxPhotoAge) {
                it.remove();
                arrivalTimes.remove(photo);
            }
        }
        this.lastCleanupTime = now;
    }
}