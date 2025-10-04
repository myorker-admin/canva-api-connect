

# FolderSummary

This object contains some folder metadata. You can retrieve additional metadata using the folder ID and the `/v1/folders/{folderId}` endpoint.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | The folder ID. |  |
|**title** | **String** | The folder name, as shown in the Canva UI. This property is deprecated, so you should use the &#x60;name&#x60; property instead. |  [optional] |
|**name** | **String** | The folder name, as shown in the Canva UI. |  |
|**createdAt** | **Long** | When the folder was created, as a Unix timestamp (in seconds since the Unix Epoch). |  |
|**updatedAt** | **Long** | When the folder was last updated, as a Unix timestamp (in seconds since the Unix Epoch). |  |
|**url** | **String** | The folder URL. |  [optional] |



