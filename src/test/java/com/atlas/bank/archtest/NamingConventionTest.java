package com.atlas.bank.archtest;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

@AnalyzeClasses(
     packages = "com.atlas.bank",
     importOptions = ImportOption.DoNotIncludeTests.class // Excluye clases de test
)
public class NamingConventionTest {

     private JavaClasses importedClasses;

    @BeforeEach
    void setupVsCode() {
        importedClasses = new ClassFileImporter()
                .withImportOption(new ImportOption.DoNotIncludeTests())
                .importPackages("com.atlas.bank");
    }

    //Regla 1:  -- Cualquier clase que termine en controller--
    @ArchTest
    static final ArchRule controller_should_not_resed_in_rest_adapter =
         noClasses()
            .that().haveSimpleNameEndingWith("Controller")
            .should().resideInAPackage("..infraestructure.adapter.in.rest..")
            .because("Los controllers son adaptadores de entrada HTTP: "+
                            " su lugar es infraestructure/adapter/in/rest");

    @Test
    void domain_should_not_depend_on_security_test() {
        controller_should_not_resed_in_rest_adapter.check(importedClasses);
    }

    //Regla 2:  -- Cualquier clase que termine en en UseCase debe estar en application.port.in--
    @ArchTest
    static final ArchRule usecase_should_reside_in_application_port_in =
         classes()
            .that().haveSimpleNameEndingWith("UseCase")
            .should().resideInAPackage("..application.port.in..")
            .because("Los use case son puertos de entrada - viven en application/port/in");

    @Test
    void usecase_should_reside_in_application_port_in_test() {
        usecase_should_reside_in_application_port_in.check(importedClasses);
    }


    //Regla 3:  -- Todo lo que viva en appliaction.port.in debe ser una interfaz --
    @ArchTest
    static final ArchRule use_case_should_be_interfaces =
         classes()
            .that().resideInAPackage("..application.port.in..")
            .should().beInterfaces()
            .because("Los casos de uso deben ser contratos no implementaciones");

    @Test
    void use_case_should_be_interfaces_test() {
          use_case_should_be_interfaces.check(importedClasses);
    }

    //Regla 4:  -- Todo lo que viva en appliaction.port.in debe ser una interfaz --
    @ArchTest
    static final ArchRule port_out_should_be_interfaces =
         classes()
            .that().resideInAPackage("..application.port.out..")
            .should().beInterfaces()
            .because("Los puertos deben ser contratos no implementaciones");

    @Test
    void port_out_should_be_interfaces_test() {
          port_out_should_be_interfaces.check(importedClasses);
    }

}
