

# ExportJob

The status of the export job.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | The export job ID. |  |
|**status** | **DesignExportStatus** |  |  |
|**urls** | **List&lt;String&gt;** | Download URL(s) for the completed export job. These URLs expire after 24 hours.  Depending on the design type and export format, there is a download URL for each page in the design. The list is sorted by page order. |  [optional] |
|**error** | [**ExportError**](ExportError.md) |  |  [optional] |



