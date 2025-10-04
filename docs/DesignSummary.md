

# DesignSummary

Basic details about the design, such as the design's ID, title, and URL.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | The design ID. |  |
|**title** | **String** | The design title. |  [optional] |
|**url** | **String** | URL of the design. |  [optional] |
|**thumbnail** | [**Thumbnail**](Thumbnail.md) |  |  [optional] |
|**urls** | [**DesignLinks**](DesignLinks.md) |  |  |
|**createdAt** | **Long** | When the design was created in Canva, as a Unix timestamp (in seconds since the Unix Epoch). |  |
|**updatedAt** | **Long** | When the design was last updated in Canva, as a Unix timestamp (in seconds since the Unix Epoch). |  |
|**pageCount** | **Integer** | The total number of pages in the design. Some design types don&#39;t have pages (for example, Canva docs). |  [optional] |



