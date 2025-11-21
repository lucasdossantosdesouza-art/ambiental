package org.javers.core;

import org.javers.core.commit.CommitFactory;
import org.javers.core.diff.CustomDiffFactory;
import org.javers.core.json.JsonConverter;
import org.javers.core.metamodel.object.GlobalIdFactory;
import org.javers.core.metamodel.type.TypeMapper;
import org.javers.core.snapshot.GraphSnapshotFacade;
import org.javers.repository.api.JaversExtendedRepository;

class CustomJaversCore extends JaversCore {

    CustomJaversCore(CustomDiffFactory diffFactory, TypeMapper typeMapper, JsonConverter jsonConverter, CommitFactory commitFactory, JaversExtendedRepository repository, GraphSnapshotFacade graphSnapshotFacade, GlobalIdFactory globalIdFactory) {
    	super(diffFactory, typeMapper, jsonConverter, commitFactory, repository, graphSnapshotFacade, globalIdFactory);
    }

}
