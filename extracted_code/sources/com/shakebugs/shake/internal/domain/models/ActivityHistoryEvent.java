package com.shakebugs.shake.internal.domain.models;

import Ne.a;
import Ne.c;
import java.io.Serializable;

/* loaded from: classes4.dex */
public abstract class ActivityHistoryEvent implements Comparable<ActivityHistoryEvent>, Serializable {
    protected EventType eventType;

    @a
    @c("timestamp")
    protected String timestamp;

    public enum EventType {
        TOUCH,
        LOG,
        NOTIFICATION,
        NETWORK_REQUEST,
        SYSTEM,
        CONSOLE_LOG,
        VIEW_CONTROLLER_HISTORY
    }

    public abstract String format();

    public EventType getActivityHistoryEventType() {
        return this.eventType;
    }

    public String getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(String str) {
        this.timestamp = str;
    }

    @Override // java.lang.Comparable
    public int compareTo(ActivityHistoryEvent activityHistoryEvent) {
        return getTimestamp().compareTo(activityHistoryEvent.getTimestamp());
    }
}
