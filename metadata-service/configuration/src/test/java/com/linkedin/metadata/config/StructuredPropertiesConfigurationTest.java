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

  @Test
  public void testKeywordMaxLength_Configurable() {
    StructuredPropertiesConfiguration fromBuilder =
        StructuredPropertiesConfiguration.builder().keywordMaxLength(1024).build();
    Assert.assertEquals(fromBuilder.getKeywordMaxLength(), 1024);

    StructuredPropertiesConfiguration fromSetter = new StructuredPropertiesConfiguration();
    fromSetter.setKeywordMaxLength(2048);
    Assert.assertEquals(fromSetter.getKeywordMaxLength(), 2048);
  }
}
