

# CommentThreadType

A comment thread.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**content** | [**CommentContent**](CommentContent.md) |  |  |
|**mentions** | [**Map&lt;String, UserMention&gt;**](UserMention.md) | The Canva users mentioned in the comment thread or reply. |  |
|**assignee** | [**User**](User.md) |  |  [optional] |
|**resolver** | [**User**](User.md) |  |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| COMMENT | &quot;comment&quot; |



