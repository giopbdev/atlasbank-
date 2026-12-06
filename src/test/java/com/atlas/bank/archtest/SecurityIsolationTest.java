package com.atlas.bank.archtest;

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
     importOptions = ImportOption.DoNotIncludeTests.class
)
public class SecurityIsolationTest {

 private JavaClasses importedClasses;

    @BeforeEach
    void setupVsCode() {
        importedClasses = new ClassFileImporter()
                .withImportOption(new ImportOption.DoNotIncludeTests())
                .importPackages("com.atlas.bank");
    }

    // ── Regla 1: El dominio no conoce Spring Security ──

    @ArchTest
    static final ArchRule domain_should_not_depend_on_security =
         noClasses()
            .that().resideInAPackage("..domain..")
            .should().dependOnClassesThat()
            .resideInAPackage("org.springframework.security..")
            .because("La seguridad es un adapter de infraestructura - el dominio no sabe que Keyloak existe");

    @Test
    void domain_should_not_depend_on_security_test() {
        domain_should_not_depend_on_security.check(importedClasses);
    }

    // ── Regla 2: La aplicacion  no conoce Spring Security ──

    @ArchTest
    static final ArchRule application_should_not_depend_on_security =
         noClasses()
            .that().resideInAPackage("..domain..")
            .should().dependOnClassesThat()
            .resideInAPackage("org.springframework.security..")
            .because("La autorizacion se debe resolver en el adapter antes de invocar el caso de uso ");

    @Test
    void application_should_not_depend_on_security_test() {
        application_should_not_depend_on_security.check(importedClasses);
    }

}
