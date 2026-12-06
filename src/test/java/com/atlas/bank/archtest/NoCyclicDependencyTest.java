package com.atlas.bank.archtest;
import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.library.dependencies.SlicesRuleDefinition.slices;;

@AnalyzeClasses(
     packages = "com.atlas.bank",
     importOptions = ImportOption.DoNotIncludeTests.class
)
public class NoCyclicDependencyTest {


    private JavaClasses importedClasses;

    @BeforeEach
    void setupVsCode() {
        importedClasses = new ClassFileImporter()
                .withImportOption(new ImportOption.DoNotIncludeTests())
                .importPackages("com.atlas.bank");
    }



    @ArchTest
    static final ArchRule domain_modules_shoud_be_free_of_cycles =slices()
                 .matching("com.atlas.bank.domain.model.(*)..")
                 .should().beFreeOfCycles()
                 .because("Los modulos de dominio (account, transaction coustumer"
                                  +" no pueden depender circularmente");

   @Test
   void domain_modules_shoud_be_free_of_cycles_test(){
       domain_modules_shoud_be_free_of_cycles.check(importedClasses);
   }

   @ArchTest
   static final ArchRule layers_should_be_free_of_cyles = slices()
                   .matching("com.atlas.bank.(*)..")
                   .should().beFreeOfCycles()
                   .because("domain, application, e infraestructure"+
                                    "no pueden tener dependecnias circulares");

   @Test
   void layers_should_be_free_of_cyles_test(){
      layers_should_be_free_of_cyles.check(importedClasses);
   }
   
}
