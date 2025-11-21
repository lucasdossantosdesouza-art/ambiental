package org.javers.core.metamodel.type;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.javers.common.collections.EnumerableFunction;
import org.javers.common.validation.Validate;
import org.javers.core.metamodel.object.CustomEnumeratorContext;
import org.javers.core.metamodel.object.OwnerContext;

import br.gov.ms.sgi.crud.diff.DiffAsValueObject;

@SuppressWarnings({ "rawtypes", "unchecked" })
public class CustomListType extends ListType {

	public CustomListType(Type baseJavaType) {
		super(baseJavaType);
	}
	
	@Override
    public Object map(Object sourceList_, EnumerableFunction mapFunction, OwnerContext owner) {
        Validate.argumentsAreNotNull(sourceList_, mapFunction, owner);
        List sourceList = (List)sourceList_;
        List targetList = new ArrayList(sourceList.size());

        CustomEnumeratorContext enumeratorContext = new CustomEnumeratorContext();
        owner.setEnumeratorContext(enumeratorContext);

        for (Object sourceVal : sourceList){
        	if (sourceVal instanceof DiffAsValueObject) {
				enumeratorContext.setPath(String.valueOf(((DiffAsValueObject) sourceVal).diffsum()));        		
        	}
            targetList.add(mapFunction.apply(sourceVal, owner));
        }
        return Collections.unmodifiableList(targetList);
    }

}
