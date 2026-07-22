package com.linkedin.metadata.config;

import org.testng.Assert;
import org.testng.annotations.Test;

public class StructuredPropertiesConfigurationTest {

  @Test
  public void testKeywordMaxLength_Default() {
    StructuredPropertiesConfiguration fromNoArgs = new StructuredPropertiesConfiguration();
    Assert.assertEquals(
        fromNoArgs.getKeywordMaxLength(),
        StructuredPropertiesConfiguration.DEFAULT_KEYWORD_MAX_LENGTH);

    StructuredPropertiesConfiguration fromBuilder =
        StructuredPropertiesConfiguration.builder().build();
    Assert.assertEquals(
        fromBuilder.getKeywordMaxLength(),
        StructuredPropertiesConfiguration.DEFAULT_KEYWORD_MAX_LENGTH);
  }
}
