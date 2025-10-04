

# MentionEventContent

The type of mention event content, along with additional type-specific properties.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**commentUrl** | **String** | A URL to the design, focused on the comment thread. |  |
|**comment** | [**Thread**](Thread.md) |  |  |
|**replyUrl** | **String** | A URL to the design, focused on the comment reply. |  |
|**reply** | [**Reply**](Reply.md) |  |  |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| THREAD | &quot;thread&quot; |
| REPLY | &quot;reply&quot; |



