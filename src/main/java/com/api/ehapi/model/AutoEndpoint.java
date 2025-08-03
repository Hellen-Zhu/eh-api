package com.api.ehapi.model;

import lombok.Data;

/**
 * Model class corresponding to the 'auto_endpoint' table.
 * This table stores information about individual API endpoints.
 */
@Data
public class AutoEndpoint {

    /**
     * Corresponds to the 'id' column (Primary Key).
     */
    private Integer id;

    /**
     * Corresponds to the 'component' column.
     */
    private String component;

    /**
     * Corresponds to the 'path' column.
     * e.g., /users/{userId}
     */
    private String path;

    /**
     * Corresponds to the 'method' column.
     * e.g., GET, POST, PUT
     */
    private String method;

    /**
     * Corresponds to the 'class_name' column.
     * The fully qualified name of the class that handles this endpoint.
     */
    private String className;

    /**
     * Corresponds to the 'service_name' column.
     * The name of the microservice this endpoint belongs to.
     */
    private String serviceName;

    /**
     * Corresponds to the 'qa_owner' column.
     * The person responsible for testing this endpoint.
     */
    private String qaOwner;

}