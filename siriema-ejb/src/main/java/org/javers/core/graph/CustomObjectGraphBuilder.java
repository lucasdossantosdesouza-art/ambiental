package org.javers.core.graph;

import static org.javers.common.validation.Validate.argumentIsNotNull;

import java.util.List;

import org.javers.common.collections.Predicate;
import org.javers.core.metamodel.clazz.ManagedClass;
import org.javers.core.metamodel.object.Cdo;
import org.javers.core.metamodel.object.ValueObjectId;
import org.javers.core.metamodel.property.Property;
import org.javers.core.metamodel.type.CustomListType;
import org.javers.core.metamodel.type.EnumerableType;
import org.javers.core.metamodel.type.JaversType;
import org.javers.core.metamodel.type.ListType;
import org.javers.core.metamodel.type.TypeMapper;

public class CustomObjectGraphBuilder extends ObjectGraphBuilder {
    private boolean built;
    private final TypeMapper typeMapper;
    private final EdgeBuilder edgeBuilder;
    private final NodeReuser nodeReuser = new NodeReuser();

    public CustomObjectGraphBuilder(TypeMapper typeMapper, CdoFactory cdoFactory) {
    	super(typeMapper, cdoFactory);
    	this.typeMapper = typeMapper;
    	this.edgeBuilder = new EdgeBuilder(typeMapper, nodeReuser, cdoFactory);
    }

    /* (non-Javadoc)
	 * @see org.javers.core.graph.ObjectGraphBuilder#buildGraph(java.lang.Object)
	 */
	public LiveGraph buildGraph(Object handle) {
		argumentIsNotNull(handle);

		Cdo cdo = edgeBuilder.asCdo(handle, null);
		// logger.debug("building objectGraph for handle [{}] ...",cdo);

		ObjectNode root = edgeBuilder.buildNodeStub(cdo);

		// we can't use recursion here, it could cause StackOverflow for large graphs
		while (nodeReuser.hasMoreStubs()) {
			ObjectNode stub = nodeReuser.pollStub();
			if (stub.getManagedClass().getClientsClass().equals(root.getManagedClass().getClientsClass())
					|| stub.getGlobalId() instanceof ValueObjectId) {
				buildEdges(stub); // edgeBuilder should append new stubs to queue
			}
		}

		switchToBuilt();
		return new LiveGraph(root, nodeReuser.nodes());
	}

    /* (non-Javadoc)
	 * @see org.javers.core.graph.ObjectGraphBuilder#buildEdges(org.javers.core.graph.ObjectNode)
	 */
    private void buildEdges(ObjectNode nodeStub) {
        nodeReuser.saveForReuse(nodeStub);
        buildSingleEdges(nodeStub);
        buildMultiEdges(nodeStub);
    }

    /* (non-Javadoc)
	 * @see org.javers.core.graph.ObjectGraphBuilder#buildSingleEdges(org.javers.core.graph.ObjectNode)
	 */
    private void buildSingleEdges(ObjectNode node) {
        for (Property singleRef : getSingleReferences(node.getManagedClass())) {
            if (node.isNull(singleRef)) {
                continue;
            }

            SingleEdge edge = edgeBuilder.buildSingleEdge(node, singleRef);

            node.addEdge(edge);
        }
    }
    
    /* (non-Javadoc)
	 * @see org.javers.core.graph.ObjectGraphBuilder#getSingleReferences(org.javers.core.metamodel.clazz.ManagedClass)
	 */
    private List<Property> getSingleReferences(ManagedClass managedClass) {
        return managedClass.getProperties(new Predicate<Property>() {
            public boolean apply(Property property) {
                return (typeMapper.isEntityReferenceOrValueObject(property));
            }
        });
    }
    
    /* (non-Javadoc)
	 * @see org.javers.core.graph.ObjectGraphBuilder#buildMultiEdges(org.javers.core.graph.ObjectNode)
	 */
    private void buildMultiEdges(ObjectNode node) {
        for (Property containerProperty : getNonEmptyEnumerablesWithManagedClasses(node))  {
            EnumerableType enumerableType = typeMapper.getPropertyType(containerProperty);
            
            if (enumerableType instanceof ListType) {
            	enumerableType = new CustomListType(List.class);
            }

            //looks like we have Container or Map with Entity references or Value Objects
            MultiEdge multiEdge = edgeBuilder.createMultiEdge(containerProperty, enumerableType, node);
            
            node.addEdge(multiEdge);
        }
    }
    
    /* (non-Javadoc)
	 * @see org.javers.core.graph.ObjectGraphBuilder#buildSingleEdges(org.javers.core.graph.ObjectNode)
	 */
    private List<Property> getNonEmptyEnumerablesWithManagedClasses(final ObjectNode node) {
        return node.getManagedClass().getProperties(new Predicate<Property>() {
            public boolean apply(Property property) {
                JaversType javersType = typeMapper.getPropertyType(property);
                if (! (javersType instanceof EnumerableType)) {
                    return false;
                }
                EnumerableType enumerableType = (EnumerableType)javersType;

                Object container = node.getPropertyValue(property);
                if (enumerableType.isEmpty(container)) {
                    return false;
                }

                if (node.isNull(property)) {
                    return false;
                }
                return (typeMapper.isContainerOfManagedClasses(enumerableType) ||
                        typeMapper.isMapWithManagedClass(enumerableType)
                  );
            }
        });
    }
    
    /* (non-Javadoc)
	 * @see org.javers.core.graph.ObjectGraphBuilder#buildSingleEdges()
	 */
    private void switchToBuilt() {
        if (built){
            throw new IllegalStateException("ObjectGraphBuilder is a stateful builder (not a Service)");
        }
        built = true;
    }
    
}
