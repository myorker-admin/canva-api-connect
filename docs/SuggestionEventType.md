

# SuggestionEventType

The type of suggestion event, along with additional type-specific properties.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**suggestionUrl** | **String** | A URL to the design, focused on the suggestion. |  |
|**suggestion** | [**Thread**](Thread.md) |  |  |
|**replyUrl** | **String** | A URL to the design, focused on the suggestion reply. |  |
|**reply** | [**Reply**](Reply.md) |  |  |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| NEW | &quot;new&quot; |
| ACCEPTED | &quot;accepted&quot; |
| REJECTED | &quot;rejected&quot; |
| REPLY | &quot;reply&quot; |
| MENTION | &quot;mention&quot; |



