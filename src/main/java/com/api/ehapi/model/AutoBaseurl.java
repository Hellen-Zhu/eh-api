package com.api.ehapi.model;

import lombok.Data;

/**
 * Model class corresponding to the 'auto_baseurl' table.
 * This table stores the base URLs for different services and profiles.
 */
@Data
public class AutoBaseurl {

    /**
     * Corresponds to the 'id' column (Primary Key).
     */
    private Integer id;

    /**
     * Corresponds to the 'service_name' column.
     */
    private String serviceName;

    /**
     * Corresponds to the 'profile_name' column.
     * e.g., dev, uat, prod
     */
    private String profileName;

    /**
     * Corresponds to the 'base_url' column.
     * e.g., http://api.example.com
     */
    private String baseUrl;

}
