

# CommentEvent

The type of comment event, including additional type-specific properties.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**commentUrl** | **String** | A URL to the design, focused on the comment thread. |  |
|**comment** | [**Thread**](Thread.md) |  |  |
|**replyUrl** | **String** | A URL to the design, focused on the comment reply. |  |
|**reply** | [**Reply**](Reply.md) |  |  |
|**content** | [**MentionEventContent**](MentionEventContent.md) |  |  |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| NEW | &quot;new&quot; |
| ASSIGNED | &quot;assigned&quot; |
| RESOLVED | &quot;resolved&quot; |
| REPLY | &quot;reply&quot; |
| MENTION | &quot;mention&quot; |



