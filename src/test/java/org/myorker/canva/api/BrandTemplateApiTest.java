

package org.myorker.canva.api;

import org.myorker.canva.ApiException;
import org.myorker.canva.model.DatasetFilter;
import org.myorker.canva.model.GetBrandTemplateDatasetResponse;
import org.myorker.canva.model.GetBrandTemplateResponse;
import org.myorker.canva.model.ListBrandTemplatesResponse;
import org.myorker.canva.model.OwnershipType;
import org.myorker.canva.model.SortByType;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * API tests for BrandTemplateApi
 */
@Disabled
public class BrandTemplateApiTest {

    private final BrandTemplateApi api = new BrandTemplateApi();

    /**
     * &lt;Warning&gt;  Soon, all brand template IDs will be updated to a new format. If your integration stores brand template IDs, you&#39;ll need to migrate to use the new IDs. After we implement this change, you&#39;ll have 6 months to migrate before the old IDs are removed.  &lt;/Warning&gt;  &lt;Note&gt;  To use this API, your integration must act on behalf of a user that&#39;s a member of a [Canva Enterprise](https://www.canva.com/enterprise/) organization.  &lt;/Note&gt;  Retrieves the metadata for a brand template.
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getBrandTemplateTest() throws ApiException {
        String brandTemplateId = null;
        GetBrandTemplateResponse response = api.getBrandTemplate(brandTemplateId);
        // TODO: test validations
    }

    /**
     * &lt;Warning&gt;  Soon, all brand template IDs will be updated to a new format. If your integration stores brand template IDs, you&#39;ll need to migrate to use the new IDs. After we implement this change, you&#39;ll have 6 months to migrate before the old IDs are removed.  &lt;/Warning&gt;  &lt;Note&gt;  To use this API, your integration must act on behalf of a user that&#39;s a member of a [Canva Enterprise](https://www.canva.com/enterprise/) organization.  &lt;/Note&gt;  Gets the dataset definition of a brand template. If the brand template contains autofill data fields, this API returns an object with the data field names and the type of data they accept.  Available data field types include:  - Images - Text - Charts  You can autofill a brand template using the [Create a design autofill job API](https://www.canva.dev/docs/connect/api-reference/autofills/create-design-autofill-job/).  WARNING: Chart data fields are a [preview feature](https://www.canva.dev/docs/connect/#preview-apis). There might be unannounced breaking changes to this feature which won&#39;t produce a new API version.
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getBrandTemplateDatasetTest() throws ApiException {
        String brandTemplateId = null;
        GetBrandTemplateDatasetResponse response = api.getBrandTemplateDataset(brandTemplateId);
        // TODO: test validations
    }

    /**
     * &lt;Warning&gt;  Soon, all brand template IDs will be updated to a new format. If your integration stores brand template IDs, you&#39;ll need to migrate to use the new IDs. After we implement this change, you&#39;ll have 6 months to migrate before the old IDs are removed.  &lt;/Warning&gt;  &lt;Note&gt;  To use this API, your integration must act on behalf of a user that&#39;s a member of a [Canva Enterprise](https://www.canva.com/enterprise/) organization.  &lt;/Note&gt;  Get a list of the [brand templates](https://www.canva.com/help/publish-team-template/) the user has access to.
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void listBrandTemplatesTest() throws ApiException {
        String query = null;
        String continuation = null;
        OwnershipType ownership = null;
        SortByType sortBy = null;
        DatasetFilter dataset = null;
        ListBrandTemplatesResponse response = api.listBrandTemplates(query, continuation, ownership, sortBy, dataset);
        // TODO: test validations
    }

}
