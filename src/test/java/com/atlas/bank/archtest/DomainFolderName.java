package com.atlas.bank.archtest;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.lang.CompositeArchRule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

@AnalyzeClasses(
        packages = "com.atlas.bank",
        importOptions = ImportOption.DoNotIncludeTests.class)
public class DomainFolderName {

    private JavaClasses importedClasses;

    @BeforeEach
    void setupVsCode() {
        importedClasses = new ClassFileImporter()
                .withImportOption(new ImportOption.DoNotIncludeTests())
                .importPackages("com.atlas.bank");
    }


    @ArchTest
    static final ArchRule domain_should_have_foder_structure =
            CompositeArchRule.of(
                            classes()
                                    .that()
                                    .resideInAPackage("..domain.model..")
                                    .should()
                                    .resideInAPackage("..domain.model..")
                                    .allowEmptyShould(false)
                                    .because("El folder Service es mandatorio en model"))
                    .and(
                            classes()
                                    .that()
                                    .resideInAPackage("..domain.service..")
                                    .should()
                                    .resideInAPackage("..domain.service..")
                                    .allowEmptyShould(false)
                                    .because("El folder Service es mandatorio en domain"))
                    .and(
                            classes()
                                    .that()
                                    .resideInAPackage("..domain.exception..")
                                    .should()
                                    .resideInAPackage("..domain.exception..")
                                    .allowEmptyShould(false)
                                    .because("El folder exception es mandatorio en domain"));

    @Test
    void domain_should_have_foder_structure_test() {
          domain_should_have_foder_structure.check(importedClasses);
    }
}
