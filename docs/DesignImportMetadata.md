

# DesignImportMetadata

Metadata about the design that you include as a header parameter when importing a design.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**titleBase64** | **String** | The design&#39;s title, encoded in Base64.  The maximum length of a design title in Canva (unencoded) is 50 characters.  Base64 encoding allows titles containing emojis and other special characters to be sent using HTTP headers. For example, \&quot;My Awesome Design 😍\&quot; Base64 encoded is &#x60;TXkgQXdlc29tZSBEZXNpZ24g8J+YjQ&#x3D;&#x3D;&#x60;. |  |
|**mimeType** | **String** | The MIME type of the file being imported. If not provided, Canva attempts to automatically detect the type of the file. |  [optional] |



