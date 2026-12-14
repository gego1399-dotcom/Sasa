package com.shakebugs.shake.internal.domain.models;

import Ne.a;
import Ne.c;
import com.shakebugs.shake.internal.domain.models.ActivityHistoryEvent;

/* loaded from: classes4.dex */
public class ConsoleLogEvent extends ActivityHistoryEvent {

    @a
    @c("message")
    private String message;

    public ConsoleLogEvent() {
        this.eventType = ActivityHistoryEvent.EventType.CONSOLE_LOG;
    }

    @Override // com.shakebugs.shake.internal.domain.models.ActivityHistoryEvent
    public String format() {
        return this.timestamp + ": " + this.message;
    }

    public String getMessage() {
        return this.message;
    }

    @Override // com.shakebugs.shake.internal.domain.models.ActivityHistoryEvent
    public String getTimestamp() {
        return this.timestamp;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    @Override // com.shakebugs.shake.internal.domain.models.ActivityHistoryEvent
    public void setTimestamp(String str) {
        this.timestamp = str;
    }
}
