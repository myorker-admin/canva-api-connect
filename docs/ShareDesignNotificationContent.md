

# ShareDesignNotificationContent

The notification content for when someone shares a design.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**triggeringUser** | [**User**](User.md) |  |  |
|**receivingTeamUser** | [**TeamUser**](TeamUser.md) |  |  |
|**design** | [**DesignSummary**](DesignSummary.md) |  |  |
|**shareUrl** | **String** | A URL that the user who receives the notification can use to access the shared design. |  |
|**share** | [**ShareAction**](ShareAction.md) |  |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| SHARE_DESIGN | &quot;share_design&quot; |



