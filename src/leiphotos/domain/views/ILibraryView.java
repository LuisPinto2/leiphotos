package leiphotos.domain.views;

import java.util.Comparator;
import java.util.List;
import leiphotos.domain.facade.IPhoto;

/**
 * Interface que representa vistas de bibliotecas.
 * Uma vista permite filtrar e ordenar fotos de uma biblioteca original.
 */
public interface ILibraryView {

    /**
     * Permite definir o critério de ordenação usado na vista.
     * @param c O comparador que define a ordem das fotos.
     */
    void setComparator(Comparator<IPhoto> c);

    /**
     * Dá o número de fotos que pertencem à vista.
     * @return O total de fotos filtradas.
     */
    int numberOfPhotos();

    /**
     * Dá as fotos na vista pela ordem determinada pelo critério de ordenação corrente.
     * @return Lista de fotos filtradas e ordenadas.
     */
    List<IPhoto> getPhotos();

    /**
     * Dá as fotos na vista que fazem match com a expressão regular dada, 
     * pela ordem determinada pelo critério de ordenação corrente.
     * @param regexp A expressão regular para filtrar as fotos (ex: pelo nome).
     * @return Lista de fotos que fazem match com a regexp.
     */
    List<IPhoto> getMatches(String regexp);
}