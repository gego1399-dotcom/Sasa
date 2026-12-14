package com.adjust.sdk;

/* loaded from: classes.dex */
public final class U {

    /* renamed from: a, reason: collision with root package name */
    public final int f24180a;

    /* renamed from: b, reason: collision with root package name */
    public final int f24181b;

    /* renamed from: c, reason: collision with root package name */
    public final int f24182c;

    /* renamed from: d, reason: collision with root package name */
    public final long f24183d;

    /* renamed from: e, reason: collision with root package name */
    public final long f24184e;

    /* renamed from: f, reason: collision with root package name */
    public final String f24185f;

    /* renamed from: g, reason: collision with root package name */
    public final String f24186g;

    public U(ActivityState activityState) {
        this.f24180a = -1;
        this.f24181b = -1;
        this.f24182c = -1;
        this.f24183d = -1L;
        this.f24184e = -1L;
        this.f24185f = null;
        this.f24186g = null;
        if (activityState == null) {
            return;
        }
        this.f24180a = activityState.eventCount;
        this.f24181b = activityState.sessionCount;
        this.f24182c = activityState.subsessionCount;
        this.f24183d = activityState.timeSpent;
        this.f24184e = activityState.sessionLength;
        this.f24185f = activityState.uuid;
        this.f24186g = activityState.pushToken;
    }
}
