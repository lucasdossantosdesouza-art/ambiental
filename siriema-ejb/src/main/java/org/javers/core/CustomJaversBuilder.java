package org.javers.core;

import java.util.Collection;

import org.javers.common.collections.Lists;
import org.javers.common.date.DefaultDateProvider;
import org.javers.core.commit.CommitFactoryModule;
import org.javers.core.diff.CustomDiffFactory;
import org.javers.core.graph.CustomLiveGraphFactory;
import org.javers.core.graph.CustomObjectGraphBuilder;
import org.javers.core.graph.LiveCdoFactory;
import org.javers.core.json.JsonConverterBuilder;
import org.javers.core.metamodel.object.GlobalIdFactory;
import org.javers.core.metamodel.object.SnapshotFactory;
import org.javers.core.metamodel.type.TypeFactory;
import org.javers.core.metamodel.type.TypeMapper;
import org.javers.core.pico.InstantiatingModule;
import org.javers.core.pico.JaversModule;
import org.javers.core.snapshot.GraphSnapshotModule;

@SuppressWarnings({ "rawtypes", "unchecked" })
public class CustomJaversBuilder extends JaversBuilder {
	
    public static CustomJaversBuilder javers() {
        return new CustomJaversBuilder();
    }
    
	protected CustomJaversBuilder() {
		
        bootContainer();
		
		addModule(new InstantiatingModule(getContainer()) {
			@Override
			protected Collection<Class> getImplementations() {
				return (Collection) Lists.asList(
		                CustomJaversCore.class,
		                CustomLiveGraphFactory.class,
		                CustomObjectGraphBuilder.class,
		                TypeMapper.class,
		                JsonConverterBuilder.class,
		                TypeFactory.class,
		                JaversCoreConfiguration.class,
		                SnapshotFactory.class,
		                LiveCdoFactory.class,
		                GlobalIdFactory.class,
		                DefaultDateProvider.class);
			}
		});
		
		addModule(new JaversModule() {
			@Override
			public Collection<Class> getComponents() {
		        return (Collection) Lists.asList(
		                CustomDiffFactory.class
		        );
			}
		});
		
        addModule(new CommitFactoryModule(getContainer()));
        addModule(new GraphSnapshotModule(getContainer()));
	}

    /* (non-Javadoc)
	 * @see org.javers.core.JaversBuilder#assembleJaversInstance()
	 */
	@Override
	protected Javers assembleJaversInstance() {
		super.assembleJaversInstance();
		return getContainerComponent(CustomJaversCore.class);
	}
	
}
