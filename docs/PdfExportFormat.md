

# PdfExportFormat

Export the design as a PDF. Providing a paper size is optional.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**exportQuality** | **ExportQuality** |  |  [optional] |
|**size** | **ExportPageSize** |  |  [optional] |
|**pages** | **List&lt;Integer&gt;** | To specify which pages to export in a multi-page design, provide the page numbers as an array. The first page in a design is page &#x60;1&#x60;. If &#x60;pages&#x60; isn&#39;t specified, all the pages are exported. |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| PDF | &quot;pdf&quot; |



