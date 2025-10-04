

# ThreadType

The type of the discussion thread, along with additional type-specific properties.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**content** | [**CommentContent**](CommentContent.md) |  |  |
|**mentions** | [**Map&lt;String, UserMention&gt;**](UserMention.md) | The Canva users mentioned in the comment thread or reply. |  |
|**assignee** | [**User**](User.md) |  |  [optional] |
|**resolver** | [**User**](User.md) |  |  [optional] |
|**suggestedEdits** | [**List&lt;SuggestedEdit&gt;**](SuggestedEdit.md) |  |  |
|**status** | **SuggestionStatus** |  |  |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| COMMENT | &quot;comment&quot; |
| SUGGESTION | &quot;suggestion&quot; |



