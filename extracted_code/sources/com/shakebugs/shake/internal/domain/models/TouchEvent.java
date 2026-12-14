package com.shakebugs.shake.internal.domain.models;

import Ne.a;
import Ne.c;
import com.shakebugs.shake.internal.domain.models.ActivityHistoryEvent;

/* loaded from: classes4.dex */
public class TouchEvent extends ActivityHistoryEvent {

    @a
    @c("class_name")
    private String className;

    @a
    @c("property")
    private String property;

    @a
    @c("property_type")
    private PropertyType propertyType;

    @a
    @c("touch_type")
    private String touchType;

    public enum PropertyType {
        ID,
        CONTENT_DESCRIPTION,
        TEXT,
        HINT,
        NONE
    }

    public TouchEvent() {
        this.eventType = ActivityHistoryEvent.EventType.TOUCH;
    }

    @Override // com.shakebugs.shake.internal.domain.models.ActivityHistoryEvent
    public String format() {
        return this.timestamp + ": User started interacting with " + this.className;
    }

    public String getClassName() {
        return this.className;
    }

    public String getProperty() {
        return this.property;
    }

    public PropertyType getPropertyType() {
        return this.propertyType;
    }

    @Override // com.shakebugs.shake.internal.domain.models.ActivityHistoryEvent
    public String getTimestamp() {
        return this.timestamp;
    }

    public String getTouchType() {
        return this.touchType;
    }

    public void setClassName(String str) {
        this.className = str;
    }

    public void setProperty(String str) {
        this.property = str;
    }

    public void setPropertyType(PropertyType propertyType) {
        this.propertyType = propertyType;
    }

    @Override // com.shakebugs.shake.internal.domain.models.ActivityHistoryEvent
    public void setTimestamp(String str) {
        this.timestamp = str;
    }

    public void setTouchType(String str) {
        this.touchType = str;
    }
}
