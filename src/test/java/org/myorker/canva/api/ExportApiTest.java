

package org.myorker.canva.api;

import org.myorker.canva.ApiException;
import org.myorker.canva.model.CreateDesignExportJobRequest;
import org.myorker.canva.model.CreateDesignExportJobResponse;
import org.myorker.canva.model.GetDesignExportJobResponse;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * API tests for ExportApi
 */
@Disabled
public class ExportApiTest {

    private final ExportApi api = new ExportApi();

    /**
     * Starts a new [asynchronous job](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints) to export a file from Canva. Once the exported file is generated, you can download it using the URL(s) provided. The download URLs are only valid for 24 hours.  The request requires the design ID and the exported file format type.  Supported file formats (and export file type values): PDF (&#x60;pdf&#x60;), JPG (&#x60;jpg&#x60;), PNG (&#x60;png&#x60;), GIF (&#x60;gif&#x60;), Microsoft PowerPoint (&#x60;pptx&#x60;), and MP4 (&#x60;mp4&#x60;).  &lt;Note&gt;  For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints). You can check the status and get the results of export jobs created with this API using the [Get design export job API](https://www.canva.dev/docs/connect/api-reference/exports/get-design-export-job/).  &lt;/Note&gt;
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void createDesignExportJobTest() throws ApiException {
        CreateDesignExportJobRequest createDesignExportJobRequest = null;
        CreateDesignExportJobResponse response = api.createDesignExportJob(createDesignExportJobRequest);
        // TODO: test validations
    }

    /**
     * Gets the result of a design export job that was created using the [Create design export job API](https://www.canva.dev/docs/connect/api-reference/exports/create-design-export-job/).  If the job is successful, the response includes an array of download URLs. Depending on the design type and export format, there is a download URL for each page in the design. The download URLs are only valid for 24 hours.  You might need to make multiple requests to this endpoint until you get a &#x60;success&#x60; or &#x60;failed&#x60; status. For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints).
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getDesignExportJobTest() throws ApiException {
        String exportId = null;
        GetDesignExportJobResponse response = api.getDesignExportJob(exportId);
        // TODO: test validations
    }

}
