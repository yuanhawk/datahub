package com.linkedin.metadata.config;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class StructuredPropertiesConfiguration {

  /**
   * Lucene keyword term limit (Elasticsearch / OpenSearch default). Used for structured-property
   * string value validation and {@code ignore_above} on structured-property keyword mappings.
   */
  public static final int DEFAULT_KEYWORD_MAX_LENGTH = 32766;

  /** Whether structured properties mappings are applied */
  private boolean enabled;

  /** Whether structured property values can be written */
  private boolean writeEnabled;

  /** Whether structured property mappings are applied in system update job */
  private boolean systemUpdateEnabled;

  /**
   * When true, structured property writes drop assignments whose definition entity does not exist,
   * logging a warning per dropped value. The write fails if no valid assignments remain.
   */
  private boolean dropMissingPropertyValuesWithWarning;

  /**
   * Max UTF-8 bytes for string-backed structured property values ({@code string}, {@code
   * rich_text}, {@code date}, {@code urn}) and matching {@code ignore_above} on their keyword
   * mappings. Defaults to the Lucene keyword term limit.
   */
  @Builder.Default private int keywordMaxLength = DEFAULT_KEYWORD_MAX_LENGTH;
}
