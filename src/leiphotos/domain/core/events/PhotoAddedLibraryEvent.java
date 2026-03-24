package leiphotos.domain.core.events;

import leiphotos.domain.facade.IPhoto;
import leiphotos.domain.core.Library;

public class PhotoAddedLibraryEvent extends PhotoLibraryEvent {
    public PhotoAddedLibraryEvent(IPhoto photo, Library lib) {
        super(photo, lib);
    }
}
