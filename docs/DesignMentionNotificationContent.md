

# DesignMentionNotificationContent

The notification content for when someone mentions a user in a design.  The link to the design in this notification is valid for 30 days, and can only be opened by the recipient of the notification.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**triggeringUser** | [**User**](User.md) |  |  |
|**receivingTeamUser** | [**TeamUser**](TeamUser.md) |  |  |
|**design** | [**DesignSummary**](DesignSummary.md) |  |  |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| DESIGN_MENTION | &quot;design_mention&quot; |



