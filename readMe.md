## Functional Requirements 
- Can send notification via SMS , Email ,Push
-  Support different types of event (ORDER_PLACED, ORDER_RECEIVED, PAYMENT_FAILED)
- Can select preferred Channel for notification.
- Retry if failing .(exponential backoff)


## NonFunctional Requirements 

- Reliable
- Scalable
- Low Latency
- Secure
- Extendible 


## Database 
choose mongodb , here we are we give availability priority consistency  but , 
Cassandra will overkill the system as it use for huge traffic,global system.
So this system mongodb is best .

User - id ,name , email, preferredChannel , phone , createdAt
notification - id , type, userId , eventType , message , status ,createdAt, channelType 
notificationLogs - id , notificationId, type, status, noOFRetries, lastRetry ,errorMessage , timestamp
template : id{ODER_PLACED ....} , message (in format with placeholders)


Index on UserId 
Index on status fo retries 
TTl to delete old logs 

eventual consistency - payment status "Pending to Success"

Idempotency - No delivery of same message twice (keep idempotent key at consumer)








## Questions 


### Why don’t EmailNotification implement Observer ?
Because observing event and executing delivery behavior are two separate responsibilities.
NotificationService acts as Observer and delegates delivery to channel strategies.



### Why This Is Strategy

Because:

You already have objects created
You are selecting which algorithm (send behavior) to use
The behavior varies

Example:

Email → SMTP logic
SMS → SMS Gateway logic
Push → FCM logic