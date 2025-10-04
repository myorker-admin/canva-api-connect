

package org.myorker.canva.api;

import org.myorker.canva.ApiException;
import org.myorker.canva.model.CreateDesignImportJobResponse;
import org.myorker.canva.model.CreateUrlImportJobRequest;
import org.myorker.canva.model.CreateUrlImportJobResponse;
import org.myorker.canva.model.DesignImportMetadata;

import java.io.File;
import org.myorker.canva.model.GetDesignImportJobResponse;
import org.myorker.canva.model.GetUrlImportJobResponse;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * API tests for DesignImportApi
 */
@Disabled
public class DesignImportApiTest {

    private final DesignImportApi api = new DesignImportApi();

    /**
     * Starts a new [asynchronous job](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints) to import an external file as a new design in Canva.  The request format for this endpoint has an &#x60;application/octet-stream&#x60; body of bytes, and the information about the import is provided using an &#x60;Import-Metadata&#x60; header.  Supported file types for imports are listed in [Design imports overview](https://www.canva.dev/docs/connect/api-reference/design-imports/#supported-file-types).  &lt;Note&gt;  For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints). You can check the status and get the results of design import jobs created with this API using the [Get design import job API](https://www.canva.dev/docs/connect/api-reference/design-imports/get-design-import-job/).  &lt;/Note&gt;
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void createDesignImportJobTest() throws ApiException {
        DesignImportMetadata importMetadata = null;
        File body = null;
        CreateDesignImportJobResponse response = api.createDesignImportJob(importMetadata, body);
        // TODO: test validations
    }

    /**
     * Starts a new [asynchronous job](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints) to import an external file from a URL as a new design in Canva.  Supported file types for imports are listed in [Design imports overview](https://www.canva.dev/docs/connect/api-reference/design-imports/#supported-file-types).  &lt;Note&gt;  For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints). You can check the status and get the results of design import jobs created with this API using the [Get URL import job API](https://www.canva.dev/docs/connect/api-reference/design-imports/get-url-import-job/).  &lt;/Note&gt;
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void createUrlImportJobTest() throws ApiException {
        CreateUrlImportJobRequest createUrlImportJobRequest = null;
        CreateUrlImportJobResponse response = api.createUrlImportJob(createUrlImportJobRequest);
        // TODO: test validations
    }

    /**
     * Gets the result of a design import job created using the [Create design import job API](https://www.canva.dev/docs/connect/api-reference/design-imports/create-design-import-job/).  You might need to make multiple requests to this endpoint until you get a &#x60;success&#x60; or &#x60;failed&#x60; status. For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints).
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getDesignImportJobTest() throws ApiException {
        String jobId = null;
        GetDesignImportJobResponse response = api.getDesignImportJob(jobId);
        // TODO: test validations
    }

    /**
     * Gets the result of a URL import job created using the [Create URL import job API](https://www.canva.dev/docs/connect/api-reference/design-imports/create-url-import-job/).  You might need to make multiple requests to this endpoint until you get a &#x60;success&#x60; or &#x60;failed&#x60; status. For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints).
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getUrlImportJobTest() throws ApiException {
        String jobId = null;
        GetUrlImportJobResponse response = api.getUrlImportJob(jobId);
        // TODO: test validations
    }

}
