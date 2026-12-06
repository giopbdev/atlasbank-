package com.atlas.bank.archtest;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

@AnalyzeClasses(
     packages = "com.atlas.bank",
     importOptions = ImportOption.DoNotIncludeTests.class
)
public class HexagonalArchittectureTest {

    private JavaClasses importedClasses;

    @BeforeEach
    void setupVsCode() {
        importedClasses = new ClassFileImporter()
                .withImportOption(new ImportOption.DoNotIncludeTests())
                .importPackages("com.atlas.bank");
    }

    // ── Regla 1: El dominio no conoce la infraestructura ──

    @ArchTest
    static final ArchRule domain_should_not_depend_on_infrastructure =
         noClasses()
            .that().resideInAPackage("..domain..")
            .should().dependOnClassesThat()
            .resideInAPackage("..infrastructure..")
            .because("El dominio es el núcleo puro — no puede conocer la existencia de adaptadores ni configuraciones");

    @Test
    void domain_should_not_depend_on_infrastructure_test() {
        domain_should_not_depend_on_infrastructure.check(importedClasses);
    }

    // --- Regla 2: El dominio no importa de la aplicacion

     @ArchTest
    static final ArchRule domain_should_not_depend_on_application =
         noClasses()
            .that().resideInAPackage("..domain..")
            .should().dependOnClassesThat()
            .resideInAPackage("..application..")
            .because("El dominio es autosuficiente - conoce use cases, commands ni services");

    @Test
    void domain_should_not_depend_on_aplication_test() {
        domain_should_not_depend_on_application.check(importedClasses);
    }

    // --- Regla 3: El dominio no importa de la aplicacion

    @ArchTest
    static final ArchRule application_should_not_depend_on_infrastructure =
         noClasses()
            .that().resideInAPackage("..application..")
            .should().dependOnClassesThat()
            .resideInAPackage("..infrastructure..")
            .because("La capa de aplicacion usa puertos (interfaces), nunca implementaciones concretas");

    @Test
    void application_should_not_depend_on_infrastructure_test() {
        application_should_not_depend_on_infrastructure.check(importedClasses);
    }

    // --- Regla 4: El dominio es Java Puro -sin Spring--

    @ArchTest
    static final ArchRule domain_should_not_depend_on_spring =
         noClasses()
            .that().resideInAPackage("..domain..")
            .should().dependOnClassesThat()
            .resideInAPackage("org.springframework..")
            .because("El dominio debe ser Java Puro - Testearlo no requiere Spring Context");

    @Test
    void domain_should_not_depend_on_spring_test() {
        application_should_not_depend_on_infrastructure.check(importedClasses);
    }


}
