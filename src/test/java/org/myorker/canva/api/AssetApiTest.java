

package org.myorker.canva.api;

import org.myorker.canva.ApiException;
import org.myorker.canva.model.AssetUploadMetadata;
import org.myorker.canva.model.CreateAssetUploadJobResponse;
import org.myorker.canva.model.CreateUrlAssetUploadJobRequest;
import org.myorker.canva.model.CreateUrlAssetUploadJobResponse;

import java.io.File;
import org.myorker.canva.model.GetAssetResponse;
import org.myorker.canva.model.GetAssetUploadJobResponse;
import org.myorker.canva.model.GetUrlAssetUploadJobResponse;
import org.myorker.canva.model.UpdateAssetRequest;
import org.myorker.canva.model.UpdateAssetResponse;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * API tests for AssetApi
 */
@Disabled
public class AssetApiTest {

    private final AssetApi api = new AssetApi();

    /**
     * Starts a new [asynchronous job](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints) to upload an asset to the user&#39;s content library. Supported file types for assets are listed in the [Assets API overview](https://www.canva.dev/docs/connect/api-reference/assets/).  The request format for this endpoint is an &#x60;application/octet-stream&#x60; body of bytes. Attach information about the upload using an &#x60;Asset-Upload-Metadata&#x60; header.   &lt;Note&gt;  For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints). You can check the status and get the results of asset upload jobs created with this API using the [Get asset upload job API](https://www.canva.dev/docs/connect/api-reference/assets/get-asset-upload-job/).  &lt;/Note&gt;
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void createAssetUploadJobTest() throws ApiException {
        AssetUploadMetadata assetUploadMetadata = null;
        File body = null;
        CreateAssetUploadJobResponse response = api.createAssetUploadJob(assetUploadMetadata, body);
        // TODO: test validations
    }

    /**
     * &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Starts a new [asynchronous job](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints) to upload an asset from a URL to the user&#39;s content library. Supported file types for assets are listed in the [Assets API overview](https://www.canva.dev/docs/connect/api-reference/assets/).  &lt;Note&gt;  Uploading a video asset from a URL is limited to a maximum 100MB file size. For importing larger video files, use the [Create asset upload job API](https://www.canva.dev/docs/connect/api-reference/assets/create-asset-upload-job/). &lt;/Note&gt;  &lt;Note&gt; For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints). You can check the status and get the results of asset upload jobs created with this API using the [Get asset upload job via URL API](https://www.canva.dev/docs/connect/api-reference/assets/get-url-asset-upload-job/). &lt;/Note&gt;
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void createUrlAssetUploadJobTest() throws ApiException {
        CreateUrlAssetUploadJobRequest createUrlAssetUploadJobRequest = null;
        CreateUrlAssetUploadJobResponse response = api.createUrlAssetUploadJob(createUrlAssetUploadJobRequest);
        // TODO: test validations
    }

    /**
     * You can delete an asset by specifying its &#x60;assetId&#x60;. This operation mirrors the behavior in the Canva UI. Deleting an item moves it to the trash. Deleting an asset doesn&#39;t remove it from designs that already use it.
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void deleteAssetTest() throws ApiException {
        String assetId = null;
        api.deleteAsset(assetId);
        // TODO: test validations
    }

    /**
     * You can retrieve the metadata of an asset by specifying its &#x60;assetId&#x60;.
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getAssetTest() throws ApiException {
        String assetId = null;
        GetAssetResponse response = api.getAsset(assetId);
        // TODO: test validations
    }

    /**
     * Get the result of an asset upload job that was created using the [Create asset upload job API](https://www.canva.dev/docs/connect/api-reference/assets/create-asset-upload-job/).  You might need to make multiple requests to this endpoint until you get a &#x60;success&#x60; or &#x60;failed&#x60; status. For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints).
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getAssetUploadJobTest() throws ApiException {
        String jobId = null;
        GetAssetUploadJobResponse response = api.getAssetUploadJob(jobId);
        // TODO: test validations
    }

    /**
     * &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Get the result of an asset upload job that was created using the [Create asset upload job via URL API](https://www.canva.dev/docs/connect/api-reference/assets/create-url-asset-upload-job/).  You might need to make multiple requests to this endpoint until you get a &#x60;success&#x60; or &#x60;failed&#x60; status. For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints).
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getUrlAssetUploadJobTest() throws ApiException {
        String jobId = null;
        GetUrlAssetUploadJobResponse response = api.getUrlAssetUploadJob(jobId);
        // TODO: test validations
    }

    /**
     * You can update the name and tags of an asset by specifying its &#x60;assetId&#x60;. Updating the tags replaces all existing tags of the asset.
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void updateAssetTest() throws ApiException {
        String assetId = null;
        UpdateAssetRequest updateAssetRequest = null;
        UpdateAssetResponse response = api.updateAsset(assetId, updateAssetRequest);
        // TODO: test validations
    }

}
