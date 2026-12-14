package com.shakebugs.shake.internal.domain.models;

/* loaded from: classes4.dex */
public class NotificationEvent {
    private String description;

    /* renamed from: id, reason: collision with root package name */
    private int f40434id;
    private String title;

    public NotificationEvent() {
    }

    public String getDescription() {
        return this.description;
    }

    public int getId() {
        return this.f40434id;
    }

    public String getTitle() {
        return this.title;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setId(int i10) {
        this.f40434id = i10;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public NotificationEvent(int i10, String str, String str2) {
        this.f40434id = i10;
        this.title = str;
        this.description = str2;
    }
}
