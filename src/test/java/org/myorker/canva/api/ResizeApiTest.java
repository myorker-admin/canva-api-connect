

package org.myorker.canva.api;

import org.myorker.canva.ApiException;
import org.myorker.canva.model.CreateDesignResizeJobRequest;
import org.myorker.canva.model.CreateDesignResizeJobResponse;
import org.myorker.canva.model.GetDesignResizeJobResponse;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * API tests for ResizeApi
 */
@Disabled
public class ResizeApiTest {

    private final ResizeApi api = new ResizeApi();

    /**
     * &lt;Note&gt;  To use this API, your integration must act on behalf of a user that&#39;s on a Canva plan with premium features (such as Canva Pro).  &lt;/Note&gt;  Starts a new [asynchronous job](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints) to create a resized copy of a design. The new resized design is added to the top level of the user&#39;s [projects](https://www.canva.com/help/find-designs-and-folders/) (&#x60;root&#x60; folder).  To resize a design into a new design, you can either:    - Use a preset design type.   - Set height and width dimensions for a custom design.  Note the following behaviors and restrictions when resizing designs: - Designs can be resized to a maximum area of 25,000,000 pixels squared. - Resizing designs using the Connect API always creates a new design. In-place resizing is currently not available in the Connect API, but can be done in the Canva UI. - Resizing a multi-page design results in all pages of the design being resized. Resizing a section of a design is only available in the Canva UI. - [Canva docs](https://www.canva.com/create/documents/) can&#39;t be resized, and other design types can&#39;t be resized to a Canva doc. - Canva Code designs can&#39;t be resized, and other design types can&#39;t be resized to a Canva Code design.  &lt;Note&gt; For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints). You can check the status and get the results of resize jobs created with this API using the [Get design resize job API](https://www.canva.dev/docs/connect/api-reference/resizes/get-design-resize-job/). &lt;/Note&gt;
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void createDesignResizeJobTest() throws ApiException {
        CreateDesignResizeJobRequest createDesignResizeJobRequest = null;
        CreateDesignResizeJobResponse response = api.createDesignResizeJob(createDesignResizeJobRequest);
        // TODO: test validations
    }

    /**
     * &lt;Note&gt;  To use this API, your integration must act on behalf of a user that&#39;s on a Canva plan with premium features (such as Canva Pro).  &lt;/Note&gt;  Gets the result of a design resize job that was created using the [Create design resize job API](https://www.canva.dev/docs/connect/api-reference/resizes/create-design-resize-job/).  If the job is successful, the response includes a summary of the new resized design, including its metadata.  You might need to make multiple requests to this endpoint until you get a &#x60;success&#x60; or &#x60;failed&#x60; status. For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints).
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getDesignResizeJobTest() throws ApiException {
        String jobId = null;
        GetDesignResizeJobResponse response = api.getDesignResizeJob(jobId);
        // TODO: test validations
    }

}
