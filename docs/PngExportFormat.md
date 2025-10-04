

# PngExportFormat

Export the design as a PNG. Height or width (or both) may be specified, otherwise the file will be exported at it's default size. You may also specify whether to export the file losslessly, and whether to export a multi-page design as a single image.  If the user is on the Canva Free plan, the export height and width for a fixed-dimension design can't be upscaled by more than a factor of `1.125`.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**exportQuality** | **ExportQuality** |  |  [optional] |
|**height** | **Integer** | Specify the height in pixels of the exported image. Note the following behavior:  - If no height or width is specified, the image is exported using the dimensions of the design. - If only one of height or width is specified, then the image is scaled to match that dimension, respecting the design&#39;s aspect ratio. - If both the height and width are specified, but the values don&#39;t match the design&#39;s aspect ratio, the export defaults to the larger dimension. |  [optional] |
|**width** | **Integer** | Specify the width in pixels of the exported image. Note the following behavior:  - If no width or height is specified, the image is exported using the dimensions of the design. - If only one of width or height is specified, then the image is scaled to match that dimension, respecting the design&#39;s aspect ratio. - If both the width and height are specified, but the values don&#39;t match the design&#39;s aspect ratio, the export defaults to the larger dimension. |  [optional] |
|**lossless** | **Boolean** | If set to &#x60;true&#x60; (default), the PNG is exported without compression. If set to &#x60;false&#x60;, the PNG is compressed using a lossy compression algorithm. Lossy PNG compression is only available to users on a Canva plan that has premium features, such as Canva Pro. If the user is on the Canva Free plan and this parameter is set to &#x60;false&#x60;, the export operation will fail. |  [optional] |
|**transparentBackground** | **Boolean** | If set to &#x60;true&#x60;, the PNG is exported with a transparent background. This option is only available to users on a Canva plan that has premium features, such as Canva Pro. If the user is on the Canva Free plan and this parameter is set to &#x60;true&#x60;, the export operation will fail. |  [optional] |
|**asSingleImage** | **Boolean** | When &#x60;true&#x60;, multi-page designs are merged into a single image. When &#x60;false&#x60; (default), each page is exported as a separate image. |  [optional] |
|**pages** | **List&lt;Integer&gt;** | To specify which pages to export in a multi-page design, provide the page numbers as an array. The first page in a design is page &#x60;1&#x60;. If &#x60;pages&#x60; isn&#39;t specified, all the pages are exported. |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| PNG | &quot;png&quot; |



