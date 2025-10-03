package com.stockscanner.security;

import dagger.hilt.InstallIn;
import dagger.hilt.codegen.OriginatingElement;
import dagger.hilt.components.SingletonComponent;
import dagger.hilt.internal.GeneratedEntryPoint;
import javax.annotation.processing.Generated;

@OriginatingElement(
    topLevelClass = SecurityAuditTest.class
)
@GeneratedEntryPoint
@InstallIn(SingletonComponent.class)
@Generated("dagger.hilt.processor.internal.root.TestInjectorGenerator")
public interface SecurityAuditTest_GeneratedInjector {
  void injectTest(SecurityAuditTest securityAuditTest);
}
