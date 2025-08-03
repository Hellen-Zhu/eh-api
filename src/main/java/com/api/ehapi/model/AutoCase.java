package com.api.ehapi.model;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * Model class corresponding to the 'auto_case' table.
 * This table stores the details of an automated test case.
 */
@Data
public class AutoCase {

    /**
     * Corresponds to the 'id' column (Primary Key).
     */
    private Integer id;

    /**
     * Corresponds to the 'enable' column.
     * Whether this test case is enabled.
     */
    private Boolean enable;

    /**
     * Corresponds to the 'is_e2e' column.
     * Whether this is an end-to-end test.
     */
    private Boolean isE2e;

    /**
     * Corresponds to the 'is_sanity' column.
     * Whether this is a sanity test.
     */
    private String isSanity; // Kept as String as per schema

    /**
     * Corresponds to the 'component' column.
     */
    private String component;

    /**
     * Corresponds to the 'component_like' column.
     */
    private String componentLike;

    /**
     * Corresponds to the 'scenario' column.
     * The test scenario or user story.
     */
    private String scenario;

    /**
     * Corresponds to the 'issue_key' column.
     * e.g., a JIRA ticket number.
     */
    private String issueKey;

    /**
     * Corresponds to the 'description' column.
     * A detailed description of the test case.
     */
    private String description;

    /**
     * Corresponds to the 'label' column.
     * Tags or labels for the test case.
     */
    private String label;

    /**
     * Corresponds to the 'path' column.
     * The API path for the test.
     */
    private String path;

    /**
     * Corresponds to the 'method' column.
     * The HTTP method for the test (e.g., GET, POST).
     */
    private String method;

    /**
     * Corresponds to the 'profile_name' column.
     * The environment profile to run this test against.
     */
    private String profileName;

    /**
     * Corresponds to the 'parameter' column.
     * A JSON string containing test parameters.
     */
    private String parameter;

    /**
     * Corresponds to the 'update_at' column.
     * The timestamp of the last update.
     */
    private LocalDateTime updateAt;

}
