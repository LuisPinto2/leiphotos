package leiphotos.domain.albums;

import java.util.List;
import java.util.Set;

import leiphotos.domain.facade.IPhoto;

/**
 * Interface que representa o catálogo de álbuns do sistema.
 * Gere a criação, remoção e manipulação de conteúdos dos álbuns.
 */
public interface IAlbumsCatalog {

    /**
     * Cria um novo álbum com o nome dado e junta-o ao catálogo,
     * se não existir nenhum com esse nome.
     * 
     * @param albumName O nome do álbum a criar
     * @requires albumName != null
     * @return true se o álbum foi criado, false c.c.
     */
    boolean createAlbum(String albumName);

    /**
     * Remove um álbum com o nome dado do catálogo, se existir.
     * 
     * @param albumName O nome do álbum a remover
     * @requires albumName != null
     * @return true se o álbum foi removido, false c.c.
     */
    boolean deleteAlbum(String albumName);

    /**
     * Indica se existe no catálogo um álbum com o nome dado.
     * 
     * @param albumName O nome do álbum a procurar
     * @requires albumName != null
     * @return true se o álbum existir no catálogo, false c.c.
     */
    boolean containsAlbum(String albumName);

    /**
     * Adiciona as fotos dadas ao álbum com o nome indicado.
     * 
     * @param albumName      O nome do álbum destino
     * @param selectedPhotos O conjunto de fotos a adicionar
     * @requires albumName != null && selectedPhotos != null
     * @return true se a operação for sucedida, false c.c.
     */
    boolean addPhotos(String albumName, Set<IPhoto> selectedPhotos);

    /**
     * Remove as fotos dadas do álbum com o nome indicado.
     * 
     * @param albumName      O nome do álbum de onde remover
     * @param selectedPhotos O conjunto de fotos a remover
     * @requires albumName != null && selectedPhotos != null
     * @return true se a remoção form sucedida, false c.c.
     */
    boolean removePhotos(String albumName, Set<IPhoto> selectedPhotos);

    /**
     * Obtém as fotos do álbum com o nome dado.
     * 
     * @param albumName O nome do álbum pretendido
     * @requires albumName != null
     * @ensures \result != null
     * @return A lista de fotos do álbum; Se o álbum não existir retorna uma lista
     *         vazia
     */
    List<IPhoto> getPhotos(String albumName);

    /**
     * Obtém os nomes de todos os álbuns existentes no catálogo
     * 
     * @ensures \result != null
     * @return Um conjunto com os nomes de todos os álbuns; Se o catálogo estiver
     *         vazio, retorna um conjunto sem elementos (vazio).
     */
    Set<String> getAlbumsNames();
}
