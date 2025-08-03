package com.api.ehapi.model;


import lombok.Data;

/**
 * Model class corresponding to the 'auto_system_variable' table.
 * This table stores system-level configuration key-value pairs.
 */
@Data
public class AutoSystemVariable {

    /**
     * Corresponds to the 'id' column (Primary Key).
     */
    private Integer id;

    /**
     * Corresponds to the 'component' column.
     */
    private String component;

    /**
     * Corresponds to the 'component_like' column.
     */
    private String componentLike;

    /**
     * Corresponds to the 'profile' column.
     * The environment profile this variable applies to.
     */
    private String profile;

    /**
     * Corresponds to the 'config_key' column.
     * The key for the configuration variable.
     */
    private String configKey;

    /**
     * Corresponds to the 'value' column.
     * The value of the configuration variable.
     */
    private String value;

}
