

package org.myorker.canva.api;

import org.myorker.canva.ApiCallback;
import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.ApiResponse;
import org.myorker.canva.Configuration;
import org.myorker.canva.Pair;

import com.google.gson.reflect.TypeToken;


import org.myorker.canva.model.DatasetFilter;
import org.myorker.canva.model.GetBrandTemplateDatasetResponse;
import org.myorker.canva.model.GetBrandTemplateResponse;
import org.myorker.canva.model.ListBrandTemplatesResponse;
import org.myorker.canva.model.OwnershipType;
import org.myorker.canva.model.SortByType;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BrandTemplateApi {
    private ApiClient localVarApiClient;
    private int localHostIndex;
    private String localCustomBaseUrl;

    public BrandTemplateApi() {
        this(Configuration.getDefaultApiClient());
    }

    public BrandTemplateApi(ApiClient apiClient) {
        this.localVarApiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return localVarApiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.localVarApiClient = apiClient;
    }

    public int getHostIndex() {
        return localHostIndex;
    }

    public void setHostIndex(int hostIndex) {
        this.localHostIndex = hostIndex;
    }

    public String getCustomBaseUrl() {
        return localCustomBaseUrl;
    }

    public void setCustomBaseUrl(String customBaseUrl) {
        this.localCustomBaseUrl = customBaseUrl;
    }

    /**
     * Build call for getBrandTemplate
     * @param brandTemplateId The brand template ID. (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call getBrandTemplateCall(@javax.annotation.Nonnull String brandTemplateId, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/brand-templates/{brandTemplateId}"
            .replace("{" + "brandTemplateId" + "}", localVarApiClient.escapeString(brandTemplateId.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "oauthAuthCode" };
        return localVarApiClient.buildCall(basePath, localVarPath, "GET", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call getBrandTemplateValidateBeforeCall(@javax.annotation.Nonnull String brandTemplateId, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'brandTemplateId' is set
        if (brandTemplateId == null) {
            throw new ApiException("Missing the required parameter 'brandTemplateId' when calling getBrandTemplate(Async)");
        }

        return getBrandTemplateCall(brandTemplateId, _callback);

    }

    /**
     * 
     * &lt;Warning&gt;  Soon, all brand template IDs will be updated to a new format. If your integration stores brand template IDs, you&#39;ll need to migrate to use the new IDs. After we implement this change, you&#39;ll have 6 months to migrate before the old IDs are removed.  &lt;/Warning&gt;  &lt;Note&gt;  To use this API, your integration must act on behalf of a user that&#39;s a member of a [Canva Enterprise](https://www.canva.com/enterprise/) organization.  &lt;/Note&gt;  Retrieves the metadata for a brand template.
     * @param brandTemplateId The brand template ID. (required)
     * @return GetBrandTemplateResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public GetBrandTemplateResponse getBrandTemplate(@javax.annotation.Nonnull String brandTemplateId) throws ApiException {
        ApiResponse<GetBrandTemplateResponse> localVarResp = getBrandTemplateWithHttpInfo(brandTemplateId);
        return localVarResp.getData();
    }

    /**
     * 
     * &lt;Warning&gt;  Soon, all brand template IDs will be updated to a new format. If your integration stores brand template IDs, you&#39;ll need to migrate to use the new IDs. After we implement this change, you&#39;ll have 6 months to migrate before the old IDs are removed.  &lt;/Warning&gt;  &lt;Note&gt;  To use this API, your integration must act on behalf of a user that&#39;s a member of a [Canva Enterprise](https://www.canva.com/enterprise/) organization.  &lt;/Note&gt;  Retrieves the metadata for a brand template.
     * @param brandTemplateId The brand template ID. (required)
     * @return ApiResponse&lt;GetBrandTemplateResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<GetBrandTemplateResponse> getBrandTemplateWithHttpInfo(@javax.annotation.Nonnull String brandTemplateId) throws ApiException {
        okhttp3.Call localVarCall = getBrandTemplateValidateBeforeCall(brandTemplateId, null);
        Type localVarReturnType = new TypeToken<GetBrandTemplateResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     * &lt;Warning&gt;  Soon, all brand template IDs will be updated to a new format. If your integration stores brand template IDs, you&#39;ll need to migrate to use the new IDs. After we implement this change, you&#39;ll have 6 months to migrate before the old IDs are removed.  &lt;/Warning&gt;  &lt;Note&gt;  To use this API, your integration must act on behalf of a user that&#39;s a member of a [Canva Enterprise](https://www.canva.com/enterprise/) organization.  &lt;/Note&gt;  Retrieves the metadata for a brand template.
     * @param brandTemplateId The brand template ID. (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call getBrandTemplateAsync(@javax.annotation.Nonnull String brandTemplateId, final ApiCallback<GetBrandTemplateResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = getBrandTemplateValidateBeforeCall(brandTemplateId, _callback);
        Type localVarReturnType = new TypeToken<GetBrandTemplateResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for getBrandTemplateDataset
     * @param brandTemplateId The brand template ID. (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call getBrandTemplateDatasetCall(@javax.annotation.Nonnull String brandTemplateId, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/brand-templates/{brandTemplateId}/dataset"
            .replace("{" + "brandTemplateId" + "}", localVarApiClient.escapeString(brandTemplateId.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "oauthAuthCode" };
        return localVarApiClient.buildCall(basePath, localVarPath, "GET", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call getBrandTemplateDatasetValidateBeforeCall(@javax.annotation.Nonnull String brandTemplateId, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'brandTemplateId' is set
        if (brandTemplateId == null) {
            throw new ApiException("Missing the required parameter 'brandTemplateId' when calling getBrandTemplateDataset(Async)");
        }

        return getBrandTemplateDatasetCall(brandTemplateId, _callback);

    }

    /**
     * 
     * &lt;Warning&gt;  Soon, all brand template IDs will be updated to a new format. If your integration stores brand template IDs, you&#39;ll need to migrate to use the new IDs. After we implement this change, you&#39;ll have 6 months to migrate before the old IDs are removed.  &lt;/Warning&gt;  &lt;Note&gt;  To use this API, your integration must act on behalf of a user that&#39;s a member of a [Canva Enterprise](https://www.canva.com/enterprise/) organization.  &lt;/Note&gt;  Gets the dataset definition of a brand template. If the brand template contains autofill data fields, this API returns an object with the data field names and the type of data they accept.  Available data field types include:  - Images - Text - Charts  You can autofill a brand template using the [Create a design autofill job API](https://www.canva.dev/docs/connect/api-reference/autofills/create-design-autofill-job/).  WARNING: Chart data fields are a [preview feature](https://www.canva.dev/docs/connect/#preview-apis). There might be unannounced breaking changes to this feature which won&#39;t produce a new API version.
     * @param brandTemplateId The brand template ID. (required)
     * @return GetBrandTemplateDatasetResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public GetBrandTemplateDatasetResponse getBrandTemplateDataset(@javax.annotation.Nonnull String brandTemplateId) throws ApiException {
        ApiResponse<GetBrandTemplateDatasetResponse> localVarResp = getBrandTemplateDatasetWithHttpInfo(brandTemplateId);
        return localVarResp.getData();
    }

    /**
     * 
     * &lt;Warning&gt;  Soon, all brand template IDs will be updated to a new format. If your integration stores brand template IDs, you&#39;ll need to migrate to use the new IDs. After we implement this change, you&#39;ll have 6 months to migrate before the old IDs are removed.  &lt;/Warning&gt;  &lt;Note&gt;  To use this API, your integration must act on behalf of a user that&#39;s a member of a [Canva Enterprise](https://www.canva.com/enterprise/) organization.  &lt;/Note&gt;  Gets the dataset definition of a brand template. If the brand template contains autofill data fields, this API returns an object with the data field names and the type of data they accept.  Available data field types include:  - Images - Text - Charts  You can autofill a brand template using the [Create a design autofill job API](https://www.canva.dev/docs/connect/api-reference/autofills/create-design-autofill-job/).  WARNING: Chart data fields are a [preview feature](https://www.canva.dev/docs/connect/#preview-apis). There might be unannounced breaking changes to this feature which won&#39;t produce a new API version.
     * @param brandTemplateId The brand template ID. (required)
     * @return ApiResponse&lt;GetBrandTemplateDatasetResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<GetBrandTemplateDatasetResponse> getBrandTemplateDatasetWithHttpInfo(@javax.annotation.Nonnull String brandTemplateId) throws ApiException {
        okhttp3.Call localVarCall = getBrandTemplateDatasetValidateBeforeCall(brandTemplateId, null);
        Type localVarReturnType = new TypeToken<GetBrandTemplateDatasetResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     * &lt;Warning&gt;  Soon, all brand template IDs will be updated to a new format. If your integration stores brand template IDs, you&#39;ll need to migrate to use the new IDs. After we implement this change, you&#39;ll have 6 months to migrate before the old IDs are removed.  &lt;/Warning&gt;  &lt;Note&gt;  To use this API, your integration must act on behalf of a user that&#39;s a member of a [Canva Enterprise](https://www.canva.com/enterprise/) organization.  &lt;/Note&gt;  Gets the dataset definition of a brand template. If the brand template contains autofill data fields, this API returns an object with the data field names and the type of data they accept.  Available data field types include:  - Images - Text - Charts  You can autofill a brand template using the [Create a design autofill job API](https://www.canva.dev/docs/connect/api-reference/autofills/create-design-autofill-job/).  WARNING: Chart data fields are a [preview feature](https://www.canva.dev/docs/connect/#preview-apis). There might be unannounced breaking changes to this feature which won&#39;t produce a new API version.
     * @param brandTemplateId The brand template ID. (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call getBrandTemplateDatasetAsync(@javax.annotation.Nonnull String brandTemplateId, final ApiCallback<GetBrandTemplateDatasetResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = getBrandTemplateDatasetValidateBeforeCall(brandTemplateId, _callback);
        Type localVarReturnType = new TypeToken<GetBrandTemplateDatasetResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for listBrandTemplates
     * @param query Lets you search the brand templates available to the user using a search term or terms. (optional)
     * @param continuation If the success response contains a continuation token, the user has access to more brand templates you can list. You can use this token as a query parameter and retrieve more templates from the list, for example &#x60;/v1/brand-templates?continuation&#x3D;{continuation}&#x60;. To retrieve all the brand templates available to the user, you might need to make multiple requests. (optional)
     * @param ownership Filter the list of brand templates based on the user&#39;s ownership of the brand templates. (optional, default to any)
     * @param sortBy Sort the list of brand templates. (optional, default to relevance)
     * @param dataset Filter the list of brand templates based on the brand templates&#39; dataset definitions. Brand templates with dataset definitions are mainly used with the [Autofill APIs](https://www.canva.dev/docs/connect/api-reference/autofills/). (optional, default to any)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call listBrandTemplatesCall(@javax.annotation.Nullable String query, @javax.annotation.Nullable String continuation, @javax.annotation.Nullable OwnershipType ownership, @javax.annotation.Nullable SortByType sortBy, @javax.annotation.Nullable DatasetFilter dataset, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/brand-templates";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        if (query != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("query", query));
        }

        if (continuation != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("continuation", continuation));
        }

        if (ownership != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("ownership", ownership));
        }

        if (sortBy != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("sort_by", sortBy));
        }

        if (dataset != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("dataset", dataset));
        }

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "oauthAuthCode" };
        return localVarApiClient.buildCall(basePath, localVarPath, "GET", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call listBrandTemplatesValidateBeforeCall(@javax.annotation.Nullable String query, @javax.annotation.Nullable String continuation, @javax.annotation.Nullable OwnershipType ownership, @javax.annotation.Nullable SortByType sortBy, @javax.annotation.Nullable DatasetFilter dataset, final ApiCallback _callback) throws ApiException {
        return listBrandTemplatesCall(query, continuation, ownership, sortBy, dataset, _callback);

    }

    /**
     * 
     * &lt;Warning&gt;  Soon, all brand template IDs will be updated to a new format. If your integration stores brand template IDs, you&#39;ll need to migrate to use the new IDs. After we implement this change, you&#39;ll have 6 months to migrate before the old IDs are removed.  &lt;/Warning&gt;  &lt;Note&gt;  To use this API, your integration must act on behalf of a user that&#39;s a member of a [Canva Enterprise](https://www.canva.com/enterprise/) organization.  &lt;/Note&gt;  Get a list of the [brand templates](https://www.canva.com/help/publish-team-template/) the user has access to.
     * @param query Lets you search the brand templates available to the user using a search term or terms. (optional)
     * @param continuation If the success response contains a continuation token, the user has access to more brand templates you can list. You can use this token as a query parameter and retrieve more templates from the list, for example &#x60;/v1/brand-templates?continuation&#x3D;{continuation}&#x60;. To retrieve all the brand templates available to the user, you might need to make multiple requests. (optional)
     * @param ownership Filter the list of brand templates based on the user&#39;s ownership of the brand templates. (optional, default to any)
     * @param sortBy Sort the list of brand templates. (optional, default to relevance)
     * @param dataset Filter the list of brand templates based on the brand templates&#39; dataset definitions. Brand templates with dataset definitions are mainly used with the [Autofill APIs](https://www.canva.dev/docs/connect/api-reference/autofills/). (optional, default to any)
     * @return ListBrandTemplatesResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ListBrandTemplatesResponse listBrandTemplates(@javax.annotation.Nullable String query, @javax.annotation.Nullable String continuation, @javax.annotation.Nullable OwnershipType ownership, @javax.annotation.Nullable SortByType sortBy, @javax.annotation.Nullable DatasetFilter dataset) throws ApiException {
        ApiResponse<ListBrandTemplatesResponse> localVarResp = listBrandTemplatesWithHttpInfo(query, continuation, ownership, sortBy, dataset);
        return localVarResp.getData();
    }

    /**
     * 
     * &lt;Warning&gt;  Soon, all brand template IDs will be updated to a new format. If your integration stores brand template IDs, you&#39;ll need to migrate to use the new IDs. After we implement this change, you&#39;ll have 6 months to migrate before the old IDs are removed.  &lt;/Warning&gt;  &lt;Note&gt;  To use this API, your integration must act on behalf of a user that&#39;s a member of a [Canva Enterprise](https://www.canva.com/enterprise/) organization.  &lt;/Note&gt;  Get a list of the [brand templates](https://www.canva.com/help/publish-team-template/) the user has access to.
     * @param query Lets you search the brand templates available to the user using a search term or terms. (optional)
     * @param continuation If the success response contains a continuation token, the user has access to more brand templates you can list. You can use this token as a query parameter and retrieve more templates from the list, for example &#x60;/v1/brand-templates?continuation&#x3D;{continuation}&#x60;. To retrieve all the brand templates available to the user, you might need to make multiple requests. (optional)
     * @param ownership Filter the list of brand templates based on the user&#39;s ownership of the brand templates. (optional, default to any)
     * @param sortBy Sort the list of brand templates. (optional, default to relevance)
     * @param dataset Filter the list of brand templates based on the brand templates&#39; dataset definitions. Brand templates with dataset definitions are mainly used with the [Autofill APIs](https://www.canva.dev/docs/connect/api-reference/autofills/). (optional, default to any)
     * @return ApiResponse&lt;ListBrandTemplatesResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<ListBrandTemplatesResponse> listBrandTemplatesWithHttpInfo(@javax.annotation.Nullable String query, @javax.annotation.Nullable String continuation, @javax.annotation.Nullable OwnershipType ownership, @javax.annotation.Nullable SortByType sortBy, @javax.annotation.Nullable DatasetFilter dataset) throws ApiException {
        okhttp3.Call localVarCall = listBrandTemplatesValidateBeforeCall(query, continuation, ownership, sortBy, dataset, null);
        Type localVarReturnType = new TypeToken<ListBrandTemplatesResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     * &lt;Warning&gt;  Soon, all brand template IDs will be updated to a new format. If your integration stores brand template IDs, you&#39;ll need to migrate to use the new IDs. After we implement this change, you&#39;ll have 6 months to migrate before the old IDs are removed.  &lt;/Warning&gt;  &lt;Note&gt;  To use this API, your integration must act on behalf of a user that&#39;s a member of a [Canva Enterprise](https://www.canva.com/enterprise/) organization.  &lt;/Note&gt;  Get a list of the [brand templates](https://www.canva.com/help/publish-team-template/) the user has access to.
     * @param query Lets you search the brand templates available to the user using a search term or terms. (optional)
     * @param continuation If the success response contains a continuation token, the user has access to more brand templates you can list. You can use this token as a query parameter and retrieve more templates from the list, for example &#x60;/v1/brand-templates?continuation&#x3D;{continuation}&#x60;. To retrieve all the brand templates available to the user, you might need to make multiple requests. (optional)
     * @param ownership Filter the list of brand templates based on the user&#39;s ownership of the brand templates. (optional, default to any)
     * @param sortBy Sort the list of brand templates. (optional, default to relevance)
     * @param dataset Filter the list of brand templates based on the brand templates&#39; dataset definitions. Brand templates with dataset definitions are mainly used with the [Autofill APIs](https://www.canva.dev/docs/connect/api-reference/autofills/). (optional, default to any)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call listBrandTemplatesAsync(@javax.annotation.Nullable String query, @javax.annotation.Nullable String continuation, @javax.annotation.Nullable OwnershipType ownership, @javax.annotation.Nullable SortByType sortBy, @javax.annotation.Nullable DatasetFilter dataset, final ApiCallback<ListBrandTemplatesResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = listBrandTemplatesValidateBeforeCall(query, continuation, ownership, sortBy, dataset, _callback);
        Type localVarReturnType = new TypeToken<ListBrandTemplatesResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
}
