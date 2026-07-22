package com.linkedin.metadata.config.search;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class IndexConfiguration {
  private String prefix;
  private DocIdsConfiguration docIds;
  private int minSearchFilterLength;

  // Reindex configuration flags
  private boolean enableSettingsReindex;
  private boolean enableMappingsReindex;

  // Index structure configuration
  private int numShards;
  private int numReplicas;
  private int numRetries;
  private int refreshIntervalSeconds;
  private int maxReindexHours;
  private String mainTokenizer;

  // Index limits
  private int maxArrayLength;
  private int maxObjectKeys;
  private int maxValueLength;

  /**
   * Max UTF-8 bytes for Elasticsearch / OpenSearch keyword terms ({@code ignore_above} and
   * structured-property value validation). Lucene rejects indexed keywords longer than 32,766
   * bytes; that is the default.
   */
  public static final int DEFAULT_KEYWORD_MAX_LENGTH = 32766;

  @Builder.Default private int keywordMaxLength = DEFAULT_KEYWORD_MAX_LENGTH;

  public String getFinalPrefix() {
    if (prefix == null || prefix.isEmpty()) {
      return "";
    } else {
      return prefix + "_";
    }
  }
}
