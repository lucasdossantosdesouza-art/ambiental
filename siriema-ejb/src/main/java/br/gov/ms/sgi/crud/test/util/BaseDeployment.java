package br.gov.ms.sgi.crud.test.util;

import java.io.File;

import org.jboss.shrinkwrap.api.Archive;
import org.jboss.shrinkwrap.api.ArchivePaths;
import org.jboss.shrinkwrap.api.ShrinkWrap;
import org.jboss.shrinkwrap.api.spec.EnterpriseArchive;
import org.jboss.shrinkwrap.api.spec.JavaArchive;
import org.jboss.shrinkwrap.resolver.api.maven.Maven;

public abstract class BaseDeployment {
	private static final String BEANS_XML = "../siriema-jpa/src/main/resources/META-INF/beans.xml";
	private static final String LOGGER_XML = "log4j.xml";
	private static final String PERSISTENCE_XML = "test-persistence.xml";
	private static final String RESOURCES_XML = "test-glassfish-resources.xml";
	
    protected EnterpriseArchive ear = ShrinkWrap.create(EnterpriseArchive.class, "application.ear");
    protected JavaArchive jar = ShrinkWrap.create(JavaArchive.class, "test.jar");

    public BaseDeployment() {
		 jar.addAsManifestResource(new File(BEANS_XML), ArchivePaths.create("beans.xml"))
			.addAsManifestResource(PERSISTENCE_XML, ArchivePaths.create("persistence.xml"))
			.addAsResource(LOGGER_XML, ArchivePaths.create("log4j.xml"))
			.addClasses(SGIDepedencyResolver.getInstance().getBaseClasses())
			.addClasses(SGIDepedencyResolver.getInstance().getAuditClasses());
		
		 File[] libraries = Maven.resolver().loadPomFromClassLoaderResource("test-pom.xml")
					.importCompileAndRuntimeDependencies().resolve().withClassPathResolution(false).withoutTransitivity().asFile();

		 ear.addAsModule(jar)
			.addAsLibraries(libraries)
			.addAsManifestResource(RESOURCES_XML, ArchivePaths.create("glassfish-resources.xml"));
    }
    
    public Archive<?> create() {
		System.out.println(jar.toString(true));
		System.out.println("----------------------------------------------------------------");
		System.out.println(ear.toString(true));
        return ear;
    }
}
