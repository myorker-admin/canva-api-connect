

# SuggestionNotificationContent

The notification content when someone does one of the following actions:   - Suggests edits to a design.  - Applies or rejects a suggestion.  - Replies to a suggestion.  - Mentions a user in a reply to a suggestion.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**triggeringUser** | [**User**](User.md) |  |  |
|**receivingTeamUser** | [**TeamUser**](TeamUser.md) |  |  |
|**design** | [**DesignSummary**](DesignSummary.md) |  |  |
|**suggestionEventType** | [**SuggestionEventType**](SuggestionEventType.md) |  |  |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| SUGGESTION | &quot;suggestion&quot; |



