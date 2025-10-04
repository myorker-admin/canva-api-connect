

package org.myorker.canva.api;

import org.myorker.canva.ApiException;
import org.myorker.canva.model.CreateDesignRequest;
import org.myorker.canva.model.CreateDesignResponse;
import org.myorker.canva.model.GetDesignExportFormatsResponse;
import org.myorker.canva.model.GetDesignPagesResponse;
import org.myorker.canva.model.GetDesignResponse;
import org.myorker.canva.model.GetListDesignResponse;
import org.myorker.canva.model.OwnershipType;
import org.myorker.canva.model.SortByType;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * API tests for DesignApi
 */
@Disabled
public class DesignApiTest {

    private final DesignApi api = new DesignApi();

    /**
     * Creates a new Canva design. To create a new design, you can either:  - Use a preset design type. - Set height and width dimensions for a custom design.  Additionally, you can also provide the &#x60;asset_id&#x60; of an asset in the user&#39;s [projects](https://www.canva.com/help/find-designs-and-folders/) to add to the new design. Currently, this only supports image assets. To list the assets in a folder in the user&#39;s projects, use the [List folder items API](https://www.canva.dev/docs/connect/api-reference/folders/list-folder-items/).  NOTE: Blank designs created with this API are automatically deleted if they&#39;re not edited within 7 days. These blank designs bypass the user&#39;s Canva trash and are permanently deleted.
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void createDesignTest() throws ApiException {
        CreateDesignRequest createDesignRequest = null;
        CreateDesignResponse response = api.createDesign(createDesignRequest);
        // TODO: test validations
    }

    /**
     * Gets the metadata for a design. This includes owner information, URLs for editing and viewing, and thumbnail information.
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getDesignTest() throws ApiException {
        String designId = null;
        GetDesignResponse response = api.getDesign(designId);
        // TODO: test validations
    }

    /**
     * &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Lists the available file formats for [exporting a design](https://www.canva.dev/docs/connect/api-reference/exports/create-design-export-job/).
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getDesignExportFormatsTest() throws ApiException {
        String designId = null;
        GetDesignExportFormatsResponse response = api.getDesignExportFormats(designId);
        // TODO: test validations
    }

    /**
     * &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Lists metadata for pages in a design, such as page-specific thumbnails.  For the specified design, you can provide &#x60;offset&#x60; and &#x60;limit&#x60; values to specify the range of pages to return.  NOTE: Some design types don&#39;t have pages (for example, Canva docs).
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getDesignPagesTest() throws ApiException {
        String designId = null;
        Integer offset = null;
        Integer limit = null;
        GetDesignPagesResponse response = api.getDesignPages(designId, offset, limit);
        // TODO: test validations
    }

    /**
     * Lists metadata for all the designs in a Canva user&#39;s [projects](https://www.canva.com/help/find-designs-and-folders/). You can also:  - Use search terms to filter the listed designs. - Show designs either created by, or shared with the user. - Sort the results.
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void listDesignsTest() throws ApiException {
        String query = null;
        String continuation = null;
        OwnershipType ownership = null;
        SortByType sortBy = null;
        GetListDesignResponse response = api.listDesigns(query, continuation, ownership, sortBy);
        // TODO: test validations
    }

}
