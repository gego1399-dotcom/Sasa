package com.shakebugs.shake.internal;

import com.shakebugs.shake.privacy.NetworkRequestsFilter;
import com.shakebugs.shake.privacy.NotificationEventsFilter;

/* renamed from: com.shakebugs.shake.internal.q2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2783q2 {

    /* renamed from: a, reason: collision with root package name */
    private NotificationEventsFilter f40995a;

    /* renamed from: b, reason: collision with root package name */
    private NetworkRequestsFilter f40996b;

    public final void a(NotificationEventsFilter notificationEventsFilter) {
        this.f40995a = notificationEventsFilter;
    }

    public final NotificationEventsFilter b() {
        return this.f40995a;
    }

    public final NetworkRequestsFilter a() {
        return this.f40996b;
    }

    public final void a(NetworkRequestsFilter networkRequestsFilter) {
        this.f40996b = networkRequestsFilter;
    }
}
