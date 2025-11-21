package org.javers.core.graph;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.javers.common.exception.JaversException;
import org.javers.common.exception.JaversExceptionCode;
import org.javers.core.metamodel.type.TypeMapper;

@SuppressWarnings({ "unchecked" })
public class CustomLiveGraphFactory extends LiveGraphFactory {
    private final TypeMapper typeMapper;
    private final LiveCdoFactory liveCdoFactory;

    public CustomLiveGraphFactory(TypeMapper typeMapper, LiveCdoFactory liveCdoFactory) {
    	super(typeMapper, liveCdoFactory);
        this.typeMapper = typeMapper;
        this.liveCdoFactory = liveCdoFactory;
    }

    /* (non-Javadoc)
	 * @see org.javers.core.graph.LiveGraphFactory#createLiveGraph(java.lang.Object)
	 */
	@Override
	public LiveGraph createLiveGraph(Object handle) {
		try {
			Object wrappedHandle = wrapTopLevelContainer(handle);
			
			return new CustomObjectGraphBuilder(typeMapper, liveCdoFactory).buildGraph(wrappedHandle);
		} catch (Exception e) {
			throw new JaversException(JaversExceptionCode.RUNTIME_EXCEPTION);
		}
	}
    
    /* (non-Javadoc)
	 * @see org.javers.core.graph.LiveGraphFactory#wrapTopLevelContainer(java.lang.Object)
	 */
	private Object wrapTopLevelContainer(Object handle) throws Exception {
		if (handle instanceof Map) {
			return getMapWrapperType().getConstructor(Map.class).newInstance(handle);
		}
		if (handle instanceof List) {
			return getListWrapperType().getConstructor(List.class).newInstance(handle);
		}
		if (handle instanceof Set) {
			return getSetWrapperType().getConstructor(Set.class).newInstance(handle);
		}
		return handle;
	}
    
}
