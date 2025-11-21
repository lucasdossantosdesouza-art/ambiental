package org.javers.core.diff;

import static org.javers.core.diff.DiffBuilder.diff;

import java.util.List;

import org.javers.common.collections.Consumer;
import org.javers.common.collections.Optional;
import org.javers.core.JaversCoreConfiguration;
import org.javers.core.commit.CommitMetadata;
import org.javers.core.diff.appenders.NodeChangeAppender;
import org.javers.core.diff.appenders.PropertyChangeAppender;
import org.javers.core.graph.CustomLiveGraphFactory;
import org.javers.core.metamodel.property.Property;
import org.javers.core.metamodel.type.JaversType;
import org.javers.core.metamodel.type.TypeMapper;

@SuppressWarnings({ "rawtypes", "unused" })
public class CustomDiffFactory extends DiffFactory {
	
    private final NodeMatcher nodeMatcher = new NodeMatcher();
    private final TypeMapper typeMapper;
    private final List<PropertyChangeAppender> propertyChangeAppender;

	public CustomDiffFactory(TypeMapper typeMapper, List<NodeChangeAppender> nodeChangeAppenders, List<PropertyChangeAppender> propertyChangeAppender, CustomLiveGraphFactory graphFactory, JaversCoreConfiguration javersCoreConfiguration) {
		super(typeMapper, nodeChangeAppenders, propertyChangeAppender, graphFactory, javersCoreConfiguration);
        this.typeMapper = typeMapper;
		this.propertyChangeAppender = propertyChangeAppender;
    }
    
    /* (non-Javadoc)
	 * @see org.javers.core.diff.DiffFactory#createAndAppendChanges(org.javers.core.diff.GraphPair, org.javers.common.collections.Optional<CommitMetadata>)
	 */
    private Diff createAndAppendChanges(GraphPair graphPair, Optional<CommitMetadata> commitMetadata) {
        DiffBuilder diff = diff();

        //calculate property-to-property diff
        for (NodePair pair : nodeMatcher.match(graphPair)) {
            appendPropertyChanges(diff, pair, commitMetadata);
        }

        return diff.build();
    }
    
    /* (non-Javadoc)
	 * @see org.javers.core.diff.DiffFactory#appendPropertyChanges(org.javers.core.diff.DiffBuilder, org.javers.core.diff.NodePair, org.javers.common.collections.Optional<CommitMetadata>)
	 */
	private void appendPropertyChanges(DiffBuilder diff, NodePair pair, final Optional<CommitMetadata> commitMetadata) {
        List<Property> nodeProperties = pair.getProperties();
        for (Property property : nodeProperties) {

            //optimization, skip all appenders if null on both sides
            if (pair.isNullOnBothSides(property)) {
                continue;
            }

            JaversType javersType = typeMapper.getPropertyType(property);

            appendChanges(diff, pair, property, javersType, commitMetadata);
        }
    }

    /* (non-Javadoc)
	 * @see org.javers.core.diff.DiffFactory#appendChanges(org.javers.core.diff.DiffBuilder, org.javers.core.diff.NodePair, org.javers.core.metamodel.property.Property, org.javers.core.metamodel.type.JaversType, org.javers.common.collections.Optional<CommitMetadata>)
	 */
    private void appendChanges(DiffBuilder diff, NodePair pair, Property property, JaversType javersType, Optional<CommitMetadata> commitMetadata) {
        for (PropertyChangeAppender appender : propertyChangeAppender) {
            if (! appender.supports(javersType)){
                continue;
            }

            final Change change = appender.calculateChanges(pair, property);
            if (change != null) {
                diff.addChange(change, pair.getRight().wrappedCdo());

                commitMetadata.ifPresent(new Consumer<CommitMetadata>() {
                    public void consume(CommitMetadata cm) {
                        change.bindToCommit(cm);
                    }
                });
            }
            break;
        }
    }
    
}
