package leiphotos.domain.core.events;

import leiphotos.domain.facade.IPhoto;
import leiphotos.domain.core.Library;

public class PhotoRemovedLibraryEvent extends PhotoLibraryEvent {
    public PhotoRemovedLibraryEvent(IPhoto photo, Library lib) {
        super(photo, lib);
    }
}