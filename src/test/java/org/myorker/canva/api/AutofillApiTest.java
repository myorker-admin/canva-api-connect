

package org.myorker.canva.api;

import org.myorker.canva.ApiException;
import org.myorker.canva.model.CreateDesignAutofillJobRequest;
import org.myorker.canva.model.CreateDesignAutofillJobResponse;
import org.myorker.canva.model.GetDesignAutofillJobResponse;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * API tests for AutofillApi
 */
@Disabled
public class AutofillApiTest {

    private final AutofillApi api = new AutofillApi();

    /**
     * &lt;Warning&gt;  Soon, all brand template IDs will be updated to a new format. If your integration stores brand template IDs, you&#39;ll need to migrate to use the new IDs. After we implement this change, you&#39;ll have 6 months to migrate before the old IDs are removed.  &lt;/Warning&gt;  &lt;Note&gt;  To use this API, your integration must act on behalf of a user that&#39;s a member of a [Canva Enterprise](https://www.canva.com/enterprise/) organization.  &lt;/Note&gt;  Starts a new [asynchronous job](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints) to autofill a Canva design using a brand template and input data.  To get a list of input data fields, use the [Get brand template dataset API](https://www.canva.dev/docs/connect/api-reference/brand-templates/get-brand-template-dataset/).  Available data field types to autofill include:  - Images - Text - Charts    WARNING: Chart data fields are a [preview feature](https://www.canva.dev/docs/connect/#preview-apis). There might be unannounced breaking changes to this feature which won&#39;t produce a new API version.  &lt;Note&gt;  For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints). You can check the status and get the results of autofill jobs created with this API using the [Get design autofill job API](https://www.canva.dev/docs/connect/api-reference/autofills/get-design-autofill-job/).  &lt;/Note&gt;
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void createDesignAutofillJobTest() throws ApiException {
        CreateDesignAutofillJobRequest createDesignAutofillJobRequest = null;
        CreateDesignAutofillJobResponse response = api.createDesignAutofillJob(createDesignAutofillJobRequest);
        // TODO: test validations
    }

    /**
     * &lt;Note&gt;  To use this API, your integration must act on behalf of a user that&#39;s a member of a [Canva Enterprise](https://www.canva.com/enterprise/) organization.  &lt;/Note&gt;  Get the result of a design autofill job that was created using the [Create design autofill job API](https://www.canva.dev/docs/connect/api-reference/autofills/create-design-autofill-job/).  You might need to make multiple requests to this endpoint until you get a &#x60;success&#x60; or &#x60;failed&#x60; status. For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints).
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getDesignAutofillJobTest() throws ApiException {
        String jobId = null;
        GetDesignAutofillJobResponse response = api.getDesignAutofillJob(jobId);
        // TODO: test validations
    }

}
